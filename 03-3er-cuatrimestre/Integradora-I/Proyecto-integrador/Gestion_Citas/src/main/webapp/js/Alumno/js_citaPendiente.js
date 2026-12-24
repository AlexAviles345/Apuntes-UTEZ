document.addEventListener("DOMContentLoaded", function() {
    // Funcion que cambia de color los avisos del estado de los documentos
    applyClassBasedOnWord();
});

// Función para manejar la carga de archivos para 'documents_up'
document.getElementById('documents_up').addEventListener('change', function () {

    const fileList = document.getElementById('fileList');
    fileList.innerHTML = ''; // Limpiar la lista de archivos previa

    for (let i = 0; i < this.files.length; i++) {
        const file = this.files[i];
        const fileItem = document.createElement('div');
        fileItem.className = 'file-item';

        const fileLink = document.createElement('a');
        const fileIcon = document.createElement('img');
        const removeButton = document.createElement('button');

        fileIcon.src = 'img/pdf_icon.png'; // Ruta a tu icono de PDF
        fileIcon.style.width = '24px';
        fileIcon.style.height = '24px';

        fileLink.href = URL.createObjectURL(file);
        fileLink.target = '_blank';
        fileLink.textContent = file.name;

        removeButton.textContent = 'Eliminar';
        removeButton.onclick = function () {
            fileItem.remove();
            // Remover el archivo de la lista de archivos seleccionados
            const dt = new DataTransfer();
            const input = document.getElementById('documents_up');
            const { files } = input;

            for (let j = 0; j < files.length; j++) {
                if (files[j] !== file) {
                    dt.items.add(files[j]);
                }
            }

            input.files = dt.files;
        };

        fileItem.appendChild(fileIcon);
        fileItem.appendChild(fileLink);
        fileItem.appendChild(removeButton);
        fileList.appendChild(fileItem);
    }
});


// Función que aplica una clase basada en el estado del documento
function applyClassBasedOnWord() {
    const span = document.getElementById('spanMsjDocumento');

    if (span) {
        const text = span.textContent.trim().toLowerCase();

        if (text === 'aprobados') {
            span.className = 'aprobado';
        } else if (text === 'rechazados') {
            span.className = 'denegado';
        } else if (text === 'pendientes') {
            span.className = 'pendientes';
        } else if (text === 'por revisar') {
            span.className = 'por-revisar';
        } else {
            span.className = ''; // Sin clase si la palabra no coincide
        }
    }
}



// Función para manejar la carga de archivos para 'voucher_up'
document.getElementById('voucher_up').addEventListener('change', function () {
    const fileList2 = document.getElementById('fileListVoucher');
    fileList2.innerHTML = ''; // Limpiar la lista de archivos previa

    for (let i = 0; i < this.files.length; i++) {
        const file = this.files[i];
        const fileItem = document.createElement('div');
        fileItem.className = 'file-item';

        const fileLink = document.createElement('a');
        const fileIcon = document.createElement('img');
        const removeButton = document.createElement('button');

        fileIcon.src = 'img/pdf_icon.png'; // Ruta a tu icono de PDF
        fileIcon.style.width = '24px';
        fileIcon.style.height = '24px';

        fileLink.href = URL.createObjectURL(file);
        fileLink.target = '_blank';
        fileLink.textContent = file.name;

        removeButton.textContent = 'Eliminar';
        removeButton.onclick = function () {
            fileItem.remove();
            // Remover el archivo de la lista de archivos seleccionados
            const dt = new DataTransfer();
            const input = document.getElementById('voucher_up');
            const { files } = input;

            for (let j = 0; j < files.length; j++) {
                if (files[j] !== file) {
                    dt.items.add(files[j]);
                }
            }

            input.files = dt.files;
        };

        fileItem.appendChild(fileIcon);
        fileItem.appendChild(fileLink);
        fileItem.appendChild(removeButton);
        fileList2.appendChild(fileItem);
    }
});
