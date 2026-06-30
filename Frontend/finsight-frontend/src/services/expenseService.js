import axiosInstance from "../api/axiosConfig";

const getHeaders = () => ({
  headers: {
    Authorization:
      `Bearer ${localStorage.getItem("token")}`
  }
});

export const getExpenses = async () => {

  const response =
    await axiosInstance.get(
      "/expenses",
      getHeaders()
    );

  return response.data;
};

export const addExpense = async (
  expenseData
) => {

  const response =
    await axiosInstance.post(
      "/expenses",
      expenseData,
      getHeaders()
    );

  return response.data;
};

export const deleteExpense = async (
  id
) => {

  await axiosInstance.delete(
    `/expenses/${id}`,
    getHeaders()
  );
};