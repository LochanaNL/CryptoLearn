import { useEffect, useState } from "react";
import { getUserTransactions } from "../services/transactionService";

function Transactions() {

    const [transactions, setTransactions] =
        useState([]);

    useEffect(() => {

        loadTransactions();

    }, []);

    const loadTransactions =
        async () => {

            try {

                const userId =
                    sessionStorage.getItem(
                        "userId"
                    );

                const data =
                    await getUserTransactions(
                        userId
                    );

                setTransactions(data);

            } catch (error) {

                console.error(error);
            }
        };

    return (

        <div className="transactions-container">

            <h2>
                Transaction History
            </h2>

            {
                transactions.length === 0

                    ? (

                        <p>
                            No Transactions Found
                        </p>

                    )

                    : (

                        <table>

                            <thead>

                                <tr>

                                    <th>ID</th>

                                    <th>Coin</th>

                                    <th>Type</th>

                                    <th>Amount</th>

                                    <th>Date & Time</th>

                                </tr>

                            </thead>

                            <tbody>

                                {
                                     transactions.map((tx, index) =>(

                                            <tr
                                                key={
                                                    tx.transactionId
                                                }
                                            >

                                                <td>
                                                     {index + 1}
                                                </td>

                                                <td>
                                                    {
                                                        tx.coinSymbol
                                                    }
                                                </td>

                                                <td>
                                                    {
                                                        tx.transactionType
                                                    }
                                                </td>

                                                <td>
                                                    ₹
                                                    {
                                                        tx.totalAmount
                                                    }
                                                </td>

                                                <td>

                                                    {
                                                        new Date(
                                                            tx.transactionTime
                                                        ).toLocaleString()
                                                    }

                                                </td>

                                            </tr>
                                        )
                                    )
                                }

                            </tbody>

                        </table>

                    )
            }

        </div>
    );
}

export default Transactions;