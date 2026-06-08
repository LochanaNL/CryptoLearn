import { useState, useEffect } from "react";

import coins from "../data/coins";

import {
    getAllPrices
} from "../services/coinPriceService";

import {
    buyCoin,
    sellCoin
} from "../services/tradeService";

function Trade() {

    const [coinSymbol, setCoinSymbol] =
        useState("BTC");

    const [quantity, setQuantity] =
        useState("");

    const [prices, setPrices] =
        useState({});

    const [message, setMessage] =
        useState("");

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

    const handleBuy = async () => {

        try {

            const request = {

                userId:
                Number(
                sessionStorage.getItem(
                "userId"
                )
                ),

                coinSymbol,

                quantity:
                    Number(quantity),

                pricePerCoin:
                    prices[coinSymbol]
            };

            const response =
                await buyCoin(
                    request
                );

            setMessage(response);

        } catch (error) {

            console.error(error);

            setMessage(
                "Buy Failed"
            );
        }
    };

    const handleSell = async () => {

        try {

            const request = {

            userId: Number(
            sessionStorage.getItem(
            "userId"
            )
            ),
           coinSymbol,

            quantity: Number(quantity)
            };

            const response =
                await sellCoin(
                    request
                );

            setMessage(response);

        } catch (error) {

            console.error(error);

            setMessage(
                "Sell Failed"
            );
        }
    };

    return (

        <div className="trade-container">

            <h1>
                Trade Cryptocurrency
            </h1>

            <div>

                <label>
                    Coin
                </label>

                <br />

                <select
                    value={
                        coinSymbol
                    }
                    onChange={(e) =>
                        setCoinSymbol(
                            e.target.value
                        )
                    }
                >

                    {
                        coins.map(
                            (coin) => (

                                <option
                                    key={
                                        coin.symbol
                                    }
                                    value={
                                        coin.symbol
                                    }
                                >
                                    {
                                        coin.symbol
                                    }
                                </option>

                            )
                        )
                    }

                </select>

            </div>

            <br />

            <div>

                <label>
                    Quantity
                </label>

                <br />

                <input
                    type="number"
                    value={quantity}
                    onChange={(e) =>
                        setQuantity(
                            e.target.value
                        )
                    }
                />

            </div>

            <br />

            <div>

                <strong>

                    Current Price:

                </strong>

                {" "}

                {
                    prices[
                        coinSymbol
                    ] !== undefined

                        ? `₹${prices[
                            coinSymbol
                        ].toLocaleString()}`

                        : "Loading..."
                }

            </div>

            <br />

            <button
                onClick={
                    handleBuy
                }
            >
                BUY
            </button>

            {" "}

            <button
                onClick={
                    handleSell
                }
            >
                SELL
            </button>

            <br />
            <br />

            <p>
                {message}
            </p>

        </div>
    );
}

export default Trade;