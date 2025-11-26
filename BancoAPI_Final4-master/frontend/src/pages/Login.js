import React, { useState } from "react";
import "./dashboard.css";

export default function Login({ onLogin }) {
  const [cpf, setCpf] = useState("");
  const [senha, setSenha] = useState("");

  function handleSubmit(e) {
    e.preventDefault();
    onLogin(cpf, senha);
  }

  return (
    <div className="login-bg">
      <div className="login-card">
        <h1 className="login-title">AvançaBank</h1>
        <p className="login-subtitle">Seu banco premium moderno.</p>

        <form onSubmit={handleSubmit}>
          <input
            placeholder="CPF"
            value={cpf}
            onChange={e => setCpf(e.target.value)}
            className="login-input"
          />

          <input
            placeholder="Senha"
            type="password"
            value={senha}
            onChange={e => setSenha(e.target.value)}
            className="login-input"
          />

          <button className="login-btn">Entrar</button>
        </form>
      </div>
    </div>
  );
}
