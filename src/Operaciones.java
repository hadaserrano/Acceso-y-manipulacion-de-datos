import java.io.*;
import java.sql.SQLOutput;
import java.util.ArrayList;

public class Operaciones {
    public static void main(String[] args) {

        ArrayList<Cliente> listaClientes = new ArrayList<>();
        listaClientes.add(new Cliente(28, "Jenny", "jenny@hotmail.com"));
        listaClientes.add(new Cliente(26, "Nerea", "nerea@hotmail.com"));
        listaClientes.add(new Cliente(24, "Marta", "marta@hotmail.com"));

        ArrayList<Pedido> listaPedidos = new ArrayList<>();
        listaPedidos.add(new Pedido(12, 26, 2, "Camisa"));
        listaPedidos.add(new Pedido(14, 28, 3, "Pantalon corto"));
        listaPedidos.add(new Pedido(13, 24, 4, "Pantalon largo"));
        listaPedidos.add(new Pedido(15, 26, 1, "Trench coat"));
        listaPedidos.add(new Pedido(16, 24, 2, "Falda"));

        exportarCliente("src/resources/escritura.txt",listaClientes);
        exportarPedido("src/resources/escrituraPedido.txt",listaPedidos);
        escribirObjeto("src/resources/escribirObjeto.dat", listaClientes);
        leerObjeto("src/resources/escribirObjeto.dat", Cliente.class);
    }

    public static void exportarCliente(String path, ArrayList<Cliente> listaClientes) {

        File file = new File(path);
        PrintWriter printWriter = null;

        try {
            printWriter = new PrintWriter(new FileWriter(file, true));
            printWriter.println("id, nombre, email");
            for (Cliente cliente : listaClientes) {
                printWriter.println(cliente.toString());
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            assert printWriter != null;
            printWriter.close();
        }
    }

    public static void exportarPedido(String path, ArrayList<Pedido> listaPedidos) {
        File file = new File(path);
        PrintWriter printWriter = null;
        try {
            printWriter = new PrintWriter(new FileWriter(file, true));
            printWriter.println("id, clienteId, cantidad, producto");
            for (Pedido pedido : listaPedidos) {
                printWriter.println(pedido.toString());
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            assert printWriter != null;
            printWriter.close();
        }
    }

    public static <T> void escribirObjeto(String path, ArrayList<T> listaObjetos) {
        File file = new File(path);

        FileOutputStream fos = null;
        ObjectOutputStream oos = null;

        try {
            fos = new FileOutputStream(file);
            oos = new ObjectOutputStream(fos);
            for (T objeto : listaObjetos) {
                oos.writeObject(objeto);
            }
        } catch (FileNotFoundException e) {
            System.out.println("El fichero no existe");
        } catch (IOException e) {
            System.out.println("No tienes permisos de escritura");
        } finally {
            try {
                oos.close();
            } catch (IOException | NullPointerException e) {
                System.out.println("Error al cerrar el fichero");
            }
        }
    }

    public static <T> ArrayList<T> leerObjeto(String path, Class<T> clase) {
        ArrayList<T> listaObjetos = new ArrayList<T>();
        File file = new File(path);
        FileInputStream fis = null;
        ObjectInputStream ois = null;

        System.out.println("Leyendo archivo: " + path);
        System.out.println("Archivo existe: " + file.exists());
        System.out.println("Tamaño del archivo: " + file.length() + " bytes");

        try {
            fis = new FileInputStream(file);
            ois = new ObjectInputStream(fis);
            int contador = 0;

            while (true) {
                try {
                    T objeto = (T) ois.readObject();
                    listaObjetos.add(objeto);
                    contador++;
                    System.out.println("Objeto " + contador + " leído: " + objeto.toString());
                } catch (EOFException e) {
                    System.out.println("Fin del archivo. Total objetos leídos: " + contador);
                    break;
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error, el fichero no se encuentra");
        } catch (IOException e) {
            System.out.println("No tienes permisos de lectura");
        } catch (ClassNotFoundException | ClassCastException e) {
            System.out.println("Error en la clase de lectura: " + e.getMessage());
        } finally {
            try {
                if (ois != null) {
                    ois.close();
                }
            } catch (IOException | NullPointerException e) {
                System.out.println("Error en el cerrado");
            }
        }

        System.out.println("Total objetos en lista: " + listaObjetos.size());
        return listaObjetos;
    }

}