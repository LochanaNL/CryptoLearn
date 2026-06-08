import api from "./api";

export const getAllQuizzes = async () => {

    const response =
        await api.get("/quizzes");

    return response.data;
};

export const getQuestions = async (
    quizId
) => {

    const response =
        await api.get(
            `/quizzes/${quizId}/questions`
        );

    return response.data;
};

export const submitQuiz = async (
    quizData
) => {

    const response =
        await api.post(
            "/quizzes/submit",
            quizData
        );

    return response.data;
};

export const getQuizResults = async (
    userId
) => {

    const response =
        await api.get(
            `/quizzes/results/${userId}`
        );

    return response.data;
};