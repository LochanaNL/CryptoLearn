import { useState } from "react";
import {
    useNavigate,
    Link
} from "react-router-dom";

import {
    registerUser
} from "../services/userService";

function Register() {

    const navigate =
        useNavigate();

    const [email, setEmail] =
        useState("");

    const [password,
        setPassword] =
        useState("");

    const [message,
        setMessage] =
        useState("");

    const handleRegister =
        async () => {

            try {

                await registerUser({

                    email,
                    password

                });

                setMessage(
                    "Registration Successful"
                );

                navigate("/login");

            } catch (error) {

                console.error(error);

                setMessage(
                    "Registration Failed"
                );
            }
        };

    return (

        <div className="auth-container">

            <h1>Register</h1>

            <input
                type="email"
                placeholder="Email"
                value={email}
                onChange={(e) =>
                    setEmail(
                        e.target.value
                    )
                }
            />

            <input
                type="password"
                placeholder="Password"
                value={password}
                onChange={(e) =>
                    setPassword(
                        e.target.value
                    )
                }
            />

            <button
                onClick={
                    handleRegister
                }
            >
                Register
            </button>

            <p>{message}</p>

            <p className="auth-link">

                Already have an account?

                {" "}

                <Link to="/login">
                    Login Here
                </Link>

            </p>

        </div>
    );
}

export default Register;