#!/bin/bash
# Instala un servidor de Minecraft Java en Amazon Linux 2023
# Se pega en "Datos de usuario" al crear la instancia de EC2
set -e

# Cambia estos valores
URL_SERVIDOR="pega_aqui_la_direccion_de_server.jar"
ACEPTO_EULA="false"          # Cambia a true después de leer https://www.minecraft.net/es-es/eula
JAVA="java-21-amazon-corretto-headless"
MEMORIA="4G"

dnf install -y "$JAVA"

# Usuario sin inicio de sesión: el juego no necesita permisos de administración
useradd --system --home-dir /opt/minecraft --shell /sbin/nologin minecraft
mkdir -p /opt/minecraft
cd /opt/minecraft
curl --fail --location --output server.jar "$URL_SERVIDOR"
echo "eula=$ACEPTO_EULA" > eula.txt
chown -R minecraft:minecraft /opt/minecraft

cat > /etc/systemd/system/minecraft.service <<EOF
[Unit]
Description=Servidor de Minecraft
After=network-online.target
Wants=network-online.target

[Service]
User=minecraft
WorkingDirectory=/opt/minecraft
ExecStart=/usr/bin/java -Xms1G -Xmx$MEMORIA -jar server.jar nogui
Restart=on-failure
# Java responde 143 cuando se apaga con normalidad
SuccessExitStatus=0 143

[Install]
WantedBy=multi-user.target
EOF

systemctl daemon-reload
systemctl enable --now minecraft
