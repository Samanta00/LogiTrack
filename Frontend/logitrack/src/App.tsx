import { BrowserRouter, Routes, Route } from "react-router-dom";
import React, { useState } from "react";
import Dashboard from "./pages/Dashboard";
import Viagem from "./pages/Viagem";
import Navbar from "./components/Navbar";
import './personalizacao/global/index.css';



export default function App() {
  const [theme, setTheme] = useState('light');

  return (
    <BrowserRouter>
    <div className={theme === "dark" ? "dark container" : "container"}>
      <Navbar theme = {theme} setTheme = {setTheme}/>
      <Routes>
        <Route path="/" element={<Dashboard />} />
        <Route path="/viagens" element={<Viagem/>} />
      </Routes>      
    </div>
    </BrowserRouter>
  );
}