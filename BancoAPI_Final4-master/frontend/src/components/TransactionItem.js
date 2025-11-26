export default function TransactionItem({ type, amount, date }) {
  return (
    <div className="transaction-item">
      <p>{type}</p>
      <p><b>R$ {amount}</b></p>
      <p>{date}</p>
    </div>
  );
}
