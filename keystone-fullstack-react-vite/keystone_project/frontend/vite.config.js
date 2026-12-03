import { defineConfig } from 'vite';
import react from '@vitejs/plugin-react';
export default defineConfig({ 
    plugins: [react()], 
    server: {
            allowedHosts: ['keystone-porject-of-zidio-development-developed-by-jayanta.joyjagatbondu.com'],
        port: 5177 } });
