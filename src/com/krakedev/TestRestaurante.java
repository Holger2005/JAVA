package com.krakedev;

public class TestRestaurante {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Restaurante 1
		Restaurantes rest1;
		
		//Restaurante 2
		Restaurantes rest2;
		
		//Modificación datos restaurante 1
		rest1 = new Restaurantes();
		
		rest1.nombre = "KFC";
		rest1.direcion = "Via Aloag - Santo Domingo KM 25";
		rest1.calificacion= 5;
		
		//Modificación datos restaurante 2
		rest2 = new Restaurantes();
		
		rest2.nombre = "Pizza";
		rest2.direcion = "Santo Domingo via Quevedo Km 17";
		rest2.calificacion= 3;
		
		//Presentación datos restaurante 1
		System.out.println("============Restaurante 1 ========= ");
		System.out.println("Nombre: " +rest1.nombre);
		System.out.println("Dirección: " +rest1.direcion);
		System.out.println("Calificación: " +rest1.calificacion);
		
		//Presentación datos restaurante 2
		System.out.println("============Restaurante 2 ========= ");
		System.out.println("Nombre: " +rest2.nombre);
		System.out.println("Dirección: " +rest2.direcion);
		System.out.println("Calificación: " +rest2.calificacion);
	}

}
