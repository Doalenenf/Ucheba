public class DataOnly {
    int i;
    double d;
    boolean b;

    public static void main (String[] args) {

        DataOnly data = new DataOnly();

        data.i = 47;
        data.d = 1.2;
        data.b = false;

        System.out.println("DataOnly работает");
        System.out.println("отсек i: " + data.i);
        System.out.println("отсек d: " + data.d);
        System.out.println("отсек b: " + data.b);
    }

}
