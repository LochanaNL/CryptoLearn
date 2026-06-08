import api from "./api";

export const buyCoin = async (tradeData) => {

    const response =
        await api.post(
            "/trade/buy",
            tradeData
        );

    return response.data;
};

export const sellCoin = async (tradeData) => {

    const response =
        await api.post(
            "/trade/sell",
            tradeData
        );

    return response.data;
};