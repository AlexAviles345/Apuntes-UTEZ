document.addEventListener('DOMContentLoaded', function() {
    var calendarEl = document.getElementById('calendar');
    var calendar = new FullCalendar.Calendar(calendarEl, {
        initialView: 'dayGridMonth',
        selectable: true,

        select: function(info) {
            var title = prompt('Nombre del Evento:');
            var calendarApi = info.view.calendar;

            calendarApi.unselect(); // clear date selection

            if (title) {
                calendarApi.addEvent({
                    title: title,
                    start: info.startStr,
                    end: info.endStr,
                    allDay: info.allDay
                });
            }
        },

        events: [
            { // this object will be "parsed" into an Event Object
                title: 'The Title', // a property!
                start: '2024-07-30', // a property!
                end: '2024-07-30' // a property! ** see important note below about 'end' **
            }
        ]
    });
    calendar.render();




});



