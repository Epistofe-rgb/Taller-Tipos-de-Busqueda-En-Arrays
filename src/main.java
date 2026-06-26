import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class main {
    static void main() {
        //Inicializacion de scanner para interaccion con el programa
        Scanner sc = new Scanner(System.in);
        //Inicializacion del array que vamos a usar
        ArrayList<Objeto> listaObjetos = new ArrayList<>();
        //Inicializacion de varaibles
        boolean encontrado = false;
        String buscar;
        int opc;
        Objeto objetoAEliminar = null;
        //Inicializamos objetos para prueba
        Objeto objeto1 = new Objeto("001", "MONITOR", 450);
        Objeto objeto2 = new Objeto("002", "TECLADO", 35);
        Objeto objeto3 = new Objeto("003", "MOUSE", 25);
        //Agregamos datos para probar
        listaObjetos.addAll(Arrays.asList(objeto1, objeto2, objeto3));
        //Presentacion de menu para seleccionar tipo de eliminacion
        do {
            StringBuffer sb = new StringBuffer("ESCOJA UN TIPO DE ELIMINACION:");
            sb.append("\n1)Eliminacion por ForEach, usando metodo remove");
            sb.append("\n2)Eliminacion por ForEach, usando indice del objeto");
            sb.append("\n3)Eliminacion por For normal usando indice del objeto");
            sb.append("\n4)Mostrar Objetos en lista (guardados)");
            System.out.println(sb);
            //lectura del metodo de eliminacion
            opc = Integer.parseInt(sc.nextLine());
            switch (opc) {
                case 1 -> {
                    try {
                        encontrado = false;
                        System.out.println("------------ELIMINACION POR METEDO REMOVE----------");
                        System.out.println("Ingrese codigo de producto:");
                        buscar = sc.nextLine();
                        for (Objeto p : listaObjetos) {
                            if (buscar.equalsIgnoreCase(p.getCodigo())) {
                                encontrado = true;
                                System.out.println("OBJETO ENCONTRADO!");
                                System.out.println("Seguro que desea eliminar el producto " + p.getNombre());
                                System.out.println("1) Si       2)No");
                                int aux = Integer.parseInt(sc.nextLine());
                                if (aux == 1) {
                                    objetoAEliminar = p;
                                }
                            }
                        }
                        if (objetoAEliminar != null) {
                            listaObjetos.remove(objetoAEliminar);
                            System.out.println("Producto eliminado correctamente.");
                        } else if (!encontrado) {
                            System.out.println("Objeto con código " + buscar + " no encontrado.");
                        } else {
                            System.out.println("Eliminación cancelada.");
                        }
                        if (!encontrado) {
                            System.out.println("Objeto de codigo : " + buscar + " no encontrado");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Error: debe ingresar un número válido.");
                    } catch (Exception e) {
                        System.out.println("Ocurrió un error inesperado.");
                    }
                }
                case 2 -> {
                    try {
                        encontrado = false;
                        System.out.println("------------ELIMINACION POR FOREACH E INDICE----------");
                        System.out.println("Ingrese codigo de producto:");
                        buscar = sc.nextLine();

                        int contador = 0; // ✅ contador de índice
                        int indiceAEliminar = -1; // -1 significa que no hay coincidencia

                        for (Objeto p : listaObjetos) {
                            if (p.getCodigo().equals(String.valueOf(buscar))) {
                                encontrado = true;
                                System.out.println("OBJETO ENCONTRADO!");
                                System.out.println("Seguro que desea eliminar el producto " + p.getNombre());
                                System.out.println("1) Si       2)No");
                                int aux = Integer.parseInt(sc.nextLine());
                                if (aux == 1) {
                                    indiceAEliminar = contador;
                                }
                            }
                        }
                        if (indiceAEliminar != -1) {
                            listaObjetos.remove(indiceAEliminar);
                            System.out.println("Producto eliminado correctamente.");
                        } else if (!encontrado) {
                            System.out.println("Objeto con código " + buscar + " no encontrado.");
                        } else {
                            System.out.println("Eliminación cancelada.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Error: debe ingresar un número válido.");
                    } catch (Exception e) {
                        System.out.println("Ocurrió un error inesperado.");
                    }
                }
                case 3 -> {
                    try {
                        encontrado = false;

                        System.out.println("------------ELIMINACION POR FOR NORMAL E INDICE----------");
                        System.out.println("Ingrese código de producto:");
                        buscar = sc.nextLine();

                        int indiceAEliminar = -1;

                        for (int i = 0; i < listaObjetos.size(); i++) {
                            Objeto p = listaObjetos.get(i);
                            if (p.getCodigo().equals(String.valueOf(buscar))) {
                                encontrado = true;
                                System.out.println("OBJETO ENCONTRADO!");
                                System.out.println("Seguro que desea eliminar el producto " + p.getNombre());
                                System.out.println("1) Si       2) No");
                                int aux = Integer.parseInt(sc.nextLine());
                                if (aux == 1) {
                                    indiceAEliminar = i;
                                }
                                break;
                            }
                        }

                        if (indiceAEliminar != -1) {
                            listaObjetos.remove(indiceAEliminar);
                            System.out.println("Producto eliminado correctamente.");
                        } else if (!encontrado) {
                            System.out.println("Objeto con código " + buscar + " no encontrado.");
                        } else {
                            System.out.println("Eliminación cancelada.");
                        }

                    } catch (NumberFormatException e) {
                        System.out.println("Error: debe ingresar un número válido.");
                    } catch (Exception e) {
                        System.out.println("Ocurrió un error inesperado.");
                    }
                }
                case 4 -> {
                    System.out.println("------------LISTADO DE OBJETOS----------");
                    int contador = 0;
                    for (Objeto p : listaObjetos) {
                        System.out.println("Índice: " + contador +
                                " | Código: " + p.getCodigo() +
                                " | Nombre: " + p.getNombre());
                        contador++;
                    }
                }
            }
        } while (opc!= 0);
    }
}D