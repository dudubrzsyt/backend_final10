import Sidebar from "./components/Sidebar";
import Dashboard from "./pages/Dashboard";
import "./global.css";

export default function App() {
  return (
    <div className="gradient-animado" style={{}}>
      <img src="/img.png" alt="Imagem" />
      <Sidebar />
      <Dashboard />
    </div>
  );
}
