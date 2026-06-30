import axiosInstance from "../api/axiosConfig";

const getHeaders = () => ({
  headers: {
    Authorization: `Bearer ${localStorage.getItem("token")}`
  }
});

export const getIncomes = async () => {
  const response = await axiosInstance.get(
    "/incomes",
    getHeaders()
  );

  return response.data;
};

export const addIncome = async (incomeData) => {
  const response = await axiosInstance.post(
    "/incomes",
    incomeData,
    getHeaders()
  );

  return response.data;
};

export const deleteIncome = async (id) => {
  await axiosInstance.delete(
    `/incomes/${id}`,
    getHeaders()
  );
};