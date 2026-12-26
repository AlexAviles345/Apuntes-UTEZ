#!/bin/bash
# Instala Apache, PHP y WordPress en Amazon Linux 2023
# Se pega en "Datos de usuario" al crear la instancia de EC2
set -e

dnf upgrade -y
dnf install -y httpd wget php php-fpm php-mysqli php-json php-gd php-mbstring php-xml

# Descarga la versión más reciente y la copia a la carpeta pública
cd /tmp
wget https://wordpress.org/latest.tar.gz
tar -xzf latest.tar.gz
cp -r wordpress/. /var/www/html/
rm -rf wordpress latest.tar.gz

# Apache necesita escribir para instalar temas y complementos
chown -R apache:apache /var/www/html

systemctl enable --now php-fpm httpd
