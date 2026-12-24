import java.util.Scanner;

public class Alumnos {

	// Definir arreglos globales
	static String[] nombres;
	static int[] edades;
	static double[] calificaciones;
	static boolean encabezadoTabla = false;

	public static void main(String[] args) throws Exception {
		// Definir variables
		Scanner leer = new Scanner(System.in);
		int opc, numAlumnos;

		System.out.print("Ingrese el numero de estudiantes del grupo: ");
		numAlumnos = leer.nextInt();

		// Darle tamaño a los arreglos
		nombres = new String[numAlumnos];
		edades = new int[numAlumnos];
		calificaciones = new double[numAlumnos];

		do {
			// Menu para el usuario
			System.out.println("\n======= Menu =======");
			System.out.println("1.- Agregar alumnos");
			System.out.println("2.- Buscar alumno");
			System.out.println("3.- Mostrar alumnos");
			System.out.println("4.- Actualizar datos de alumno");
			System.out.println("5.- Salir");
			System.out.println("====================");
			System.out.print("\nElija una opcion: ");
			opc = leer.nextInt();

			switch (opc) {
				// Opcion para ingresar datos de un alumno
				case 1:
					int pos = posicionVacia();
					if (pos != -1) {

						System.out.print("\nIngrese el nombre del alumno: ");
						leer.nextLine(); // NextLine para eliminar salto de linea en buffer ocasionado por el
											// nextInt anterior
						nombres[pos] = leer.nextLine();

						do {
							System.out.print("Ingrese su edad: ");
							edades[pos] = leer.nextInt();
							if (edades[pos] <= 0 || edades[pos] > 100)
								System.out.println("Edad incorrecta, solo valores permitidos entre 1 y 100");
						} while (edades[pos] <= 0 || edades[pos] > 100);

						do {
							System.out.print("Ingrese su calificacion: ");
							calificaciones[pos] = leer.nextDouble();

							if (!(calificaciones[pos] >= 0 && calificaciones[pos] <= 10))
								System.out.println("Calificacion incorrecta, solo valores entre 0 y 10");
						} while (!(calificaciones[pos] >= 0 && calificaciones[pos] <= 10));

						System.out.println("\nInformacion registrada correctamente!!");

					} else {
						System.out
								.println("\nEl grupo esta lleno, la capacidad maxima es de " + numAlumnos + " alumnos");
					}
					break;

				// Opcion para buscar estudiantes
				case 2:
					String cadena2 = "";
					System.out.print("Nombre del estudiante a buscar: ");
					leer.nextLine(); // nextLine para eliminar el salto de linea en buffer
					String nombre = leer.nextLine();
					for (int i = 0; i < nombres.length; i++) {
						if (nombres[i] != null) {
							if (nombres[i].equalsIgnoreCase(nombre)) {
								// System.out.println(nombres[i] + " " + edades[i] + " " + calificaciones[i]);
								cadena2 += construirTabla(i, true);
								System.out.print("\nINFORMACION DE " + nombre.toUpperCase());
								System.out.println(cadena2);
								break;
							}
							if (i == nombres.length - 1 && !nombres[i].equalsIgnoreCase(nombre)) {
								System.out.println("\nEl alumno " + nombre + " no existe en nuestros registros");
							}
						} else {
							System.out.println("\nEl alumno " + nombre + " no existe en nuestros registros");
							break;
						}
					}
					break;

				// Opcion para mostrar todos los alumnos
				case 3:
					String cadena = "";
					if (nombres[0] != null) {
						for (int i = 0; i < nombres.length; i++) {
							// System.out.println(nombres[i] + " " + edades[i] + " " + calificaciones[i]);
							cadena += construirTabla(i, false);
							if (nombres[i] == null) {
								break;
							}
						}

						System.out.print("\nTABLA DE ESTUDIANTES");
						System.out.println(cadena);
					} else {
						System.out.println("\nActualmente no existen alumnos registrados");
					}
					break;

				case 4:
					cadena2 = "";
					System.out.print("\nNombre del estudiante que desea modificar: ");
					leer.nextLine(); // nextLine para eliminar el salto de linea en buffer
					nombre = leer.nextLine();
					for (int i = 0; i < nombres.length; i++) {
						if (nombres[i] != null) {
							if (nombres[i].equalsIgnoreCase(nombre)) {
								// System.out.println(nombres[i] + " " + edades[i] + " " + calificaciones[i]);
								cadena2 += construirTabla(i, true);
								System.out.print("\nINFORMACION DE " + nombre.toUpperCase());
								System.out.println(cadena2);

								// A parti de aqui, todo esto se encarga de actualizar los datos del alumno
								int opc2;
								do {
									System.out.println("\n¿Desea actualizar tambien el nombre?");
									System.out.println("1.- Si");
									System.out.println("2.- No");
									System.out.print("Elija una opcion: ");
									opc2 = leer.nextInt();
									if (opc2 != 1 && opc2 != 2)
										System.out.println("Opcion incorrecta");
								} while (opc2 != 1 && opc2 != 2);

								if (opc2 == 1) {
									System.out.print("\nIngrese el nuevo nombre del alumno: ");
									leer.nextLine();
									nombres[i] = leer.nextLine();
								}

								do {
									System.out.print("Ingrese la nueva edad: ");
									edades[i] = leer.nextInt();
									if (edades[i] <= 0 || edades[i] > 100)
										System.out.println("Edad incorrecta, solo valores permitidos entre 1 y 100");
								} while (edades[i] <= 0 || edades[i] > 100);

								do {
									System.out.print("Ingrese la nueva calificacion: ");
									calificaciones[i] = leer.nextDouble();

									if (!(calificaciones[i] >= 0 && calificaciones[i] <= 10))
										System.out.println("Calificacion incorrecta, solo valores entre 0 y 10");
								} while (!(calificaciones[i] >= 0 && calificaciones[i] <= 10));

								System.out.println("\nInformacion actualizada correctamente!!");
								break;
							}
							if (i == nombres.length - 1 && !nombres[i].equalsIgnoreCase(nombre)) {
								System.out.println("\nEl alumno " + nombre + " no existe en nuestros registros");
							}
						} else {
							System.out.println("\nEl alumno " + nombre + " no existe en nuestros registros");
							break;
						}
					}
					break;

				case 5:
					System.out.println("\nSaliendo del programa...\n");
					break;

				default:
					System.out.println("\nOpcion incorrecta");
			}
		} while (opc != 5);
	}

