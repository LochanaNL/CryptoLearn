import { Link } from "react-router-dom";

function SidebarLeft({ summary, transactions }) {

    return (

        <div className="left-sidebar">

            <h2>Portfolio</h2>

            <p>
                Balance: ₹{summary?.currentBalance ?? 0}
            </p>

            <h3>Holdings</h3>

            <p>
                Holdings: {summary?.numberOfHoldings ?? 0}
            </p>

            <Link to="/holdings">
                <button>View Holdings</button>
            </Link>

            <h3>Recent Transactions</h3>

            {
                transactions?.length > 0
                    ? transactions
                        .slice(0, 2)
                        .map((tx) => (
                            <div key={tx.transactionId}>

                                <strong>
                                    {tx.coinSymbol}
                                </strong>

                                {" - "}
                                {tx.transactionType}
                                {" - "}
                                ₹{tx.totalAmount}

                            </div>
                        ))
                    : <p>No Transactions</p>
            }

            <Link to="/transactions">
                <button>See More</button>
            </Link>

        </div>
    );
}

export default SidebarLeft;