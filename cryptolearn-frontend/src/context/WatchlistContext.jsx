import { createContext, useState } from "react";

export const WatchlistContext =
    createContext();

export function WatchlistProvider({ children }) {

    const [watchlist, setWatchlist] =
        useState([]);

    const toggleWatchlist = (coin) => {

        const exists =
            watchlist.find(
                (c) =>
                    c.symbol === coin.symbol
            );

        if (exists) {

            setWatchlist(
                watchlist.filter(
                    (c) =>
                        c.symbol !== coin.symbol
                )
            );

        } else {

            setWatchlist([
                ...watchlist,
                coin
            ]);
        }
    };

    return (

        <WatchlistContext.Provider
            value={{
                watchlist,
                toggleWatchlist
            }}
        >
            {children}
        </WatchlistContext.Provider>
    );
}