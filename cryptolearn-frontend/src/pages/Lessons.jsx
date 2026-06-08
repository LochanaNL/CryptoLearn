import {
    useEffect,
    useState
} from "react";

import {
    getAllLessons
} from "../services/lessonService";

function Lessons() {

    const [lessons, setLessons] =
        useState([]);

    useEffect(() => {

        loadLessons();

    }, []);

    const loadLessons = async () => {

        try {

            const data =
                await getAllLessons();

            setLessons(data);

        } catch (error) {

            console.error(error);
        }
    };

    return (

        <div className="lesson-page">

            <h1>
                Crypto Learning Center
            </h1>

            {
                lessons.map(
                    (lesson) => (

                        <div
                            key={
                                lesson.lessonId
                            }
                            style={{
                                border:
                                    "1px solid lightgray",
                                padding:
                                    "15px",
                                marginBottom:
                                    "15px"
                            }}
                        >

                            <h2>
                                {lesson.title}
                            </h2>

                            <p>
                                {lesson.content}
                            </p>

                        </div>
                    )
                )
            }

        </div>
    );
}

export default Lessons;