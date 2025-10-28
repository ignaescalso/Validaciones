import java.util.Scanner;
import java.util.ArrayList;
import java.util.Arrays;

public class Main {

	public static void main(String[] args) {

		// Validaciones
		
	// Al finalizar, imprimir Producto válido con sus datos o el mensaje de error correspondiente.

	Scanner sc = new Scanner(System.in);	
		
	Producto producto1 = new Producto();
	
	
	// Pedido de Codigo.
	
	do {
	System.out.println("Ingrese el código del nuevo producto (debe tener exactamente 8 números):");
    producto1.codigo = sc.nextLine().trim();
	
    if (producto1.codigo.matches("\\d{8}") && !producto1.codigo.isBlank()) {
    	System.out.println("Código aceptado: " + producto1.codigo);
    	break;
		} else {
		System.out.println("Debe ingresar 8 caracteres.");
		}
	} while (true);
	
	// Pedido de nombre.
	
	do {
	    System.out.println("Ingrese el nombre del nuevo producto (debe tener entre 3 y 50 letras):");
	    producto1.nombre = sc.nextLine().trim();

	    if (!producto1.nombre.isBlank() && producto1.nombre.length() >= 3 && producto1.nombre.length() <= 50) {
	        System.out.println("Nombre aceptado: " + producto1.nombre);
	        break; 
	    } else {
	        System.out.println("Debe ingresar un nombre que tenga de 3 a 50 letras.");
	    }
	} while (true);
	
	// Pedido de precio
	
	do {
		System.out.println("Ingrese el precio del nuevo producto");
	    producto1.precio = sc.nextDouble();
	    sc.nextLine();
	    if(producto1.precio>=0) {
	    	System.out.println("Precio aceptado: " + producto1.precio);
	    	break;
			} else {
			System.out.println("Debe ingresar un precio superior a 0.");
			}
		} while (true);
	
	// Pedido de Categoria.
	
	boolean categoriaValida = false;
		
		while (!categoriaValida) {
		    System.out.println("Elija la categoría del producto:");
		    System.out.println("1. HOGAR");
		    System.out.println("2. TECNO");
		    System.out.println("3. ALIMENTOS");

		    int opcionCat = sc.nextInt();

		    switch (opcionCat) {
		        case 1:
		            producto1.setCategoria("HOGAR");
		            System.out.println("Elegiste la opción 1: HOGAR");
		            categoriaValida = true;
		            break;

		        case 2:
		            producto1.setCategoria("TECNO");
		            System.out.println("Elegiste la opción 2: TECNO");
		            categoriaValida = true;
		            break;

		        case 3:
		            producto1.setCategoria("ALIMENTOS");
		            System.out.println("Elegiste la opción 3: ALIMENTOS");
		            categoriaValida = true;
		            break;

		        default:
		            System.out.println("Opción no válida. Intentá nuevamente.");
		            
		            break;
		    }
		}
		
		System.out.println("DATOS DEL PRODUCTO");
		System.out.println("CODIGO: " + producto1.getCodigo());
		System.out.println("NOMBRE: " + producto1.getNombre());
		System.out.println("PRECIO: $" + producto1.getPrecio());
		System.out.println("CATEGORIA: " + producto1.getCategoria());
		
		
	}

}
