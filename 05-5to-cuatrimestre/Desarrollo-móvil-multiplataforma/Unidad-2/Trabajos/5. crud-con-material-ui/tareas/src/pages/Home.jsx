import React, { useState } from 'react';
import { Button, Container, Typography } from '@mui/material';
import TaskTable from '../components/TaskTable';
import TaskModal from '../components/TaskModal';
import tareasData from '../data/tareas';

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
  const [tasks, setTasks] = useState(tareasData);
  const [modalOpen, setModalOpen] = useState(false);
  const [selectedTask, setSelectedTask] = useState(null);

  const handleSave = (task) => {
    if (task.id) {
      setTasks(tasks.map((t) => (t.id === task.id ? task : t)));
    } else {
      setTasks([...tasks, { ...task, id: tasks.length + 1 }]);
    }
    setModalOpen(false);
    setSelectedTask(null);
  };

  const handleDelete = (id) => {
    setTasks(tasks.filter((task) => task.id !== id));
  };

  return (
    <Container style={styles.container}>
      <Typography variant="h4" gutterBottom>😎 CRUD TAREAS PENDIENTES 📝</Typography>
      <div style={styles.buttonWrapper}>
        <Button variant="contained" color="primary" onClick={() => setModalOpen(true)}>Agregar Tarea</Button>
        </div>  
      <div style={styles.tableWrapper}>
        <TaskTable tasks={tasks} onEdit={(task) => { setSelectedTask(task); setModalOpen(true); }} onDelete={handleDelete} />
      </div>
      <TaskModal open={modalOpen} onClose={() => { setSelectedTask(null); setModalOpen(false); }} onSave={handleSave} task={selectedTask} />
    </Container>
  );
};


export default Home;
