import React from 'react';
import { Table, TableBody, TableCell, TableContainer, TableHead, TableRow, Paper, IconButton } from '@mui/material';
import { Edit, Delete } from '@mui/icons-material';

const TaskTable = ({ tasks, onEdit, onDelete }) => {
  return (
    <TableContainer component={Paper}>
      <Table>
        <TableHead>
          <TableRow>
            <TableCell>Nombre</TableCell>
            <TableCell>Descripcion</TableCell>
            <TableCell>Maestro</TableCell>
            <TableCell>Materia</TableCell>
            <TableCell>Acciones</TableCell>
          </TableRow>
        </TableHead>
        <TableBody>
          {tasks.map((task) => (
            <TableRow key={task.id}>
              <TableCell>{task.nombre}</TableCell>
              <TableCell>{task.descripcion}</TableCell>
              <TableCell>{task.maestro}</TableCell>
              <TableCell>{task.materia}</TableCell>
              <TableCell>
                <IconButton onClick={() => onEdit(task)}>
                  <Edit color="primary" />
                </IconButton>
                <IconButton onClick={() => onDelete(task.id)}>
                  <Delete color="error" />
                </IconButton>
              </TableCell>
            </TableRow>
          ))}
        </TableBody>
      </Table>
    </TableContainer>
  );
};

export default TaskTable;
