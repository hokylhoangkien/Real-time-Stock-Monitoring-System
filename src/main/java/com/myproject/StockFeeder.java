package com.myproject;

import java.util.*;

public class StockFeeder {
    private List<Stock> stockList = new ArrayList<>();
    private Map<String, List<StockViewer>> viewers = new HashMap<>();
    private static StockFeeder instance = null;

    // TODO: Implement Singleton pattern
    private StockFeeder() {}

    public static StockFeeder getInstance() {
        // TODO: Implement Singleton logic
        if (instance == null) {
            synchronized (StockFeeder.class) {
                if (instance == null) {
                    instance = new StockFeeder();
                }
            }
        }
        return instance;
    }

    public void addStock(Stock stock) {
        // TODO: Implement adding a stock to stockList
        if (stockList.stream().noneMatch(s -> s.getCode().equals(stock.getCode()))) {
            stockList.add(stock);
            viewers.putIfAbsent(stock.getCode(), new ArrayList<>());
        }
    }

    public void registerViewer(String code, StockViewer stockViewer) {
        // TODO: Implement registration logic, including checking stock existence
        if (viewers.containsKey(code)) {
            List<StockViewer> vl = viewers.get(code);
            for (StockViewer viewer : vl) {
                if (viewer.getClass().equals(stockViewer.getClass())) {
                    Logger.errorRegister(code);
                    return;
                }
            }
            vl.add(stockViewer);
        } else {
            Logger.errorRegister(code);
        }
    }    

    public void unregisterViewer(String code, StockViewer stockViewer) {
        // TODO: Implement unregister logic, including error logging
        if (viewers.containsKey(code) && viewers.get(code).remove(stockViewer)) {
        } else {
            Logger.errorUnregister(code);
        }
    }

    public void notify(StockPrice stockPrice) {
        // TODO: Implement notifying registered viewers about price updates
        List<StockViewer> stockViewers = viewers.get(stockPrice.getCode());
    if (stockViewers != null) {
        for (StockViewer viewer : stockViewers) {
            viewer.onUpdate(stockPrice);
        }
    }
    }
}
