import { useEffect, useState } from "react";

import DashboardLayout from "../../components/layout/DashboardLayout";

import {
  getIncomes,
  addIncome,
  deleteIncome
} from "../../services/incomeService";

function IncomePage() {

  const [incomes, setIncomes] =
    useState([]);

  const [formData, setFormData] =
    useState({
      title: "",
      amount: "",
      source: "",
      date: "",
      description: ""
    });

  useEffect(() => {
    loadIncomes();
  }, []);

  const loadIncomes = async () => {

    try {

      const data =
        await getIncomes();

      setIncomes(data);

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

      await addIncome(formData);

      setFormData({
        title: "",
        amount: "",
        source: "",
        date: "",
        description: ""
      });

      loadIncomes();

    } catch (error) {

      console.log(error);

    }
  };

  const handleDelete = async (id) => {

    try {

      await deleteIncome(id);

      loadIncomes();

    } catch (error) {

      console.log(error);

    }
  };

  return (
    <DashboardLayout>

      <h2 className="mb-4">
        Income Management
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
          name="source"
          placeholder="Source"
          className="form-control mb-2"
          value={formData.source}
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
          className="btn btn-success"
        >
          Add Income
        </button>

      </form>

      <div className="card p-3">

        <h5>
          Income List
        </h5>

        <table className="table">

          <thead>
            <tr>
              <th>Title</th>
              <th>Amount</th>
              <th>Source</th>
              <th>Date</th>
              <th>Action</th>
            </tr>
          </thead>

          <tbody>

            {incomes.map((income) => (

              <tr key={income.id}>

                <td>{income.title}</td>

                <td>
                  ₹{income.amount}
                </td>

                <td>
                  {income.source}
                </td>

                <td>
                  {income.date}
                </td>

                <td>

                  <button
                    className="btn btn-danger btn-sm"
                    onClick={() =>
                      handleDelete(income.id)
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

export default IncomePage;