import api from "./api";

export const getAllLessons = async () => {

    const response =
        await api.get("/lessons");

    return response.data;
};

export const getLesson = async (lessonId) => {

    const response =
        await api.get(
            `/lessons/${lessonId}`
        );

    return response.data;
};