function AIInsightCard({ insight }) {
  return (
    <div className="card shadow-sm mt-4">
      <div className="card-body">

        <h5>
          🤖 AI Spending Insight
        </h5>

        <p className="mb-0">
          {insight}
        </p>

      </div>
    </div>
  );
}

export default AIInsightCard;