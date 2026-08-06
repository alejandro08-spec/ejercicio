public class SumaVector {

    int[] vector = {0, 4, 8, 16};

    public void sumar() {

        int suma = 0;

        for (int i = 0; i < vector.length; i++) {
            suma += vector[i];
        }

        System.out.println("La suma es: " + suma);
    }

    public static void main(String[] args) {
        SumaVector obj = new SumaVector();
        obj.sumar(); 
        //hola como esta 
    }
} 