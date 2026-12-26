import React, { useState } from 'react';
import { Button, Container, Typography } from '@mui/material';
import ProductTable from '../components/ProductTable';
import ProductModal from '../components/ProductModal';
import productsData from '../data/products';

const Home = () => {
  const styles = {
    container: {
      maxWidth: '1200px',
      margin: '0 auto',
      padding: '20px',
      display: 'flex',
      flexDirection: 'column',
      justifyContent: 'center',
      alignItems: 'center',
      minHeight: '100vh',
    },
    tableWrapper: {
      width: '100%',
    },
    buttonWrapper: {
      display: 'flex',
      justifyContent: 'flex-end',
      marginBottom: '16px',
      width: '100%',
    }
  };
  const [products, setProducts] = useState(productsData);
  const [modalOpen, setModalOpen] = useState(false);
  const [selectedProduct, setSelectedProduct] = useState(null);

  const handleSave = (product) => {
    if (product.id) {
      setProducts(products.map((u) => (u.id === product.id ? product : u)));
    } else {
      setProducts([...products, { ...product, id: products.length + 1 }]);
    }
    setModalOpen(false);
    setSelectedProduct(null);
  };

  const handleDelete = (id) => {
    setProducts(products.filter((user) => user.id !== id));
  };

  return (
    <Container style={styles.container}>
      <Typography variant="h4" gutterBottom>CRUD PRODUCTOS 🛒</Typography>
      <div style={styles.buttonWrapper}>
        <Button variant="contained" color="primary" onClick={() => setModalOpen(true)}>Agregar Producto</Button>
        </div>  
      <div style={styles.tableWrapper}>
        <ProductTable products={products} onEdit={(user) => { setSelectedProduct(user); setModalOpen(true); }} onDelete={handleDelete} />
      </div>
      <ProductModal open={modalOpen} onClose={() => { setSelectedProduct(null); setModalOpen(false); }} onSave={handleSave} product={selectedProduct} />
    </Container>
  );
};


export default Home;
