import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class GaussConcurrency {

    // Klasa reprezentująca macierz i wektor wyrazów wolnych
    static class LinearSystem {
        int N;
        double[][] A; // Macierz współczynników
        double[] B;   // Wektor wyrazów wolnych

        public LinearSystem(int n) {
            this.N = n;
            this.A = new double[n][n];
            this.B = new double[n];
        }

        public void printResult() {
            System.out.println("Wynik (Wektor X):");
            for (int i = 0; i < N; i++) {
                System.out.printf("x%d = %.4f\n", i, B[i]);
            }
        }

        public void printMatrix() {
            System.out.println("Obecny stan macierzy:");
            for(int i=0; i<N; i++) {
                for(int j=0; j<N; j++) {
                    System.out.printf("%6.2f ", A[i][j]);
                }
                System.out.printf("| %6.2f\n", B[i]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        String filename = "in.txt"; // Plik wejściowy
        LinearSystem system = readFromFile(filename);

        if (system == null) {
            System.err.println("Błąd wczytywania danych.");
            return;
        }

        System.out.println("Macierz wejściowa:");
        system.printMatrix();

        try {
            solveConcurrent(system);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Po eliminacji i normalizacji (Macierz Jednostkowa):");
        system.printMatrix();
        system.printResult();
    }

    // Parsowanie pliku wejściowego
    private static LinearSystem readFromFile(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            // Pomijamy ewentualne nagłówki typu jeśli są w pliku
            // Szukamy pierwszej linii, która jest liczbą (rozmiar N)
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || !Character.isDigit(line.charAt(0))) continue;
                break;
            }

            if (line == null) return null;

            int N = Integer.parseInt(line.split("\\s+")[0]);
            LinearSystem sys = new LinearSystem(N);

            // Wczytanie Macierzy A (kolejne N linii)
            for (int i = 0; i < N; i++) {
                line = br.readLine();
                String[] parts = line.trim().split("\\s+");
                for (int j = 0; j < N; j++) {
                    sys.A[i][j] = Double.parseDouble(parts[j]);
                }
            }

            // Wczytanie Wektora B (kolejna linia)
            line = br.readLine();
            String[] parts = line.trim().split("\\s+");
            for (int i = 0; i < N; i++) {
                sys.B[i] = Double.parseDouble(parts[i]);
            }

            return sys;

        } catch (IOException | NumberFormatException | NullPointerException e) {
            System.err.println("Błąd parsowania pliku: " + e.getMessage());
            return null;
        }
    }

    // Główna logika współbieżna
    private static void solveConcurrent(LinearSystem sys) throws InterruptedException {
        int N = sys.N;
        // Pula wątków - liczba wątków zależna od procesora
        ExecutorService executor = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());

        // 1. Eliminacja Gaussa (Forward Elimination) -> Macierz trójkątna górna
        for (int k = 0; k < N - 1; k++) {
            final int pivot = k;

            // To jest implementacja Klasy Foaty:
            // Dla danego piwota 'k', wszystkie operacje na wierszach i > k są niezależne.
            List<Callable<Void>> tasks = new ArrayList<>();

            for (int i = k + 1; i < N; i++) {
                final int row = i;
                tasks.add(() -> {
                    // Operacja atomowa: Update row 'row' using 'pivot'
                    double factor = sys.A[row][pivot] / sys.A[pivot][pivot];

                    // Odejmowanie wiersza
                    for (int col = pivot; col < N; col++) {
                        sys.A[row][col] -= factor * sys.A[pivot][col];
                    }
                    // Aktualizacja wektora wyrazów wolnych
                    sys.B[row] -= factor * sys.B[pivot];

                    return null;
                });
            }

            // invokeAll działa jak bariera - czekamy aż cała klasa Foaty się wykona
            executor.invokeAll(tasks);
        }

        // 2. Wsteczna substytucja i diagonalizacja (Backward Substitution)
        // Aby uzyskać macierz jednostkową, musimy wyzerować górny trójkąt i znormalizować przekątną.
        // Robimy to od ostatniego wiersza do pierwszego.

        for (int k = N - 1; k >= 0; k--) {
            // Najpierw normalizacja wiersza k (aby na przekątnej było 1.0)
            double diagonalVal = sys.A[k][k];
            if (Math.abs(diagonalVal) > 1e-10) { // Unikamy dzielenia przez 0
                for (int j = k; j < N; j++) {
                    sys.A[k][j] /= diagonalVal;
                }
                sys.B[k] /= diagonalVal;
            }

            // Teraz zerujemy kolumnę k w wierszach powyżej (0 do k-1)
            // To również można zrównoleglić (kolejna klasa Foaty dla przejścia wstecz)
            final int pivot = k;
            List<Callable<Void>> backTasks = new ArrayList<>();

            for (int i = 0; i < k; i++) {
                final int row = i;
                backTasks.add(() -> {
                    double factor = sys.A[row][pivot];
                    // sys.A[row][pivot] -= factor * sys.A[pivot][pivot]; // To zawsze da 0
                    sys.A[row][pivot] = 0.0;

                    // Nie musimy aktualizować reszty wiersza A, bo po prawej od piwota są już zera (z poprzednich kroków pętli k)
                    // Musimy zaktualizować tylko B
                    sys.B[row] -= factor * sys.B[pivot];
                    return null;
                });
            }
            executor.invokeAll(backTasks);
        }

        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.SECONDS);
    }
}