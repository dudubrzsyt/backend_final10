import DashboardCard from "../components/DashboardCard";

export default function Dashboard() {
  return (
    <div style={{ padding: "40px" }}>
      <h1 className="luxo">Painel Premium</h1>

      <div style={{
        display: "flex",
        gap: "25px",
        marginTop: "30px"
      }}>
        <DashboardCard title="Saldo" value="R$ 9.276,91" icon="💰" />
        <DashboardCard title="Gastos" value="R$ 2.140,00" icon="💸" />
        <DashboardCard title="Investimentos" value="R$ 12.400,00" icon="📈" />
      </div>
    </div>
  );
}
