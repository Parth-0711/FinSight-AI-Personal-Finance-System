import axiosInstance from "../api/axiosConfig";

const getHeaders = () => ({
  headers: {
    Authorization:
      `Bearer ${localStorage.getItem("token")}`
  }
});

export const getProfile = async () => {

  const response =
    await axiosInstance.get(
      "/users/me",
      getHeaders()
    );

  return response.data;
};