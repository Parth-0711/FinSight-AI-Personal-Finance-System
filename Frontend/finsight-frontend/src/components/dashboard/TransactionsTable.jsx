function TransactionsTable({ transactions }) {

  return (
    <div className="card shadow-sm mt-4">

      <div className="card-body">

        <h5 className="mb-3">
          Recent Transactions
        </h5>

        <table className="table">

          <thead>
            <tr>
              <th>Type</th>
              <th>Title</th>
              <th>Amount</th>
              <th>Date</th>
            </tr>
          </thead>

          <tbody>

            {transactions.map((transaction, index) => (

              <tr key={index}>
                <td>{transaction.type}</td>
                <td>{transaction.title}</td>
                <td>₹{transaction.amount}</td>
                <td>{transaction.date}</td>
              </tr>

            ))}

          </tbody>

        </table>

      </div>

    </div>
  );
}

export default TransactionsTable;