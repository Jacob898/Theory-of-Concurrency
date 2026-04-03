import Filozofowie.*;
import Forks.Fork;
import Forks.ForkLock;
import Forks.ForkTryLock;
import Forks.ForkSynchronized;

import java.util.List;

public class main implements FilozofActivities {

    public static void main ( String [] args ) {
        List<Integer> philosophersNumber = List.of(5, 10, 15);


        for(int i = 0; i < philosophersNumber.size(); i++){
            int N = philosophersNumber.get(i);

            ForkLock[] forksLock = new ForkLock[N];
            ForkSynchronized[] forksSynchronized = new ForkSynchronized[N];
            ForkTryLock[] forksTryLock = new ForkTryLock[N];

            //philosopher1

            Filozof_1[] philosophers1_list = new Filozof_1[N];
            for (int j = 0; j < N; j++) {
                forksSynchronized[j] = new ForkSynchronized(j);
            }

            for (int k = 0; k < N; k++) {
                Fork leftFork = forksSynchronized[k];
                Fork rightFork = forksSynchronized[(k + 1) % N];
                philosophers1_list[k] = new Filozof_1(k, leftFork, rightFork, N);
                philosophers1_list[k].start();
            }

            //philosopher2

            Filozof_2[] philosophers2_list = new Filozof_2[N];
            for (int j = 0; j < N; j++) {
                forksTryLock[j] = new ForkTryLock(j);
            }

            for (int k = 0; k < N; k++) {
                Fork leftFork = forksTryLock[k];
                Fork rightFork = forksTryLock[(k + 1) % N];
                philosophers2_list[k] = new Filozof_2(k, leftFork, rightFork, N);
                philosophers2_list[k].start();
            }

            //philosopher3

            Filozof_3[] philosophers3_list = new Filozof_3[N];
            for (int j = 0; j < N; j++) {
                forksLock[j] = new ForkLock(j);
            }

            for (int k = 0; k < N; k++) {
                Fork leftFork = forksLock[k];
                Fork rightFork = forksLock[(k + 1) % N];
                philosophers3_list[k] = new Filozof_3(k, leftFork, rightFork, N);
                philosophers3_list[k].start();
            }

            //philosopher4

            Filozof_4[] philosophers4_list = new Filozof_4[N];
            for (int j = 0; j < N; j++) {
                forksLock[j] = new ForkLock(j);
            }

            for (int k = 0; k < N; k++) {
                Fork leftFork = forksLock[k];
                Fork rightFork = forksLock[(k + 1) % N];
                philosophers4_list[k] = new Filozof_4(k, leftFork, rightFork, N);
                philosophers4_list[k].start();
            }


            //philosopher5

            Filozof_5[] philosophers5_list = new Filozof_5[N];
            Filozof_5.initArbiter(N);

            for (int j = 0; j < N; j++) {
                forksLock[j] = new ForkLock(j);
            }

            for (int k = 0; k < N; k++) {
                Fork leftFork = forksLock[k];
                Fork rightFork = forksLock[(k + 1) % N];
                philosophers5_list[k] = new Filozof_5(k, leftFork, rightFork, N);
                philosophers5_list[k].start();
            }

            //philosopher6

            Filozof_6[] philosophers6_list = new Filozof_6[N];
            Filozof_6.initArbiter(N);

            for (int j = 0; j < N; j++) {
                forksLock[j] = new ForkLock(j);
            }

            for (int k = 0; k < N; k++) {
                Fork leftFork = forksLock[k];
                Fork rightFork = forksLock[(k + 1) % N];
                philosophers6_list[k] = new Filozof_6(k, leftFork, rightFork, N);
                philosophers6_list[k].start();
            }
        }

    }
}
