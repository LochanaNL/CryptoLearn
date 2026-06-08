import api from "./api";

export const getPortfolioSummary = async (userId) => {
    const response =
        await api.get(`/portfolio/summary/${userId}`);

    return response.data;
};