import React, { useState } from 'react';
import { Button, Container, Typography } from '@mui/material';
import UserTable from '../components/UserTable';
import UserModal from '../components/UserModal';
import usersData from '../data/users';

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
  const [users, setUsers] = useState(usersData);
  const [modalOpen, setModalOpen] = useState(false);
  const [selectedUser, setSelectedUser] = useState(null);

  const handleSave = (user) => {
    if (user.id) {
      setUsers(users.map((u) => (u.id === user.id ? user : u)));
    } else {
      setUsers([...users, { ...user, id: users.length + 1 }]);
    }
    setModalOpen(false);
    setSelectedUser(null);
  };

  const handleDelete = (id) => {
    setUsers(users.filter((user) => user.id !== id));
  };

  return (
    <Container style={styles.container}>
      <Typography variant="h4" gutterBottom>Mi primer CRUD</Typography>
      <div style={styles.buttonWrapper}>
        <Button variant="contained" color="primary" onClick={() => setModalOpen(true)}>Agregar Usuario</Button>
        </div>  
      <div style={styles.tableWrapper}>
        <UserTable users={users} onEdit={(user) => { setSelectedUser(user); setModalOpen(true); }} onDelete={handleDelete} />
      </div>
      <UserModal open={modalOpen} onClose={() => setModalOpen(false)} onSave={handleSave} user={selectedUser} />
    </Container>
  );
};


export default Home;
