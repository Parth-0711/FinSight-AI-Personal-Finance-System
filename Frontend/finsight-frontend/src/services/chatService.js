import axiosInstance from "../api/axiosConfig";

export const sendMessage = async (message) => {

    const response = await axiosInstance.post(
        "/chat",
        {
            message: message
        }
    );

    return response.data;
};