public class WordByteCalculate {

    int storage(String s) {
        return s.length() * 2;
    }

    public static void main(String[] args) {

        final  String MY_TEXT = "Любое совло которое ты сможешь поменять и посчитать его байты ";

        WordByteCalculate myCalculate = new WordByteCalculate();

        int result = myCalculate.storage(MY_TEXT);

        System.out.println("Слово: " + MY_TEXT);
        System.out.println("Количество Байтов: " + result);
    }

}
