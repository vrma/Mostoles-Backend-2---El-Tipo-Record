/* El tipo Record no lo busques en la documentacion 
 * de Java 8 porque es posterior:
 * 
 * Automatiza todo lo que normalmente hacemos con una clase
 * bien diseñada, que:
 * 1- Automaticamente a las propiedades les pone
 * modificador de acceso privado
 * 2- Genera los metodos de acceso 
 * con el mismo nombre que las propiedades del Record, solo
 * los equivalente a los getters 
 * 3- Genera los constructores sin parametro y el que incluye
 * todos los campos del record
 * 4- Genera los metotodos toString(), equals and hashCode() 
 * 
 * Entonces ¿Ya no se necesitan las clases? 
 * Rta: Si, se siguen necesitando en aquellas situaciones donde
 * sea necesario modificar el objeto creado, porque el Record es 
 * INMUTABLE (Una vez creado no se puede modificar)
 * 
 * El Record tampoco se puede heredar ni el hereda de nadie
 * 
 * El Record si puede implementar interfaces (NO hemos estudiado las 
 * interfaces todavia
 * 
 * El Record es especialmente util para los DTOs (Data Transfer Objects)
 * que tampoco hemos estudiado todavia 
 * 
 * ¿Para que el Record necesita de Lombok?
 * 
 * En principio Para NADA, pero si utilizas el Patron Builder del 
 * Lombok te facilita la creacion o Instanciacion */

package com.example;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.Builder;

@Builder
public record Estudiante(
		String nombre, 
		String apellido1, 
		String apellido2,
		Genero genero,
		int totalAsignaturas,
		LocalDate fechaAlta,
		LocalDate fechaNacimiento,
		Facultad facultad,
		BigDecimal beca) {

}
