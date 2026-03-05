
import java.util.Scanner;

public class metodos {

    public objlibro[][] CrearMatriz(int filas, int columnas, Scanner sc) {
        objlibro[][] P = new objlibro[filas][columnas];

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                P[i][j] = new objlibro();
                System.out.println("nombre del libro: ");
                String titulo = sc.next();
                System.out.println("autor del libro: ");
                String autor = sc.next();
                System.out.println("precio del libro: ");
                while (!sc.hasNextDouble()) {
                    System.out.println("Por favor, ingrese un número válido para el precio:");
                    sc.next();
                }
                double precio = sc.nextDouble();
                P[i][j].setTitulo(titulo);
                P[i][j].setAutor(autor);
                P[i][j].setPrecio(precio);
            }
        }
        return P;
    }
 public objlibro Clibro(objlibro[][]P)  {
        objlibro mCaro = null;
        for (int i = 0; i < P.length; i++) {
            for (int j = 0; j < P[i].length; j++) {
                if (mCaro == null || P[i][j].getPrecio() > mCaro.getPrecio()) {
                    mCaro = P[i][j];
                }
            }
        }
        return mCaro;
    }
}
