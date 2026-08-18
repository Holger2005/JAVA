package com.krakedev;

public class TestPlato {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Plato platoA;
		Plato platoB;
		Plato platoC;
		
		platoA = new Plato();
		
		System.out.println("===========Plato 1 Creado===========");
		System.out.println("Tipo: " +platoA.tipo);
		System.out.println("Nombre: " +platoA.nombre);
		System.out.println("Precio: " +platoA.precio);
		System.out.println("Disponible: " +platoA.disponible);
		
		platoA.tipo = "Entrada";
		platoA.nombre = "Continental";
		platoA.precio = 2.75;
		platoA.disponible = true;
		
		System.out.println("===========Plato 1 Valor Asignado===========");
		System.out.println("Tipo: " +platoA.tipo);
		System.out.println("Nombre: " +platoA.nombre);
		System.out.println("Precio: " +platoA.precio);
		System.out.println("Disponible: " +platoA.disponible);
		
		platoB = new Plato();
		
		System.out.println("===========Plato 2 Creado===========");
		System.out.println("Tipo: " +platoB.tipo);
		System.out.println("Nombre: " +platoB.nombre);
		System.out.println("Precio: " +platoB.precio);
		System.out.println("Disponible: " +platoB.disponible);
		
		platoB.tipo = "Plato Fuerte";
		platoB.nombre = "Encocado de camarón";
		platoB.precio = 3.25;
		platoB.disponible = true;
		
		System.out.println("===========Plato 2 Valor Asignado===========");
		System.out.println("Tipo: " +platoB.tipo);
		System.out.println("Nombre: " +platoB.nombre);
		System.out.println("Precio: " +platoB.precio);
		System.out.println("Disponible: " +platoB.disponible);
		
		platoC = new Plato();
		
		System.out.println("===========Plato 3 Creado===========");
		System.out.println("Tipo: " +platoC.tipo);
		System.out.println("Nombre: " +platoC.nombre);
		System.out.println("Precio: " +platoC.precio);
		System.out.println("Disponible: " +platoC.disponible);
		
		platoC.tipo = "Postre";
		platoC.nombre = "Helado";
		platoC.precio = 1.75;
		platoC.disponible = false;
		
		System.out.println("===========Plato 3 Valor Asignado===========");
		System.out.println("Tipo: " +platoC.tipo);
		System.out.println("Nombre: " +platoC.nombre);
		System.out.println("Precio: " +platoC.precio);
		System.out.println("Disponible: " +platoC.disponible);
		
	}

		


}
