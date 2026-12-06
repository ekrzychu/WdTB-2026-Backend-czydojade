package pl.wsb.czydojade.transport.repository;

public interface LineCapacitySummary {

    String getLineNumber();

    Long getVehicleCount();

    Long getTotalCapacity();
}
