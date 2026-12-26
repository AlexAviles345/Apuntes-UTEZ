import { useState } from 'react'
import './App.css'

import {jsPDF} from 'jspdf'
import autoTable from 'jspdf-autotable'
import axios from 'axios'

function App() {

  async function generatePDF() {
    const response = await axios.get("https://jsonplaceholder.typicode.com/posts")
    const post = response.data
    const doc = new jsPDF();

    doc.setFontSize(18);
    doc.text("Listado de Post",12,18)

    const columns = ["ID", "Title"];
    const rows = []
    // Ciclo
    const data = [post[0].id, post[0].title];
    rows.push(data);
    autoTable(doc, {
      head: [columns],
      body: rows,
      startY: 20
    })

    doc.save("post.pdf")
  }

  return (
    <>
      <h1>Generar DOC</h1>
      <span>Crear PDF</span>
      <p></p>
      <button onClick={generatePDF}>Generar DOC</button>
    </>
  )
}

export default App
