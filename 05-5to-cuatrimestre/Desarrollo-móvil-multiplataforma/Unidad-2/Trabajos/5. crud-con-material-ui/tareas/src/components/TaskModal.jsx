import React, { useState, useEffect } from 'react';
import { Dialog, DialogTitle, DialogContent, DialogActions, TextField, Button } from '@mui/material';

const TaskModal = ({ open, onClose, onSave, task }) => {
  const [formData, setFormData] = useState({ name: '', quantity: '', price: '' });

  useEffect(() => {
    if (task) { 
      setFormData(task);
    }
    else{
      setFormData({ nombre: '', descripcion: '', maestro: '', materia: ''});
    }
  }, [task]);

  const handleChange = (e) => {
    setFormData({ ...formData, [e.target.name]: e.target.value });
  };

  const handleSubmit = () => {
    onSave(formData);
    setFormData({ nombre: '', descripcion: '', maestro: '', materia: '' });
  };

  return (
    <Dialog open={open} onClose={onClose}>
      <DialogTitle>{task ? 'Editar Tarea' : 'Agregar Tarea'}</DialogTitle>
      <DialogContent>
        <TextField name="nombre" label="Nombre" fullWidth margin="dense" value={formData.nombre} onChange={handleChange} />
        <TextField name="descripcion" label="Descripcion" fullWidth margin="dense" value={formData.descripcion} onChange={handleChange} />
        <TextField name="maestro" label="Maestro" fullWidth margin="dense" value={formData.maestro} onChange={handleChange} />
        <TextField name="materia" label="Materia" fullWidth margin="dense" value={formData.materia} onChange={handleChange} />
      </DialogContent>
      <DialogActions>
        <Button onClick={onClose} color="secondary">Cancelar</Button>
        <Button onClick={handleSubmit} color="primary">Guardar</Button>
      </DialogActions>
    </Dialog>
  );
};

export default TaskModal;
