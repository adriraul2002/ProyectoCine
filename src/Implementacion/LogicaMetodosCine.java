package Implementacion;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import Dominio.Peliculas;

//import Dominio.Peliculas;

public class LogicaMetodosCine {

	private List<Peliculas> lista = new ArrayList<Peliculas>();

	public void guardar(Peliculas pelicula) {
		boolean bandera = false;

		for (Peliculas p : lista) {
			if (p.getNombre().equalsIgnoreCase(pelicula.getNombre())) {
				System.out.println("Ya existe esa pelicula y no se puede agregar");
				bandera = true;
				break;
			}

		}
		if (!bandera) {
			lista.add(pelicula);
			System.out.println("Se agrego la pelicula");
		}
	}

	public List<Peliculas> mostrar() {
		List<Peliculas> listaNueva = lista;
		// TODO Auto-generated method stub
		return listaNueva;
	}

	public Peliculas buscar(String nombre) {
		//Bloque para buscar
		Peliculas encontrada = lista.stream()
		        .filter(p -> p.getNombre().equalsIgnoreCase(nombre))
		        .findFirst()
		        .orElse(null);
		//Bloque para buscar
		return encontrada;
	}

	public void editar(String nombre, String genero, int stock) {
		//Bloque para buscar
				Peliculas encontrada = lista.stream()
				        .filter(p -> p.getNombre().equalsIgnoreCase(nombre))
				        .findFirst()
				        .orElse(null);
				//Bloque para buscar

			encontrada.setGenero(genero);
			encontrada.setStock(stock);
		
	}

	public void eliminar(String nombre) {
		//Bloque para buscar
		Peliculas encontrada = lista.stream()
		        .filter(p -> p.getNombre().equalsIgnoreCase(nombre))
		        .findFirst()
		        .orElse(null);
		//Bloque para buscar
		lista.remove(lista.indexOf(encontrada));
	}

}
