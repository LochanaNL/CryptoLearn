import { useEffect, useState } from "react";

import {
    getAllQuizzes,
    getQuestions,
    submitQuiz,
    getQuizResults
} from "../services/quizService";

function Quiz() {

    const [quizzes, setQuizzes] =
        useState([]);

    const [selectedQuiz, setSelectedQuiz] =
        useState(null);

    const [questions, setQuestions] =
        useState([]);

    const [answers, setAnswers] =
        useState({});

    const [score, setScore] =
        useState(null);

    const [results, setResults] =
        useState([]);

    useEffect(() => {

        loadQuizzes();
        loadResults();

    }, []);

    const loadQuizzes = async () => {

        try {

            const data =
                await getAllQuizzes();

            setQuizzes(data);

        } catch (error) {

            console.error(error);
        }
    };

    const loadResults = async () => {

        try {

            const userId =
                sessionStorage.getItem(
                    "userId"
                );

            if (!userId) {
                return;
            }

            const data =
                await getQuizResults(
                    userId
                );

            setResults(data);

        } catch (error) {

            console.error(error);
        }
    };

    const selectQuiz = async (quiz) => {

        try {

            setSelectedQuiz(quiz);

            const data =
                await getQuestions(
                    quiz.quizId
                );

            setQuestions(data);

            setAnswers({});

            setScore(null);

        } catch (error) {

            console.error(error);
        }
    };

    const handleAnswer = (
        questionId,
        answer
    ) => {

        setAnswers((prev) => ({

            ...prev,

            [questionId]: answer

        }));
    };

    const handleSubmit = async () => {

        try {

            const payload = {

                userId: Number(
                    sessionStorage.getItem(
                        "userId"
                    )
                ),

                quizId:
                    selectedQuiz.quizId,

                answers:
                    Object.keys(
                        answers
                    ).map(
                        (questionId) => ({

                            questionId:
                                Number(
                                    questionId
                                ),

                            selectedAnswer:
                                answers[
                                    questionId
                                ]
                        })
                    )
            };

            const result =
                await submitQuiz(
                    payload
                );

            setScore(result);

            loadResults();

        } catch (error) {

            console.error(error);
        }
    };

    return (

        <div className="quiz-card">

            <h1>
                Crypto Quiz
            </h1>
            <h2>
                Available Quizzes
            </h2>

            {
                quizzes.map((quiz) => (

                    <button
                        key={quiz.quizId}
                        onClick={() =>
                            selectQuiz(
                                quiz
                            )
                        }
                    >
                        {quiz.title}
                    </button>

                ))
            }

            <hr />

            {
                selectedQuiz && (

                    <div>

                        <h2>
                            {
                                selectedQuiz.title
                            }
                        </h2>

                        {
                            questions.map(
                                (question) => (

                                    <div
                                        key={
                                            question.questionId
                                        }
                                    >
                                        <br/>
                                        <h4>
                                            {
                                                question.questionText
                                            }
                                        </h4>

                                        {
                                            [
                                                question.optionA,
                                                question.optionB,
                                                question.optionC,
                                                question.optionD
                                            ].map(
                                                (option) => (

                                                    <div
                                                        key={
                                                            option
                                                        }
                                                    >

                                                        <input
                                                            type="radio"
                                                            name={
                                                                question.questionId
                                                            }
                                                            value={
                                                                option
                                                            }
                                                            onChange={() =>
                                                                handleAnswer(
                                                                    question.questionId,
                                                                    option
                                                                )
                                                            }
                                                        />

                                                        {option}

                                                    </div>

                                                )
                                            )
                                        }

                                    </div>

                                )
                            )
                        }

                        <br />

                        <button
                            onClick={
                                handleSubmit
                            }
                        >
                            Submit Quiz
                        </button>

                    </div>

                )
            }

            {
                score !== null && (

                    <h2>
                        Score: {score}
                    </h2>

                )
            }

            <hr />

            <h2>
                Previous Results
            </h2>

            {
                Array.isArray(results) &&
                results.map((result) => (

                    <div
                        key={
                            result.resultId
                        }
                    >

                        Quiz:
                        {" "}
                        {result.quizId}

                        {" | "}

                        Score:
                        {" "}
                        {result.score}

                    </div>

                ))
            }

        </div>
    );
}

export default Quiz;