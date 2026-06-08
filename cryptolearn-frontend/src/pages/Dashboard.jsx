import SidebarLeft from "../components/SidebarLeft";
import SidebarRight from "../components/SidebarRight";
import Watchlist from "../components/Watchlist";
import CoinTable from "../components/CoinTable";

import { useEffect, useState } from "react";

import { getPortfolioSummary } from "../services/portfolioService";
import { getUserTransactions } from "../services/transactionService";

function Dashboard() {

    const [summary, setSummary] = useState(null);

    const [transactions,
        setTransactions] = useState([]);

    useEffect(() => {

        loadDashboardData();

    }, []);

    const loadDashboardData =
        async () => {

            try {

                const userId =
                    sessionStorage.getItem(
                        "userId"
                    );

                if (!userId) {
                    return;
                }

                const summaryData =
                    await getPortfolioSummary(
                        userId
                    );

                const transactionData =
                    await getUserTransactions(
                        userId
                    );

                setSummary(summaryData);

                setTransactions(
                    transactionData
                );

            } catch (error) {

                console.error(error);
            }
        };

    return (

        <div className="dashboard">

            <SidebarLeft
                summary={summary}
                transactions={transactions}
            />

            <div className="main-content">
                <div className="dashboard-heading">

                <h2>
                    CryptoLearn Dashboard
                </h2>
                <p>
                Search and track your favorite crypto assets
                 </p>
                </div>



                <Watchlist />

                <CoinTable />

            </div>

            <SidebarRight
                summary={summary}
            />

        </div>
    );
}

export default Dashboard;