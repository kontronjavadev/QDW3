package com.kontron.qdw.dto.mv.report;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

public class TraceBoMReportResultDTO implements Serializable {

    private static final long serialVersionUID = 5749259873264906960L;

    private LocalDate creationDate;
    private LocalDate lastUpdate;
    private int version;

    private Long serialObjectId;
    private String serialNumber;
    private String customerSerialNumber;
    private String productionOrderNumber = "";

    private Long traceBoMId;
    private String customerName = "";
    private String supplierName = "";
    private String dateCode;
    private String manufacturerName;

    private LocalDate shipmentDate = null;
    private String shipmentOrderNumber = "";

    private LocalDate arrivalDate = null;
    private String arrivalOrderNumber = "";



    public TraceBoMReportResultDTO() {
        super();
    }

    public TraceBoMReportResultDTO(Long serialObjectId) {
        super();
        this.serialObjectId = serialObjectId;
    }

    public TraceBoMReportResultDTO(Long serialObjectId, String serialNumber, String customerSerialNumber, String productionOrderNumber,
            Long traceBoMId, String customerName, String supplierName, String dateCode, String manufacturerName, LocalDate shipmentDate,
            String shipmentOrderNumber) {
        super();
        this.serialObjectId = serialObjectId;
        this.serialNumber = serialNumber;
        this.customerSerialNumber = customerSerialNumber;
        this.productionOrderNumber = productionOrderNumber;

        this.traceBoMId = traceBoMId;
        this.customerName = customerName;
        this.supplierName = supplierName;
        this.dateCode = dateCode;
        this.manufacturerName = manufacturerName;

        this.shipmentDate = shipmentDate;
        this.shipmentOrderNumber = shipmentOrderNumber;
    }


    public TraceBoMReportResultDTO(Long serialObjectId, String serialNumber, String customerSerialNumber, String productionOrderNumber,
            Long traceBoMId, String customerName, String supplierName, String dateCode, String manufacturerName,
            LocalDate shipmentDate, String shipmentOrderNumber,
            LocalDate arrivalDate, String arrivalOrderNumber) {
        this(serialObjectId, serialNumber, customerSerialNumber, productionOrderNumber,
                traceBoMId, customerName, supplierName, dateCode, manufacturerName,
                shipmentDate, shipmentOrderNumber);

        this.arrivalDate = arrivalDate;
        this.arrivalOrderNumber = arrivalOrderNumber;
    }



    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        TraceBoMReportResultDTO other = (TraceBoMReportResultDTO) obj;
        return Objects.equals(serialObjectId, other.serialObjectId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(serialObjectId);
    }



    public LocalDate getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(LocalDate creationDate) {
        this.creationDate = creationDate;
    }

    public LocalDate getLastUpdate() {
        return lastUpdate;
    }

    public void setLastUpdate(LocalDate lastUpdate) {
        this.lastUpdate = lastUpdate;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public Long getSerialObjectId() {
        return serialObjectId;
    }

    public void setSerialObjectId(Long serialObjectId) {
        this.serialObjectId = serialObjectId;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getCustomerSerialNumber() {
        return customerSerialNumber;
    }

    public void setCustomerSerialNumber(String customerSerialNumber) {
        this.customerSerialNumber = customerSerialNumber;
    }

    public String getProductionOrderNumber() {
        return productionOrderNumber;
    }

    public void setProductionOrderNumber(String productionOrderNumber) {
        this.productionOrderNumber = productionOrderNumber;
    }

    public Long getTraceBoMId() {
        return traceBoMId;
    }

    public void setTraceBoMId(Long traceBoMId) {
        this.traceBoMId = traceBoMId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    public String getDateCode() {
        return dateCode;
    }

    public void setDateCode(String dateCode) {
        this.dateCode = dateCode;
    }

    public String getManufacturerName() {
        return manufacturerName;
    }

    public void setManufacturerName(String manufacturerName) {
        this.manufacturerName = manufacturerName;
    }

    public LocalDate getShipmentDate() {
        return shipmentDate;
    }

    public void setShipmentDate(LocalDate shipmentDate) {
        this.shipmentDate = shipmentDate;
    }

    public String getShipmentOrderNumber() {
        return shipmentOrderNumber;
    }

    public void setShipmentOrderNumber(String shipmentOrderNumber) {
        this.shipmentOrderNumber = shipmentOrderNumber;
    }

    public LocalDate getArrivalDate() {
        return arrivalDate;
    }

    public void setArrivalDate(LocalDate arrivalDate) {
        this.arrivalDate = arrivalDate;
    }

    public String getArrivalOrderNumber() {
        return arrivalOrderNumber;
    }

    public void setArrivalOrderNumber(String arrivalOrderNumber) {
        this.arrivalOrderNumber = arrivalOrderNumber;
    }

}
