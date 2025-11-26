export default function DashboardCard({ title, value, icon }) {
  return (
    <div className="premium-card">
      <div className="premium-icon">{icon}</div>
      <div className="premium-title">{title}</div>
      <div className="premium-value">{value}</div>
    </div>
  );
}
