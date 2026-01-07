
// и это класс
public class Task11 {
    public static void main (String[] args){
        AllTheColorsOfTheRainbow myRainbow = new AllTheColorsOfTheRainbow();
        System.out.println("Исходный цвет: " + myRainbow.anIntegerRepresentingColors );
        myRainbow.changeTheHueOfTheColor(50);
        System.out.println(myRainbow.anIntegerRepresentingColors);

    }

}



// это класс
class AllTheColorsOfTheRainbow {
    //это переменная
    int anIntegerRepresentingColors;
    // это метод
    void changeTheHueOfTheColor(int newHue) {
        anIntegerRepresentingColors = newHue;
    }
}

