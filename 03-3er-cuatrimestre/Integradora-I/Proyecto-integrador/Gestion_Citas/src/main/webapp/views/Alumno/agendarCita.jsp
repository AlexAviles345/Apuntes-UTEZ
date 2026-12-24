<%
    // Estas lineas lo que hacen es borrar la caché, si el usuario cierra la sesión, y quiere regresar a la página de atras no lo dejaría
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate"); // HTTP 1.1.
    response.setHeader("Pragma", "no-cache"); // HTTP 1.0.
    response.setDateHeader("Expires", 0); // Proxies.
%>
<%@ page import="com.utez.edu.gestion_citas.models.UsuarioBean" %>
<%@ page import="com.utez.edu.gestion_citas.models.TramiteBean" %>
<%@ page import="java.util.List" %>
<%@ page import="com.utez.edu.gestion_citas.models.CitaBean" %>
<%@ page import="com.google.gson.Gson" %>
<%@ page import="java.util.ArrayList" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="icon" href="${pageContext.request.contextPath}/img/aguila.png" type="image/x-icon">
    <title>Agendar cita</title>

    <!--
    <link rel="stylesheet" href="css/Alumno/css_agendarCita.css">
    -->

    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css"> //img drag and drop


    <script src="https://cdn.jsdelivr.net/npm/fullcalendar@6.1.15/index.global.min.js"></script>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/Alumno/css_agendarCita.css">

</head>
<body>
<% UsuarioBean usuario = (UsuarioBean) session.getAttribute("user"); %>
<% List<TramiteBean> listaTramites = (List<TramiteBean>) request.getAttribute("listaTramites");%>
<% List<CitaBean> listaCitasEnProceso = (List<CitaBean>) request.getAttribute("listaCitasEnProceso");%>

<%

%>

