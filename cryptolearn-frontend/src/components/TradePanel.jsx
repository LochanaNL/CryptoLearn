function TradePanel() {

    const handleTrade = () => {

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

        alert(
            "Trade functionality coming soon"
        );
    };

    return (

        <div>

            <h2>Trade</h2>

            <p>
                Balance: ₹0
            </p>

            <button
                onClick={handleTrade}
            >
                BUY
            </button>

            <button
                onClick={handleTrade}
            >
                SELL
            </button>

        </div>
    );
}

export default TradePanel;