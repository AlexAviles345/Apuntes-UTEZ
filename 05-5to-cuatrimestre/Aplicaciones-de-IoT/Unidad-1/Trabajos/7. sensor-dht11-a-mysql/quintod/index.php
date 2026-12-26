<?php

$temperatura = $_GET['temp'];
$humedad = $_GET['hum'];

echo "La temperatura es: ".$temperatura." <br>La humedad es: ".$humedad;

$usuario = "root";
$contrasena = "";
$servidor = "localhost:8111";
$basededatos = "dhtquintod";

$conexion = mysqli_connect( $servidor, $usuario, "" ) or die ("No se ha podido conectar al servidor de Base de datos");

$db = mysqli_select_db( $conexion, $basededatos ) or die ( "No se ha podido seleccionar la base de datos" );

$consulta = "INSERT INTO datos (fecha, temperatura, humedad) VALUES (CURRENT_TIMESTAMP, ".$temperatura.", ".$humedad.")";

$resultado = mysqli_query( $conexion, $consulta );

?>
