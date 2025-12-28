import React, { useState, useEffect } from 'react';
import Login from './Login';
import Dashboard from './Dashboard';
import { CssBaseline } from '@mui/material';

function App() {
    const [token, setToken] = useState(localStorage.getItem('jwt_token'));

    useEffect(() => {
        // Checa se o token ainda existe ao recarregar a página
        const storedToken = localStorage.getItem('jwt_token');
        if (storedToken) {
            setToken(storedToken);
        }
    }, []);

    return (
        <>
            <CssBaseline /> {/* Normaliza o CSS do navegador */}
            {token ? (
                <Dashboard />
            ) : (
                <Login onLoginSuccess={(t) => setToken(t)} />
            )}
        </>
    );
}

export default App;