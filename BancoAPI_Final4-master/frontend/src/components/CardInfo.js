import React from "react";
import "./CardInfo.css";

export default function CardInfo({ title, value }) {
  return (
    <div className="card-info">
      <h3>{title}</h3>
      <p>{value}</p>
    </div>
  );
}