	/*
	 * LOS METODOS QUE HICE SOLO SIRVEN PARA DARLE ESTETICA A LO QUE VE EL USUARIO,
	 * SOLO EL PRIMERO
	 * SIRVE PARA BUSCAR UNA POSICION VACIA PARA LLENAR EN EL ARREGLO
	 */

	// Metodo que sirve para agregar un alumno en la primera posicion vacia del
	// arreglo
	public static int posicionVacia() {
		int posicionVacia = -1;
		for (int i = 0; i < nombres.length; i++) {
			if (nombres[i] == null) {
				posicionVacia = i;
				break;
			}
		}
		return posicionVacia;
	}

	// Metodo que crea la tabla de la opcion "Mostrar alumnos"
	public static String construirTabla(int posArreglo, boolean unElemento) {
		int mayorN = 6; // palabra 'Nombre' tiene 6 letras
		int mayorE = 4; // palabra 'Edad' tiene 4 letras
		int mayorC = 12; // palabra 'Calificacion' tiene 12 letras
		String cadena = "", linea;

		// Aqui se determina cual sera el tamaño de cada columna de la tabla
		for (int i = 0; i < nombres.length; i++) {
			if (nombres[i] != null) {
				if (mayorN < nombres[i].length()) {
					mayorN = nombres[i].length();
				}
				if (mayorE < String.valueOf(edades[i]).length()) {
					mayorE = String.valueOf(edades[i]).length();
				}
				if (mayorC < String.valueOf(calificaciones[i]).length()) {
					mayorE = String.valueOf(calificaciones[i]).length();
				}
			} else {
				break;
			}
		}

		// Crea las lineas que dividen a la tabla horizontalmente
		linea = crearLineasHorizontales(mayorN);
		linea += crearLineasHorizontales(mayorE);
		linea += crearLineasHorizontales(mayorC);

		// Aqui se crea el encabezado de la tabla
		if (encabezadoTabla == false) {
			encabezadoTabla = true;
			// Hace los renglones de cada fila de la tabla
			cadena = "\n" + linea + "\n";
			cadena += crearRenglonTabla("|", mayorN, "Nombre", true);
			cadena += crearRenglonTabla("|", mayorE, "Edad", false);
			cadena += crearRenglonTabla("|", mayorC, "Calificacion", false) + "\n";
			cadena += linea + "\n";
		}

		// Aqui se imprimen los datos de la tabla
		if (nombres[posArreglo] != null) {
			// System.out.println(nombres[i] + " " + edades[i] + " " + calificaciones[i]);
			cadena += crearRenglonTabla("|", mayorN, nombres[posArreglo], true);
			cadena += crearRenglonTabla("|", mayorE, String.valueOf(edades[posArreglo]), false);
			cadena += crearRenglonTabla("|", mayorC, String.valueOf(calificaciones[posArreglo]), false) + "\n";
		} else {
			cadena += linea;
			encabezadoTabla = false;
		}

		/*
		 * En caso de que solo se haya pedido construir una tabla con un elemento,
		 * o que el ultimo elemento del arreglo no sea igual a null y que la posicion a
		 * imprimir no sea la ultima del arreglo
		 */
		if (unElemento || (nombres[nombres.length - 1] != null && posArreglo == nombres.length - 1)) {
			cadena += linea;
			encabezadoTabla = false;
		}

		return cadena;
	}

	// Metodo que se encarga de crear las lineas horizontales que dividen a la tabla
	public static String crearLineasHorizontales(int mayor) {
		String cadena = "---";

		for (int i = 0; i < mayor; i++) {
			cadena += "-";
		}
		cadena += "---";

		return cadena;
	}

	// Metodo que se encarga de crear cada renglon de la tabla
	public static String crearRenglonTabla(String separador, int mayor, String palabra, boolean inicioRenglon) {
		String titulos = separador + "  " + palabra;

		// If en caso de que la columna corresponda al inicio de la fila
		if (inicioRenglon) {
			titulos = separador + "  " + palabra;
		} else {
			titulos = "  " + palabra;
		}

		/*
		 * Si el tamaño de la palabra es menor al tamaño de la columna,
		 * entonces agrega espacios en la casila para que se
		 * alinie con el borde de la columna
		 */
		if (mayor - palabra.length() != 0) {
			for (int i = 0; i < (mayor - palabra.length()); i++) {
				titulos += " ";
			}
			titulos += "  " + separador;
		} else {
			titulos += "  " + separador;
		}
		return titulos;
	}
}
