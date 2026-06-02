import { Link } from "react-router-dom";
import "../personalizacao/cabecalho/index.css";
import logo_light from "../assets/assets/night.png";
import logo_dark from "../assets/assets/day.png";
import type { ThemeComponents } from "../types/ThemeComponents";

export default function Navbar({ theme, setTheme }: ThemeComponents) {
  const togleModule = () => {
    setTheme(theme == "light" ? "dark" : "light");
  };
  return (
    <nav className="cabecalho">
      <ul>
        <li>
          <Link to="/">Dashboard</Link>
        </li>{" "}
        |
        <li>
          <Link to="/viagens">Viagens</Link>
        </li>{" "}
        |
        <li>
          <Link to="/manutencao">Manutenção</Link>
        </li>
      </ul>

      <img src={ theme == "light" ? logo_dark : logo_light } onClick={()=>{togleModule()}} alt="" className="logo" />

      <div></div>
    </nav>
  );
}
