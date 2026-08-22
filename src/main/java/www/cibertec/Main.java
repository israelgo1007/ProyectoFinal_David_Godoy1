package www.cibertec;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int marca = 0;
        double precio = 0;
        String modelo = "Modelo A";
        boolean tieneDescuento = true;
        int stock = 3;
        precio = obtenerPrecio(marca);
        String sistemaOperativo = obtenerSistemaOperativo(marca);
        System.out.println("El precio es: " + precio);
        System.out.println("El modelo es: " + modelo);
        System.out.println("Tiene descuento: " + tieneDescuento);
        System.out.println("Stock: " + stock);
        System.out.println("Sistema operativo: " + sistemaOperativo);
        System.out.println("--- Beneficios del producto ---");
        for (int i = 1; i <= 3; i++) {
            System.out.println("Beneficio " + i + ": Garantia de fabrica incluida");
        }
    }

    static double obtenerPrecio(int marca) {
        double precio = 0;

        if (marca == 0) {
            precio = 100;
        } else if (marca == 1) {
            precio = 60;
        } else if (marca == 2) {
            precio = 70;
        } else {
            precio = 50.0;
        }
        return precio;

    }

    static String obtenerSistemaOperativo(int marca) {
        String so;
        switch (marca) {
            case 0:
                so = "iOS";
                break;
            case 1:
                so = "Windows";
                break;
            case 2:
                so = "Android";
                break;
            default:
                so = "Desconocido";
                break;
        }
        return so;
    }

}