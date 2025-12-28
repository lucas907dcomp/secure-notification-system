import React, { useEffect, useState } from 'react';
import SockJS from 'sockjs-client';
import Stomp from 'stompjs';
import { ToastContainer, toast } from 'react-toastify';
import 'react-toastify/dist/ReactToastify.css';
import { AppBar, Toolbar, Typography, Container, Box, Paper, List, ListItem, ListItemText,Button } from '@mui/material';

const Dashboard = ({ onLogout }) => {
    const [notifications, setNotifications] = useState([]);
    const username = localStorage.getItem('username');

    useEffect(() => {
        // 1. Conecta no Endpoint que definimos no Java (/ws)
        const socket = new SockJS('http://localhost:8080/ws');
        const stompClient = Stomp.over(socket);

        // Desabilita logs do stomp no console (opcional)
        // stompClient.debug = null;

        stompClient.connect({}, (frame) => {
            console.log('Conectado ao WebSocket! ' + frame);

            // 2. Se inscreve no tópico para receber mensagens (/topic/alerts)
            stompClient.subscribe('/topic/alerts', (message) => {
                const notif = JSON.parse(message.body);

                toast.info(`🔔 ${notif.senderUsername}: ${notif.message}`);

                setNotifications((prev) => [notif, ...prev]);
            });
        });

        // Cleanup quando sair da tela
        return () => {
            // Só desconecta se o cliente existir E estiver conectado
            if (stompClient && stompClient.connected) {
                stompClient.disconnect();
            }
        };
    }, []);

    return (
        <Box>
            <AppBar position="static">
                <Toolbar>
                    <Typography variant="h6">Dashboard Tempo Real</Typography>
                    <Box sx={{ flexGrow: 1 }} />
                    <Typography sx={{ marginRight: 2 }}>Olá, {username}</Typography>


                    <Button color="inherit" onClick={onLogout}>
                        Sair
                    </Button>
                </Toolbar>
            </AppBar>

            <Container sx={{ mt: 4 }}>
                <ToastContainer position="top-right" autoClose={5000} />

                <Paper elevation={2} sx={{ p: 3 }}>
                    <Typography variant="h5" gutterBottom>
                        Histórico de Alertas (Ao Vivo)
                    </Typography>
                    {notifications.length === 0 ? (
                        <Typography color="textSecondary">Aguardando notificações...</Typography>
                    ) : (
                        <List>
                            {notifications.map((n, index) => (
                                <ListItem key={index} divider>
                                    <ListItemText
                                        primary={n.message}
                                        secondary={`Enviado por ${n.senderUsername} às ${new Date(n.timestamp).toLocaleTimeString()}`}
                                    />
                                </ListItem>
                            ))}
                        </List>
                    )}
                </Paper>
            </Container>
        </Box>
    );
};

export default Dashboard;