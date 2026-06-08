import { useEffect, useState } from "react";
import { getHoldingSummary }
from "../services/holdingsService";

function Holdings() {

    const [holdings, setHoldings] =
        useState([]);

    useEffect(() => {
        loadHoldings();
    }, []);

    const loadHoldings = async () => {

        try {
            const userId =
            sessionStorage.getItem(
            "userId"
            );

            const data =
            await getHoldingSummary(
            userId
            );
            

            setHoldings(data);

        } catch (error) {

            console.error(error);
        }
    };

    return (

        <div className="holdings-container">

            <h2>My Holdings</h2>

            <table border="1">

                <thead>

                    <tr>
                        <th>Coin</th>
                        <th>Quantity</th>
                        <th>Invested</th>
                        <th>Current Price</th>
                        <th>Current Value</th>
                        <th>Profit/Loss</th>
                    </tr>

                </thead>

                <tbody>

                    {holdings.map((holding) => (

                        <tr
                            key={holding.coinSymbol}
                        >

                            <td>
                                {holding.coinSymbol}
                            </td>

                            <td>
                                {holding.quantity}
                            </td>

                            <td>
                                ₹{holding.amountInvested}
                            </td>

                            <td>
                                ₹{holding.currentPrice}
                            </td>

                            <td>
                                ₹{holding.currentValue}
                            </td>
                            <td
                            style={{
                             color:
                            holding.profitLoss >= 0
                            ? "green"
                            : "red"
                            }}
                            >
                            ₹{holding.profitLoss}
                            </td>
                            

                        </tr>

                    ))}

                </tbody>

            </table>

        </div>
    );
}

export default Holdings;