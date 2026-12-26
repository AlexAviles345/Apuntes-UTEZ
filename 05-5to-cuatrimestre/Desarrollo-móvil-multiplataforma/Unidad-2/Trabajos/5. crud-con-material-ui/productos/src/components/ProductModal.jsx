import React, { useState, useEffect } from 'react';
import { Dialog, DialogTitle, DialogContent, DialogActions, TextField, Button } from '@mui/material';

const ProductModal = ({ open, onClose, onSave, product }) => {
  const [formData, setFormData] = useState({ name: '', quantity: '', price: '' });

  useEffect(() => {
    if (product) { 
      setFormData(product);
    }
    else{
      setFormData({ name: '', email: '' });
    }
  }, [product]);

  const handleChange = (e) => {
    setFormData({ ...formData, [e.target.name]: e.target.value });
  };

  const handleSubmit = () => {
    onSave(formData);
    setFormData({ name: '', email: '' });
  };

  return (
    <Dialog open={open} onClose={onClose}>
      <DialogTitle>{product ? 'Editar Producto' : 'Agregar Producto'}</DialogTitle>
      <DialogContent>
        <TextField name="name" label="Nombre" fullWidth margin="dense" value={formData.name} onChange={handleChange} />
        <TextField name="quantity" label="Cantidad" fullWidth margin="dense" value={formData.quantity} onChange={handleChange} />
        <TextField name="price" label="Precio" fullWidth margin="dense" value={formData.price} onChange={handleChange} />
      </DialogContent>
      <DialogActions>
        <Button onClick={onClose} color="secondary">Cancelar</Button>
        <Button onClick={handleSubmit} color="primary">Guardar</Button>
      </DialogActions>
    </Dialog>
  );
};

export default ProductModal;
