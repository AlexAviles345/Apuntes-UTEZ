Algoritmo PerimetroFiguras
	Definir lado, radio, perimetroF como Real;
	Definir figura como Cadena;
	Definir opc, ladosTriangulo como Entero;
	ladosTriangulo <- 1;
	perimetroF <- 0;
	lado <- 0;
	
	Escribir "Menu";
	Escribir "1.- Perimetro de un cuadrado: ";
	Escribir "2.- Perimetro de un triangulo: ";
	Escribir "3.- Perimetro de un circulo: ";
	Escribir "Selecciona una opcion:";
	Leer opc;
	
	Si opc = 1 Entonces
		figura <- "cuadrado";
		Escribir "Ingrese la medida de un lado del cuadrado: ";
		Leer lado;
		perimetroF <- lado * 4;
	Fin Si
	
	Si opc = 2 Entonces
		figura <- "triangulo";
		Mientras ladosTriangulo <= 3 Hacer
			Escribir "Ingrese la medida del lado " , ladosTriangulo, " del triangulo: ";
			Leer lado;
			perimetroF <- perimetroF + lado;
			ladosTriangulo = ladosTriangulo + 1;
		Fin Mientras
	Fin Si
	
	Si opc = 3 Entonces
		figura <- "circulo";
		Escribir "Ingrese la medida del radio del circulo: ";
		Leer radio;
		perimetroF <- 2 * 3.1416 * radio;
	Fin Si
	
	Si opc <> 1 y opc <> 2 y opc <> 3 Entonces
		Escribir "Opcion incorrecta";
	SiNo
		Escribir "El perimetro del ", figura, " es: ", perimetroF;
	Fin Si	
	
FinAlgoritmo
