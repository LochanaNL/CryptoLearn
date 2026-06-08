import { useEffect, useState }
from "react";

import {
    getPortfolioSummary
}
from "../services/portfolioService";

function Portfolio() {

    const [summary, setSummary] =
        useState(null);

    useEffect(() => {

        loadPortfolio();

    }, []);

    const loadPortfolio =
        async () => {

            const userId =
                sessionStorage.getItem(
                    "userId"
                );

            if (!userId) {

                alert(
                    "Please Login First"
                );

                return;
            }

            const data =
                await getPortfolioSummary(
                    userId
                );

            setSummary(data);
        };

    return (

        <div>

            <h2>
                Portfolio
            </h2>

            <p>
                Balance: ₹
                {summary?.currentBalance ?? 0}
            </p>

        </div>
    );
}

export default Portfolio;