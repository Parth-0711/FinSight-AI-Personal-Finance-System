import { useEffect, useState } from "react";

import DashboardLayout from "../../components/layout/DashboardLayout";

import {
  getExpenses,
  addExpense,
  deleteExpense
} from "../../services/expenseService";

function ExpensePage() {

  const [expenses, setExpenses] =
    useState([]);

  const [formData, setFormData] =
    useState({
      title: "",
      amount: "",
      category: "",
      date: "",
      description: ""
    });

  useEffect(() => {
    loadExpenses();
  }, []);

  const loadExpenses = async () => {

    try {

      const data =
        await getExpenses();

      setExpenses(data);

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

      await addExpense(formData);

      setFormData({
        title: "",
        amount: "",
        category: "",
        date: "",
        description: ""
      });

      loadExpenses();

    } catch (error) {

      console.log(error);

    }
  };

  const handleDelete = async (id) => {

    try {

      await deleteExpense(id);

      loadExpenses();

    } catch (error) {

      console.log(error);

    }
  };

  return (
    <DashboardLayout>

      <h2 className="mb-4">
        Expense Management
      </h2>

      <form
        onSubmit={handleSubmit}
        className="card p-3 mb-4"
      >

        <input
          type="text"
          name="title"
          placeholder="Title"
          className="form-control mb-2"
          value={formData.title}
          onChange={handleChange}
          required
        />

        <input
          type="number"
          name="amount"
          placeholder="Amount"
          className="form-control mb-2"
          value={formData.amount}
          onChange={handleChange}
          required
        />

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
          type="date"
          name="date"
          className="form-control mb-2"
          value={formData.date}
          onChange={handleChange}
          required
        />

        <textarea
          name="description"
          placeholder="Description"
          className="form-control mb-3"
          value={formData.description}
          onChange={handleChange}
        />

        <button
          type="submit"
          className="btn btn-primary"
        >
          Add Expense
        </button>

      </form>

      <div className="card p-3">

        <h5>
          Expense List
        </h5>

        <table className="table">

          <thead>
            <tr>
              <th>Title</th>
              <th>Amount</th>
              <th>Category</th>
              <th>Date</th>
              <th>Action</th>
            </tr>
          </thead>

          <tbody>

            {expenses.map((expense) => (

              <tr key={expense.id}>

                <td>{expense.title}</td>

                <td>
                  ₹{expense.amount}
                </td>

                <td>
                  {expense.category}
                </td>

                <td>
                  {expense.date}
                </td>

                <td>

                  <button
                    className="btn btn-danger btn-sm"
                    onClick={() =>
                      handleDelete(expense.id)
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

export default ExpensePage;