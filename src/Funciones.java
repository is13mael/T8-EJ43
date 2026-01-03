public class Funciones {
    public static void Derecha(int espacios, int estrellas){
        for(int i = 0; i < espacios; i++){
            System.out.print(" ");
        }
        for(int i = 0; i < estrellas; i++){
            System.out.print("*");
        }
        System.out.println();
    }

    public static void Triangulo(int altura){
        int espacios = 0;
        int estrellas = altura;

        while (estrellas > 0) {
            Derecha(espacios, estrellas);
            espacios++;
            estrellas--;
        }
    }
}
