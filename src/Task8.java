class SharedStorage {
    static int value = 0;
}

public class Task8 {
    public static void main(String[] args) {



        SharedStorage object1 = new SharedStorage();
        SharedStorage object2 = new SharedStorage();
        object1.value = 19;
        System.out.println("Значение через object1: " + object1.value);
        System.out.println("Значение через object2: " + object2.value);

        object2.value = 400;


        System.out.println("--- После изменения через object2 ---");
        System.out.println("Значение через object1: " + object1.value);
    }

}
