import { useState, useEffect } from 'react';
import './App.css';
import { jsPDF } from 'jspdf';
import autoTable from 'jspdf-autotable';
import axios from 'axios';
import DataTable from 'react-data-table-component';


function App() {
  const [posts, setPosts] = useState([]);
  
// Creando el pdf con los posts
  async function generarPDF() {
    const response = await axios.get('https://jsonplaceholder.typicode.com/posts');
    const posts = response.data;
    const doc = new jsPDF();

    doc.setFontSize(18);
    doc.text('Lista de posts', 12, 18);

    const columns = ['ID', 'Usuario ID', 'Titulo', 'Cuerpo'];
    const rows = posts.map((post) => [post.id, post.userId, post.title, post.body]);

    autoTable(doc, {
      head: [columns],
      body: rows,
      startY: 20,
    });

    doc.save('posts.pdf');
  }

  const columns = [
    {
      name: 'ID',
      selector: row => row.id,
      sortable: true,
    },
    {
      name: 'Usuario ID',
      selector: row => row.userId,
      sortable: true,
    },
    {
      name: 'Titulo',
      selector: row => row.title,
      sortable: true,
    },
    {
      name: 'Cuerpo',
      selector: row => row.body,
      sortable: true,
    }
  ];

  // Cuando se renderiza, se cargan los posts
  useEffect(() => {

      const fetchPosts = async() =>{
       const response = await axios.get('https://jsonplaceholder.typicode.com/posts');
       setPosts(response.data);
     }
     fetchPosts();
     
   }, []);
 
   
  return (
    <>
      <h1>Generar DOC</h1>
      <span>Crear PDF</span>
      <p></p>
      <button onClick={generarPDF}>Generar DOC</button>
      <DataTable
        columns={columns}
        data={posts}
      />
    </>
  );
}

export default App;
