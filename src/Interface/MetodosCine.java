package Interface;

import java.util.List;

import Dominio.Peliculas;

public interface MetodosCine {
	
	public void guardar(Peliculas pelicula);
	
	public List <Peliculas> mostrar();
	
	public Peliculas buscar (String nombre);
	
	public void editar(String genero, int stock);
	
	public void eliminar(String nombre);

}
