import axiosInstance from "../api/axiosConfig";

const getHeaders = () => ({
  headers: {
    Authorization: `Bearer ${localStorage.getItem("token")}`
  }
});

export const getBudgets = async () => {
  const response = await axiosInstance.get(
    "/budgets",
    getHeaders()
  );

  return response.data;
};

export const addBudget = async (budgetData) => {
  const response = await axiosInstance.post(
    "/budgets",
    budgetData,
    getHeaders()
  );

  return response.data;
};

export const deleteBudget = async (id) => {
  await axiosInstance.delete(
    `/budgets/${id}`,
    getHeaders()
  );
};