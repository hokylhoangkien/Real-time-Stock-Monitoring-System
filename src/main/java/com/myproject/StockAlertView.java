package com.myproject;

import java.util.HashMap;
import java.util.Map;

public class StockAlertView implements StockViewer {
    private double alertThresholdHigh;
    private double alertThresholdLow;
    private Map<String, Double> lastAlertedPrices = new HashMap<>(); // TODO: Stores last alerted price per stock

    public StockAlertView(double highThreshold, double lowThreshold) {
        // TODO: Implement constructor
        this.alertThresholdHigh = highThreshold;
        this.alertThresholdLow = lowThreshold;
        
    }

    @Override
    public void onUpdate(StockPrice stockPrice) {
        double gia = stockPrice.getAvgPrice();
        String mastock = stockPrice.getCode();

        if (gia >= alertThresholdHigh) {
            if (!lastAlertedPrices.containsKey(mastock) || lastAlertedPrices.get(mastock) != gia) {
                alertAbove(mastock, gia);
                lastAlertedPrices.put(mastock, gia);
            }
        } else if (gia <= alertThresholdLow) {
            if (!lastAlertedPrices.containsKey(mastock) || lastAlertedPrices.get(mastock) != gia) {
                alertBelow(mastock, gia);
                lastAlertedPrices.put(mastock, gia);
            }
        }
        else{
            lastAlertedPrices.put(mastock, gia);
        }
    }

    private void alertAbove(String stockCode, double price) {
        // TODO: Call Logger to log the alert
        Logger.logAlert(stockCode, price);
    }

    private void alertBelow(String stockCode, double price) {
        // TODO: Call Logger to log the alert
        Logger.logAlert(stockCode, price);
    }
}
