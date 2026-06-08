import api from "./api";

export const getHoldingSummary = async (userId) => {

    const response =
        await api.get(
            `/holdings/summary/${userId}`
        );

    return response.data;
};