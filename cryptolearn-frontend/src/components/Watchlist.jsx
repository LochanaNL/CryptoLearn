import {
    useState,
    useContext,
    useEffect
} from "react";

import coins from "../data/coins";

import {
    WatchlistContext
} from "../context/WatchlistContext";

import {
    getAllPrices
} from "../services/coinPriceService";

function Watchlist() {

    const [search, setSearch] =
        useState("");

    const [prices, setPrices] =
        useState({});

    const { watchlist } =
        useContext(WatchlistContext);

    useEffect(() => {

        loadPrices();

    }, []);

    const loadPrices = async () => {

        try {

            const data =
                await getAllPrices();

            setPrices(data);

        } catch (error) {

            console.error(error);
        }
    };

    const filteredCoins =
        coins.filter(
            (coin) =>
                coin.name
                    .toLowerCase()
                    .includes(
                        search.toLowerCase()
                    )
                ||
                coin.symbol
                    .toLowerCase()
                    .includes(
                        search.toLowerCase()
                    )
        );

    return (

        <div className="watchlist-container">

            <input
                type="text"
                placeholder="Search BTC, ETH..."
                value={search}
                onChange={(e) =>
                    setSearch(
                        e.target.value
                    )
                }
            />

            {
                search !== "" &&

                <div>

                    <h3>
                        Search Results
                    </h3>

                    {
                        filteredCoins.map(
                            (coin) => (

                                <div
                                    key={
                                        coin.symbol
                                    }
                                >

                                    <strong>
                                        {coin.name}
                                    </strong>

                                    {" - "}

                                    {
                                        coin.symbol
                                    }

                                </div>
                            )
                        )
                    }

                </div>
            }

            <h2>
                My Watchlist
            </h2>

            {
                watchlist.length === 0

                    ? (

                        <p>
                            No coins added
                        </p>

                    )

                    : (

                        watchlist.map(
                            (coin) => (

                                <div
                                    key={
                                        coin.symbol
                                    }
                                >

                                    <strong>
                                        {coin.name}
                                    </strong>

                                    {" - "}

                                    {
                                        coin.symbol
                                    }

                                    {" - "}

                                    {
                                        prices[
                                            coin.symbol
                                        ] !== undefined

                                            ? `₹${prices[
                                                coin.symbol
                                            ].toLocaleString()}`

                                            : "Loading..."
                                    }

                                </div>
                            )
                        )
                    )
            }

        </div>
    );
}

export default Watchlist;