import axiosInstance from "../api/axiosConfig";

const getHeaders = () => ({
  headers: {
    Authorization: `Bearer ${localStorage.getItem("token")}`
  }
});

export const getDashboardSummary = async () => {
  const response = await axiosInstance.get(
    "/dashboard/summary",
    getHeaders()
  );

  return response.data;
};

export const getAiInsight = async () => {
  const response = await axiosInstance.get(
    "/ai/insights",
    getHeaders()
  );

  return response.data;
};

export const getRecentTransactions = async () => {
  const response = await axiosInstance.get(
    "/dashboard/recent-transactions",
    getHeaders()
  );

  return response.data;
};