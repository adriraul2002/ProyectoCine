package Main;

import java.util.Scanner;

import Dominio.Peliculas;
import Implementacion.LogicaMetodosCine;

public class Main {

	public static void main(String[] args) {
		
		LogicaMetodosCine imp = new LogicaMetodosCine();
		int opc=0;
		
		//Peliculas de prueba
		Peliculas pelicula0 = new Peliculas("Scream", "terror", 50.50f , 2);
		Peliculas pelicula1 = new Peliculas("Titanic", "drama", 48.50f , 1);
		imp.guardar(pelicula0);
		imp.guardar(pelicula1);
		
		do {
			System.out.println("MENU DE PELICULAS DEL CINE");
			System.out.println("1.- Mostrar peliculas");
			System.out.println("2.- Agregar pelicula");
			System.out.println("3.- Editar entrada");
			System.out.println("4.- Eliminar pelicula");
			System.out.println("5.- Salir\n");
			
			Scanner lectura = new Scanner(System.in);
			opc = lectura.nextInt();
			
			switch (opc) {
			case 1:
				try {
					if (imp.mostrar().size() > 0)
						System.out.println(imp.mostrar());
					else
						System.out.println("No hay registros");
					
				} catch (Exception e) {
					System.out.println("Hubo un error: \n" + e.getMessage());
				}
				
				break;
			
			case 2:
				try {
					System.out.println("AGREGAR PELICULA");
					System.out.println("Ingresa el nombre:");
					lectura = new Scanner(System.in);
					String nombre = lectura.nextLine();
					System.out.println("Ingresa el genero:");
					lectura = new Scanner(System.in);
					String genero = lectura.nextLine();
					System.out.println("Ingresa el precio:");
					lectura = new Scanner(System.in);
					float precio = lectura.nextFloat();
					System.out.println("Ingresa el stock:");
					lectura = new Scanner(System.in);
					int stock = lectura.nextInt();
					
					Peliculas nuevapelicula = new Peliculas(nombre,genero,precio,stock);
					imp.guardar(nuevapelicula);
					
				} catch (Exception e) {
					System.out.println("Hubo un error: \n" + e.getMessage());
				}
				break;
				
			case 3:
				try {
				System.out.println("EDITAR PELICULA");
				System.out.println("Ingresa el nombre:");
				lectura = new Scanner(System.in);
				String nombre = lectura.nextLine();
				
				if(imp.buscar(nombre) == null) {
					System.out.println("No existe la pelicula");
				}
				else {
					System.out.println("Editando \n");
					System.out.println(imp.buscar(nombre));
					System.out.println("Ingresa el genero:");
					lectura = new Scanner(System.in);
					String genero = lectura.nextLine();
					System.out.println("Ingresa el stock:");
					lectura = new Scanner(System.in);
					int stock = lectura.nextInt();
					imp.editar(nombre, genero, stock);
				}
				} catch (Exception e) {
					System.out.println("Hubo un error: \n" + e.getMessage());
				}
				break;
				
			case 4:
				try {
					System.out.println("ELIMINAR PELICULA");
					System.out.println("Ingresa el nombre:");
					lectura = new Scanner(System.in);
					String nombre = lectura.nextLine();
					
					if(imp.buscar(nombre) == null) {
						System.out.println("No existe la pelicula");
					}else {
						imp.eliminar(nombre);
						System.out.println("Se elimino la pelicula");
					}
					
				} catch (Exception e) {
					System.out.println("Hubo un error: \n" + e.getMessage());
				}
				
			default:
				break;
			}
		} while (opc < 5);

	}

}
