import java.math.BigDecimal;
import java.time.LocalDate;

import com.example.Estudiante;
import com.example.Facultad;
import com.example.Genero;

void main() {
	
	/* Ejemplo del tipo BigDecimal, especialmente creado para almacenar 
	 * currency (moneda) */
	BigDecimal salario;
	
	salario = new BigDecimal("3500.45");
			
	// Imprimir el salario como en java 25, io.println("Salario: " + salario);
	IO.println("Salario: " + salario);

	/* Instanciacion de 5 estudiantes: 2 de Genero HOMBRE y 3 de Genero MUJER */
	Estudiante carlos = new Estudiante("Carlos", "Pérez", "Gómez", Genero.HOMBRE, 5,
			LocalDate.of(2024, 9, 1), LocalDate.of(2003, 2, 14), Facultad.INFORMATICA,
			new BigDecimal("1200.00"));
	Estudiante luis = new Estudiante("Luis", "Ramírez", "Díaz", Genero.HOMBRE, 4,
			LocalDate.of(2023, 9, 5), LocalDate.of(2002, 7, 30), Facultad.INGENIERIA,
			BigDecimal.ZERO);
	Estudiante ana = new Estudiante("Ana", "García", "López", Genero.MUJER, 5,
			LocalDate.of(2024, 9, 1), LocalDate.of(2004, 1, 22), Facultad.BIOLOGIA,
			new BigDecimal("1500.50"));
	Estudiante maria = new Estudiante("María", "Torres", "Ruiz", Genero.MUJER, 6,
			LocalDate.of(2022, 9, 6), LocalDate.of(2001, 11, 3), Facultad.CIENCIAS,
			new BigDecimal("800.00"));
	Estudiante lucia = new Estudiante("Lucía", "Fernández", "Mora", Genero.MUJER, 3,
			LocalDate.of(2025, 1, 15), LocalDate.of(2005, 5, 9), Facultad.INFORMATICA,
			BigDecimal.ZERO);

	IO.println(carlos);
	IO.println(luis);
	IO.println(ana);
	IO.println(maria);
	IO.println(lucia);
	
}
