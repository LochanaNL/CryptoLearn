import { Link } from "react-router-dom";

function SidebarRight({ summary }) {

    const userId =
        sessionStorage.getItem(
            "userId"
        );
    const userEmail =
    sessionStorage.getItem(
        "userEmail"
    );    
    const displayName =
    userEmail
        ? userEmail.split("@")[0]
        : "";


    const handleLogout = () => {

        sessionStorage.clear();

        window.location.href = "/";
    };

    return (

        <div className="right-sidebar">

            <div>

                <h2>Account</h2>

               {!userId ? (

    <Link to="/login">

        <button>
            Login
        </button>

    </Link>

) : (

    <>
        <p
            style={{
                marginBottom: "10px",
                fontWeight: "bold",
                color: "#0d3ba0"
            }}
        >
            Welcome
            <br />
            {displayName}
        </p>

        <button
            onClick={
                handleLogout
            }
        >
            Logout
        </button>
    </>

)} 

            </div>

            <hr />

            <div>

                <h2>Trade</h2>

                <p>
                    Balance: ₹
                    {summary?.currentBalance ?? 0}
                </p>

                <div className="trade-buttons">

                    <Link to="/trade">
                        <button>
                            BUY
                        </button>
                    </Link>

                    <Link to="/trade">
                        <button>
                            SELL
                        </button>
                    </Link>

                </div>

            </div>

            <hr />

            <div>

                <h2>Learn</h2>

                <ul>

                    <li>
                        Blockchain Basics
                    </li>

                    <li>
                        Cryptocurrency Fundamentals
                    </li>

                    <li>
                        Wallet Security
                    </li>

                </ul>

                <Link to="/lessons">

                    <button>
                        Open Lessons
                    </button>

                </Link>

            </div>

            <hr />

            <div>

                <h2>Quiz</h2>

                <p>
                    Test your crypto knowledge
                </p>

                <Link to="/quiz">

                    <button>
                        Start Quiz
                    </button>

                </Link>

            </div>

        </div>
    );
}

export default SidebarRight;