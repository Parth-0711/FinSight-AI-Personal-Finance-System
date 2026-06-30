import axiosInstance from "../api/axiosConfig";

export const downloadReport = async () => {

  const response = await axiosInstance.get(
    "/report/pdf",
    {
      responseType: "blob",
      headers: {
        Authorization:
          `Bearer ${localStorage.getItem("token")}`
      }
    }
  );

  return response.data;
};