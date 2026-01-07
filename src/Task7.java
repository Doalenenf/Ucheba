class StaticTest {
    static int i = 47;
}

class Incrementable {
    static void increment() {
        StaticTest.i++;
    }
}




public class Task7 {
    public static void main(String[] args) {

        System.out.println("Было " + StaticTest.i );

        Incrementable.increment();

        System.out.println("Стало " + StaticTest.i);

    }

}
