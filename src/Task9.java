public class Task9 {

    public static void main(String[] args){
        boolean primitiveBoll = true;
        Boolean wrapperBool = primitiveBoll;
        System.out.println("Boolean: " + wrapperBool);

        char primitiveChar = 'x';
        Character wrapperChar = primitiveChar;
        System.out.println("Character: " + wrapperChar);

        int primitiveInt = 100;
        Integer wrapperInt = primitiveInt;
        System.out.println("Integer: " + primitiveInt);

        double primitiveDouble = 1.23;
        Double wrapperDouble = primitiveDouble;
        System.out.println("Double: " + wrapperDouble);
    }

}
