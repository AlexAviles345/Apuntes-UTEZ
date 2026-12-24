#!/bin/bash

echo "Creando empaquetado"
tar -cvf paquete.tar ../proyecto/*

echo "Creando comprimido"
gzip -rvk paquete.tar
mv paquete.tar.gz ../respaldo/
rm paquete.tar

if [ $? -eq 0 ]; then
        echo "Respaldo realizado exitosamente"
else
        echo "Error al crear el respaldo"
fi
