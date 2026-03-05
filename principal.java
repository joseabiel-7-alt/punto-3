import java.util.Scanner;
public class principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        metodos m = new metodos();
        System.out.println("ingrese el numero de filas: ");
        int filas = sc.nextInt();
        System.out.println("ingrese el numero de columnas: ");
        int columnas = sc.nextInt();
        objlibro[][] matrizLibros = m.CrearMatriz(filas, columnas, sc);
        objlibro libroMasCaro = m.Clibro(matrizLibros);
        System.out.println("El libro más caro es:");
        System.out.println("Título: " + libroMasCaro.getTitulo());
        System.out.println("Autor: " + libroMasCaro.getAutor());
        System.out.println("Precio: " + libroMasCaro.getPrecio());
    }
    
}