<%
    if (usuario != null ) {

        // Se crean las variables que contendran los datos de las fechas
        List<String> horarios_cita = new ArrayList<String>();
        List<String> fechas_cita = new ArrayList<String>();
        List<String> horas_inicio_servicio = new ArrayList<String>();
        List<String> horas_fin_servicio = new ArrayList<String>();
        List<String> numero_ventanillas = new ArrayList<String>();

        // Se van creando los JSON que se pasaran a javascript
        for (CitaBean cita : listaCitasEnProceso){
            horarios_cita.add(cita.getHora_cita());
            fechas_cita.add(cita.getFecha_cita());
            horas_inicio_servicio.add(cita.getHora_inicio_servicio());
            horas_fin_servicio.add(cita.getHora_fin_servicio());
            numero_ventanillas.add(cita.getNumero_ventanilla()+"");
        }

        // Se crean los JSON que se pasaran por javascript
        Gson gson = new Gson();
        String jsonHorarios = gson.toJson(horarios_cita);
        String jsonFechas_cita = gson.toJson(fechas_cita);
        String jsonHora_inicio_citas = gson.toJson(horas_inicio_servicio);
        String jsonHora_salida_citas = gson.toJson(horas_fin_servicio);
        String jsonNumero_ventanillas = gson.toJson(numero_ventanillas);
%>

<script type="text/javascript">
    document.addEventListener("DOMContentLoaded", function () {
        var calendarEl = document.getElementById("calendar");
        var typeView = "dayGridMonth";

        // Obtener JSON desde JSP
        var fechas = JSON.parse('<%=jsonFechas_cita%>');
        var horarios = JSON.parse('<%=jsonHorarios%>');
        var horas_inicios = JSON.parse('<%=jsonHora_inicio_citas%>');
        var horas_salida = JSON.parse('<%=jsonHora_salida_citas%>');
        var numero_ventanillas = JSON.parse('<%=jsonNumero_ventanillas%>');

        // Filtrar ventanillas que no tienen horas de inicio y fin asignadas
        var ventanillasValidas = numero_ventanillas.filter(function (ventanilla, index) {
            return horas_inicios[index] && horas_salida[index];
        });

        // Calcular el menor de horas_inicios y el mayor de horas_salida para ventanillas válidas
        var horaInicioGlobal = Math.min.apply(null, horas_inicios.map(function(h) {
            return new Date('1970-01-01 ' + h).getTime();
        }));

        var horaFinGlobal = Math.max.apply(null, horas_salida.map(function(h) {
            return new Date('1970-01-01 ' + h).getTime();
        }));

        var horaInicioGlobalString = new Date(horaInicioGlobal).toTimeString().split(' ')[0];
        var horaFinGlobalString = new Date(horaFinGlobal).toTimeString().split(' ')[0];

        var disponibilidadPorFecha = {};

        var currentDate = new Date();
        var year = currentDate.getFullYear();
        var month = currentDate.getMonth();
        var daysInMonth = new Date(year, month + 1, 0).getDate(); // Total de días en el mes

        for (var day = 1; day <= daysInMonth; day++) {
            var dayString = year + "-" + ("0" + (month + 1)).slice(-2) + "-" + ("0" + day).slice(-2);
            var dayDate = new Date(dayString);

            if (dayDate < currentDate) {
                disponibilidadPorFecha[dayString] = {
                    title: "Sin datos",
                    start: dayString,
                    allDay: true,
                    color: "grey"
                };
            } else if (dayDate >= currentDate && dayDate <= new Date(currentDate.getTime() + 3 * 24 * 60 * 60 * 1000)) {
                disponibilidadPorFecha[dayString] = {
                    title: "No válido",
                    start: dayString,
                    allDay: true,
                    color: "orange"
                };
            } else {
                var totalIntervalosGlobal = (horaFinGlobal - horaInicioGlobal) / (15 * 60 * 1000);
                var intervalosDisponibles = 0;

                for (var time = horaInicioGlobal; time < horaFinGlobal; time += 15 * 60 * 1000) {
                    var intervalTime = new Date(time);
                    var intervalStr = intervalTime.toTimeString().split(' ')[0];
                    var fullDateTimeStr = dayString + ' ' + intervalStr;

                    var isOccupied = ventanillasValidas.some(function (ventanilla, index) {
                        return horarios.some(function (hora) {
                            return hora.startsWith(fullDateTimeStr) && hora.endsWith(ventanilla);
                        });
                    });

                    if (!isOccupied) {
                        intervalosDisponibles++;
                    }
                }

                var porcentajeDisponible = (intervalosDisponibles / totalIntervalosGlobal) * 100;

                var color;
                var message;

                if (intervalosDisponibles === 0) {
                    color = "red";
                    message = "Sin disponibilidad";
                } else if (porcentajeDisponible >= 50) {
                    color = "green";
                    message = "Disponible";
                } else {
                    color = "orange";
                    message = "Poca";
                }

                disponibilidadPorFecha[dayString] = {
                    title: message,
                    start: dayString,
                    allDay: true,
                    color: color
                };
            }
        }

        var events = Object.values(disponibilidadPorFecha);

        var calendar = new FullCalendar.Calendar(calendarEl, {
            initialView: typeView,
            headerToolbar: {
                left: "prev",
                center: "title",
                right: "next",
            },
            events: events,
            timeZone: "local",
            dateClick: function (info) {
                var event = disponibilidadPorFecha[info.dateStr];

                if (event && (event.title === "Sin datos" || event.title === "No válido")) {
                    return;
                }

                // Limpiar el select de id "time"
                var timeSelect = document.getElementById("time");
                timeSelect.innerHTML = "";

                var date = new Date(info.date);
                var selectedDateStr = date.toISOString().split('T')[0];

                var ventanillaDisponible = null;

                // Crear los intervalos de 15 minutos desde horaInicioGlobal hasta horaFinGlobal
                var time = horaInicioGlobal;
                while (time < horaFinGlobal) {
                    var intervalTime = new Date(time);
                    var intervalStr = intervalTime.toTimeString().split(' ')[0];

                    // Verificar si este intervalo está ocupado
                    var fullDateTimeStr = selectedDateStr + ' ' + intervalStr;

                    var ventanillaOcupada = ventanillasValidas.find(function (ventanilla) {
                        return horarios.some(function (hora) {
                            return hora.startsWith(fullDateTimeStr) && hora.endsWith(ventanilla);
                        });
                    });

                    if (!ventanillaOcupada) {
                        ventanillaDisponible = ventanillasValidas[0]; // Asumir que la ventanilla disponible es la primera en la lista de válidas

                        var option = document.createElement("option");
                        option.value = intervalStr;
                        option.textContent = intervalStr;
                        timeSelect.appendChild(option);
                    }

                    // Incrementar 15 minutos
                    time += 15 * 60 * 1000;
                }

                // Actualizar el valor del input hidden con id "ventanillaSelected"
                if (ventanillaDisponible) {
                    document.getElementById("ventanillaSelected").value = ventanillaDisponible;
                }

                var formattedDate = [
                    date.getFullYear(),
                    ("0" + (date.getMonth() + 1)).slice(-2),
                    ("0" + date.getDate()).slice(-2)
                ].join('-');

                document.getElementById("fechaSelected").value = formattedDate;
            },
        });

        calendar.render();
    });


</script>

<!-- Encabezado de la página-->
<header>
    <nav class="barra-superior">
        <!-- Opciones del menú -->
        <ul id="nav" class="nav-list">
            <button id="cerrar" class="cerrar-menu"><img src="${pageContext.request.contextPath}/img/x-lg.svg" class="icono"></button>

            <li><a href="${pageContext.request.contextPath}/user-profile">Perfil</a></li>

            <% if(usuario.getTipo_usuario().equals("alumno")) {%>
            <li><a href="${pageContext.request.contextPath}/pending-appointments">Citas pendientes</a></li>
            <li><a href="${pageContext.request.contextPath}/schedule-appointment">Agendar nueva cita</a></li>
            <li><a href="${pageContext.request.contextPath}/dating-history">Historial de citas</a></li>
            <li><a href="${pageContext.request.contextPath}/Manuales/Manual_Alumno-Sistema_Gestion_Citas.pdf" target="_blank" >Manual de usuario</a></li>

            <!-- Opciones que puede hacer el personal -->
            <% } else if(usuario.getTipo_usuario().equals("personal")){%>

            <li><a href="${pageContext.request.contextPath}/dating-history">Historial de citas</a></li>
            <li><a href="${pageContext.request.contextPath}/pending-appointments-personnel">Citas</a></li>
            <li><a href="${pageContext.request.contextPath}/Manuales/Manual_Personal-Sistema_Gestion_Citas.pdf" target="_blank" >Manual de usuario</a></li>

            <!-- Opciones que puede hacer el admin-->
            <%} else if(usuario.getTipo_usuario().equals("admin")){%>

            <li><a href="${pageContext.request.contextPath}/personnel-management">Gestión del personal</a></li>
            <li><a href="${pageContext.request.contextPath}/student-management">Gestión de alumnos</a></li>
            <li><a href="${pageContext.request.contextPath}/Manuales/Manual_Administrador-Sistema_Gestion_Citas.pdf" target="_blank" >Manual de usuario</a></li>

            <%}%>
            <li><a href="#" onclick="return confirmCancel('${pageContext.request.contextPath}/logout')" >Cerrar sesión</a></li>
        </ul>

        <div class="encabezado">
            <button id="abrir" class="abrir-menu"><img src="${pageContext.request.contextPath}/img/list.svg" class="icono"></button>
            <h1 class="titulo">Agenda tu cita</h1>
        </div>

        <img src="${pageContext.request.contextPath}/img/Logo-utez.png" alt="Logo UTEZ" class="logo">
    </nav>
</header>

<!-- Lugar donde el usuario selecciona los datos para agendar su cita -->
<main>

    <form action="schedule-appointment" method="post" class="contenido primer-contenido separacion1 texto" enctype="multipart/form-data">

        <input type="hidden" id="id_user" name="id_user" value="<%= usuario.getId_usuario() %>">

        <p class="titulo-texto">Paso 1: Selección de trámite</p>


        <div class="campos">
            <div>
                <label for="procedure">Tipo de trámite a realizar:</label>
                <select id="procedure" name="procedure">
                    <%
                        if (listaTramites != null && listaTramites.size() != 0) {
                            for (TramiteBean tramite : listaTramites){
                    %>
                    <option value="<%= tramite.getId_tramite() %>"><%= tramite.getTipo_tramite() %></option>
                    <% }
                    }%>
                </select>
            </div>
        </div>

        <p class="titulo-texto nuevo-contenido">Paso 2: Selección de fecha y hora</p>

        <!-- Aqui es donde se pone el calendario -->
        <div id="calendar"></div>


        <div class="campos ">
            <!-- Aqui se guarda la ventanilla calculada que este disponible en la fecha y hora seleccionadas -->
            <input type="hidden" id="ventanillaSelected" name="ventanillaSelected" value="">

            <div>
                <label for="fechaSelected">Fecha seleccionada:</label>
                <input type="text" id="fechaSelected" name="fechaSelected" value="" required>
            </div>

            <div>
                <label for="time">Horarios disponibles:</label>
                <select name="time" id="time" required></select>
            </div>
        </div>



        <p class="titulo-texto nuevo-contenido">Paso 3: Entrega de documentos</p>


        <div class="campos">
            <div id="drop-area">
                <label for="documents_up" class="upload-label">
                    <div class="upload-icon">
                        <i class="fas fa-cloud-upload-alt"></i>
                    </div>
                    <div class="upload-text">
                        <strong>Seleccione un archivo o arrástrelo aquí.</strong>
                    </div>
                </label>
                <input type="file" id="documents_up" name="documents_up" accept=".pdf" multiple required style="display:none;">
            </div>
            <div id="fileList"></div> <!-- Contenedor para mostrar la vista previa de los archivos seleccionados -->
        </div>




        <div class="contenido-centrado">
            <input type="submit" name="confirmar_cita" id="confirmar_cita" class="boton1" value="Confirmar cita">
        </div>

    </form>
</main>

<script src="${pageContext.request.contextPath}/js/Alumno/js_agendarCita2.js"></script>
<script src="${pageContext.request.contextPath}/js/js_general.js"></script>


<%
} else {
%>
<a href="${pageContext.request.contextPath}/index.jsp">Iniciar Sesión</a>
<%
    }
%>

</body>
</html>