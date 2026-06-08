import api from "./api";

export const getAllPrices =
    async () => {

        const response =
            await api.get("/prices");

        return response.data;
    };