import React, { useEffect, useState } from "react";
import api from "../services/api";

interface Hotel {
  id: number;
  nome: string;
  endereco: string;
  estrelas: number;
}

const Hoteis: React.FC = () => {
  const [hoteis, setHoteis] = useState<Hotel[]>([]);
  const [erro, setErro] = useState("");

  useEffect(() => {
    const fetchHoteis = async () => {
      try {
        const resposta = await api.get("/hoteis");
        setHoteis(resposta.data);
      } catch (err) {
        setErro("Erro ao buscar hotéis. Verifique se você está logado.");
      }
    };

    fetchHoteis();
  }, []);

  return (
    <div style={{ padding: "2rem" }}>
      <h2>Lista de Hotéis</h2>
      {erro && <p style={{ color: "red" }}>{erro}</p>}
      <ul>
        {hoteis.map((hotel) => (
          <li key={hotel.id}>
            <strong>{hotel.nome}</strong> - {hotel.endereco} ({hotel.estrelas} estrelas)
          </li>
        ))}
      </ul>
    </div>
  );
};

export default Hoteis;
