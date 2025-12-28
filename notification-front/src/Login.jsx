import React, { useState } from 'react';
import { Box, Button, TextField, Typography, Container, Paper } from '@mui/material';
import axios from 'axios';

const Login = ({ onLoginSuccess }) => {
    const [username, setUsername] = useState('');
    const [password, setPassword] = useState('');

    const handleLogin = async () => {
        try {
            // Chama nosso backend Java
            const response = await axios.post('http://localhost:8080/auth/login', {
                username,
                password
            });

            // Se der certo, pega o token
            const token = response.data.token;

            // Salva no navegador para usar depois
            localStorage.setItem('jwt_token', token);
            localStorage.setItem('username', username);

            // Avisa o componente pai que logou
            onLoginSuccess(token);
        } catch (error) {
            alert('Erro no login! Verifique senha ou se o backend está rodando.');
            console.error(error);
        }
    };

    return (
        <Container component="main" maxWidth="xs">
            <Paper elevation={3} sx={{ marginTop: 8, padding: 4, display: 'flex', flexDirection: 'column', alignItems: 'center' }}>
                <Typography component="h1" variant="h5">
                    🔐 Sistema Seguro
                </Typography>
                <Box component="form" sx={{ mt: 1 }}>
                    <TextField
                        margin="normal"
                        required
                        fullWidth
                        label="Usuário"
                        autoFocus
                        value={username}
                        onChange={(e) => setUsername(e.target.value)}
                    />
                    <TextField
                        margin="normal"
                        required
                        fullWidth
                        label="Senha"
                        type="password"
                        value={password}
                        onChange={(e) => setPassword(e.target.value)}
                    />
                    <Button
                        fullWidth
                        variant="contained"
                        sx={{ mt: 3, mb: 2 }}
                        onClick={handleLogin}
                    >
                        Entrar
                    </Button>
                </Box>
            </Paper>
        </Container>
    );
};

export default Login;