import api from "./api";

export const getUserTransactions = async (userId) => {
    const response =
        await api.get(`/transactions/${userId}`);

    return response.data;
};