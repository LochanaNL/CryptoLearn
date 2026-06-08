import { useContext, useEffect, useState } from "react";
import coins from "../data/coins";
import { getAllPrices } from "../services/coinPriceService";

import {
    WatchlistContext
} from "../context/WatchlistContext";

function CoinTable() {

    const [prices, setPrices] =
        useState({});

    const {
        watchlist,
        toggleWatchlist
    } = useContext(
        WatchlistContext
    );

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

    return (

        <div>

            <h2>Coin Market</h2>

            <table>

                <thead>

                    <tr>

                        <th>Name</th>
                        <th>Symbol</th>
                        <th>Price</th>
                        <th>Watchlist</th>

                    </tr>

                </thead>

                <tbody>

                    {coins.map((coin) => {

                        const isAdded =
                            watchlist.some(
                                (c) =>
                                    c.symbol ===
                                    coin.symbol
                            );

                        return (

                            <tr
                                key={
                                    coin.symbol
                                }
                            >

                                <td>
                                    {coin.name}
                                </td>

                                <td>
                                    {coin.symbol}
                                </td>
                                <td>
  {prices[coin.symbol] !== undefined
    ? `₹${prices[coin.symbol].toLocaleString()}`
    : "Loading..."}
</td>
                                

                                <td>

                                    <button
                                        onClick={() =>
                                            toggleWatchlist(
                                                coin
                                            )
                                        }
                                    >
                                        {
                                            isAdded
                                                ? "★"
                                                : "☆"
                                        }
                                    </button>

                                </td>

                            </tr>
                        );
                    })}

                </tbody>

            </table>

        </div>
    );
}

export default CoinTable;