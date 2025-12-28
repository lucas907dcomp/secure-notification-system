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
    const handleLogout = () => {
        localStorage.removeItem('jwt_token');
        localStorage.removeItem('username');
        setToken(null);
    };

    return (
        <>
            <CssBaseline />
            {token ? (

                <Dashboard onLogout={handleLogout} />
            ) : (
                <Login onLoginSuccess={(t) => setToken(t)} />
            )}
        </>
    );
}

export default App;