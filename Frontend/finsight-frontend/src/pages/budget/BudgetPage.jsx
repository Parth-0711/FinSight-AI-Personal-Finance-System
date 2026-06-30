import { useEffect, useState } from "react";

import DashboardLayout from "../../components/layout/DashboardLayout";

import {
  getBudgets,
  addBudget,
  deleteBudget
} from "../../services/budgetService";

function BudgetPage() {

  const [budgets, setBudgets] = useState([]);

  const [formData, setFormData] = useState({
    category: "",
    amount: "",
    month: ""
  });

  useEffect(() => {
    loadBudgets();
  }, []);

  const loadBudgets = async () => {
    try {
      const data = await getBudgets();
      setBudgets(data);
    } catch (error) {
      console.log(error);
    }
  };

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    try {

      await addBudget(formData);

      setFormData({
        category: "",
        amount: "",
        month: ""
      });

      loadBudgets();

    } catch (error) {
      console.log(error);
    }
  };

  const handleDelete = async (id) => {
    try {
      await deleteBudget(id);
      loadBudgets();
    } catch (error) {
      console.log(error);
    }
  };

  return (
    <DashboardLayout>

      <h2 className="mb-4">
        Budget Management
      </h2>

      <form
        onSubmit={handleSubmit}
        className="card p-3 mb-4"
      >

        <input
          type="text"
          name="category"
          placeholder="Category"
          className="form-control mb-2"
          value={formData.category}
          onChange={handleChange}
          required
        />

        <input
          type="number"
          name="amount"
          placeholder="Budget Amount"
          className="form-control mb-2"
          value={formData.amount}
          onChange={handleChange}
          required
        />

        <input
          type="month"
          name="month"
          className="form-control mb-3"
          value={formData.month}
          onChange={handleChange}
          required
        />

        <button
          type="submit"
          className="btn btn-warning"
        >
          Set Budget
        </button>

      </form>

      <div className="card p-3">

        <h5>Budget List</h5>

        <table className="table">

          <thead>
            <tr>
              <th>Category</th>
              <th>Amount</th>
              <th>Month</th>
              <th>Action</th>
            </tr>
          </thead>

          <tbody>

            {budgets.map((budget) => (

              <tr key={budget.id}>

                <td>{budget.category}</td>

                <td>
                  ₹{budget.amount}
                </td>

                <td>{budget.month}</td>

                <td>

                  <button
                    className="btn btn-danger btn-sm"
                    onClick={() =>
                      handleDelete(budget.id)
                    }
                  >
                    Delete
                  </button>

                </td>

              </tr>

            ))}

          </tbody>

        </table>

      </div>

    </DashboardLayout>
  );
}

export default BudgetPage;