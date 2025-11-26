import React from "react";
import "./sidebar.css";

export default function Sidebar() {
  return (
    <div className="sidebar">
      <div className="sidebar-logo">A★B</div>

      <ul>
        <li>🏦 Dashboard</li>
        <li>💸 Transferências</li>
        <li>📊 Extrato</li>
        <li>⚙️ Configurações</li>
      </ul>
    </div>
  );
}
