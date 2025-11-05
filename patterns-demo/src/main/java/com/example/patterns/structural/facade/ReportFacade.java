package com.example.patterns.structural.facade;

public class ReportFacade {
    public String generateDailyReport() {
        // Pretend to gather data, aggregate, and format
        String data = fetchData();
        String aggregated = aggregate(data);
        return format(aggregated);
    }

    private String fetchData() { return "raw:10,20,30"; }
    private String aggregate(String data) { return "sum=60"; }
    private String format(String aggregated) { return "REPORT{" + aggregated + '}'; }
}


