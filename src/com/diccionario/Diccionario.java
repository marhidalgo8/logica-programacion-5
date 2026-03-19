package com.diccionario;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Diccionario {
		
		private Map<String, String> diccionario = new HashMap<>();
		
		public Diccionario () {
			
			diccionario.put("borrar", "delete");
			diccionario.put("agregar", "add");
			diccionario.put("copiar", "copy");
			diccionario.put("pegar", "paste");
			diccionario.put("insertar", "insert");
			diccionario.put("actualizar", "refresh");
			diccionario.put("bucle", "loop");
			diccionario.put("fuente", "source");
			diccionario.put("vacio", "empty");
			diccionario.put("depurar", "debug");
			diccionario.put("archivo", "file");
			diccionario.put("servidor", "server");
			diccionario.put("usuario", "user");
			diccionario.put("red", "network");
			diccionario.put("interfaz", "interface");
			diccionario.put("herencia", "inheritance");
			diccionario.put("hilo", "thread");
			diccionario.put("base_de_datos", "database");
			diccionario.put("arreglo", "array");
			diccionario.put("cadena", "string");
			
		}//diccionario method
		

	    // Método para obtener la traducción
	    public String traducir(String palabraEspanol) {
	        return diccionario.get(palabraEspanol);
	    }//traducir
	    
	 // Método para obtener 5 palabras al azar en español
	    public List<String> obtener5Azar() {
	        List<String> listaEsp = new ArrayList<>(diccionario.keySet());
	        Collections.shuffle(listaEsp); // Mezclamos la lista 🎲
	        return listaEsp.subList(0, 5); // Tomamos las primeras 5
	    }//obtener 5al azar

	    // Método para validar si la traducción es correcta
	    public boolean comprobarTraduccion(String esp, String ing) {
	        return diccionario.get(esp).equalsIgnoreCase(ing);
	    }//validacion 
	

}//class diccionario
