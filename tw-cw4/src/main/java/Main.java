public class Main {
    public static void main(String[] args) {
        GrainedList list = new GrainedList();

        list.add(4);
        list.add(8);
        list.add(15);
        list.add(15);
        System.out.println(list.contains(15));
        list.remove(15);
        list.remove(15);
        System.out.println(list.contains(15));
        System.out.println(list.contains(4));

    }

}
