import React, { useState } from "react";
import axios from "axios";
import { useNavigate } from "react-router-dom";

const Login: React.FC = () => {
  const [email, setEmail] = useState("");
  const [senha, setSenha] = useState("");
  const [erro, setErro] = useState("");
  const navigate = useNavigate();

  const handleLogin = async (e: React.FormEvent) => {
    e.preventDefault();
    setErro("");

    try {
      const resposta = await axios.post("http://localhost:8080/api/auth/login", {
        email,
        senha,
      });

      const token = resposta.data.token;
      localStorage.setItem("token", token);
      navigate("/hoteis");
    } catch (err) {
      setErro("E-mail ou senha inválidos");
    }
  };

  return (
    <div style={{ padding: "2rem" }}>
      <h2>Login</h2>
      <form onSubmit={handleLogin}>
        <div>
          <label>Email:</label>
          <input
            type="email"
            value={email}
            onChange={(e) => setEmail(e.target.value)}
            required
          />
        </div>
        <div>
          <label>Senha:</label>
          <input
            type="password"
            value={senha}
            onChange={(e) => setSenha(e.target.value)}
            required
          />
        </div>
        <button type="submit">Entrar</button>
        <p>Não tem conta? <a href="/cadastro">Cadastre-se aqui</a></p>
      </form>
      {erro && <p style={{ color: "red" }}>{erro}</p>}
    </div>
  );
};


export default Login;
