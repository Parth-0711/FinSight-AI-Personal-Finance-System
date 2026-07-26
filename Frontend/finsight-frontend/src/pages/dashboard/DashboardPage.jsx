import { useEffect, useState } from "react";

import DashboardLayout from "../../components/layout/DashboardLayout";
import SummaryCard from "../../components/dashboard/SummaryCard";
import AIInsightCard from "../../components/dashboard/AIInsightCard";
import TransactionsTable from "../../components/dashboard/TransactionsTable";
import { downloadReport } from "../../services/reportService";
import IncomeExpenseChart from "../../components/charts/IncomeExpenseChart";
import { getExpenses } from "../../services/expenseService";
import ExpenseCategoryPieChart from "../../components/charts/ExpenseCategoryPieChart";
// import Chatbot from "../components/chatbot/Chatbot";
import Chatbot from "../../components/chatbot/Chatbot";

import {
  getDashboardSummary,
  getAiInsight,
  getRecentTransactions
} from "../../services/dashboardService";

function DashboardPage() {


const [insight, setInsight] =
  useState("");

const [transactions, setTransactions] =
  useState([]);
  const [expenseChartData,
  setExpenseChartData] =
  useState([]);

  const [summary, setSummary] = useState(null);

  useEffect(() => {

    loadDashboard();

  }, []);

  const loadDashboard = async () => {

  try {

    const summaryData =
      await getDashboardSummary();

    const insightData =
      await getAiInsight();

    const transactionData =
      await getRecentTransactions();
const expenses =
  await getExpenses();

  const categoryMap = {};

expenses.forEach((expense) => {

  const category =
    expense.category;

  categoryMap[category] =
    (categoryMap[category] || 0)
    + expense.amount;
});

const chartData =
  Object.keys(categoryMap)
    .map((category) => ({

      name: category,

      value:
        categoryMap[category]

    }));

setExpenseChartData(
  chartData
);
    setSummary(summaryData);

    setInsight(insightData.insight);

    setTransactions(transactionData);

  } catch (error) {

    console.log(error);

  }
};

const handleDownloadReport = async () => {

  try {

    const blob =
      await downloadReport();

    const url =
      window.URL.createObjectURL(blob);

    const link =
      document.createElement("a");

    link.href = url;

    link.download =
      "FinSight_Report.pdf";

    document.body.appendChild(link);

    link.click();

    link.remove();

    window.URL.revokeObjectURL(url);

  } catch (error) {

    console.log(error);

  }
};

  if (!summary) {
    return <p>Loading...</p>;
  }

  const healthScore =
    summary.totalIncome > 0
      ? Math.round(
          (summary.totalSavings /
            summary.totalIncome) * 100
        )
      : 0;

  return (
    <DashboardLayout>

      <div className="mb-3">

  <button
    className="btn btn-success"
    onClick={handleDownloadReport}
  >
    Download PDF Report
  </button>

</div>

      <h2 className="mb-4">
        Dashboard
      </h2>

      <div className="row">

        <div className="col-md-3 mb-3">
          <SummaryCard
            title="Total Income"
            value={`₹${summary.totalIncome}`}
          />
        </div>

        <div className="col-md-3 mb-3">
          <SummaryCard
            title="Total Expense"
            value={`₹${summary.totalExpense}`}
          />
        </div>

        <div className="col-md-3 mb-3">
          <SummaryCard
            title="Total Savings"
            value={`₹${summary.totalSavings}`}
          />
        </div>

        <div className="col-md-3 mb-3">
          <SummaryCard
            title="Health Score"
            value={`${healthScore}%`}
          />
        </div>

      </div>

      <AIInsightCard
  insight={insight}
/>

<TransactionsTable
  transactions={transactions}
/>
<IncomeExpenseChart
  totalIncome={summary.totalIncome}
  totalExpense={summary.totalExpense}
/>
<ExpenseCategoryPieChart
  data={expenseChartData}
/>

    <Chatbot />
    </DashboardLayout>

  );
}

export default DashboardPage;