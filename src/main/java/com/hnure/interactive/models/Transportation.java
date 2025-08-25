package com.hnure.interactive.models;

import javax.persistence.*;
import java.sql.Date;
import java.sql.Timestamp;
import java.time.LocalTime;

@Entity
public class Transportation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "dispatch", nullable = false)
    private String dispatch;

    @Column(name = "arrival", nullable = false)
    private String arrival;

    @Column(name = "create_date", nullable = false)
    private Timestamp createDate;

    @Column(name = "transportation_date", nullable = false)
    private Date transportationDate;

    @Column(name = "transportation_time", nullable = false)
    private LocalTime transportationTime;

    @Column(name = "price", nullable = false)
    private Double price;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "status", nullable = false)
    private Status status;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "client", nullable = false)
    private Client client;

    @Column(name = "height", nullable = false)
    private Double height;

    @Column(name = "length", nullable = false)
    private Double length;

    @Column(name = "width", nullable = false)
    private Double width;

    @Column(name = "weight", nullable = false)
    private Double weight;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "category", nullable = false)
    private Category category;

    public Transportation() {
        createDate = new Timestamp(new java.util.Date().getTime());
        category = new Category();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getTransportationDate() {
        return transportationDate;
    }

    public void setTransportationDate(Date transportationDate) {
        this.transportationDate = transportationDate;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public String getDispatch() {
        return dispatch;
    }

    public void setDispatch(String dispatch) {
        this.dispatch = dispatch;
    }

    public String getArrival() {
        return arrival;
    }

    public void setArrival(String arrival) {
        this.arrival = arrival;
    }

    public Timestamp getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Timestamp createDate) {
        this.createDate = createDate;
    }

    public LocalTime getTransportationTime() {
        return transportationTime;
    }

    public void setTransportationTime(LocalTime transportationTime) {
        this.transportationTime = transportationTime;
    }

    public Double getHeight() {
        return height;
    }

    public void setHeight(Double height) {
        this.height = height;
    }

    public Double getLength() {
        return length;
    }

    public void setLength(Double length) {
        this.length = length;
    }

    public Double getWidth() {
        return width;
    }

    public void setWidth(Double width) {
        this.width = width;
    }

    public Double getWeight() {
        return weight;
    }

    public void setWeight(Double weight) {
        this.weight = weight;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }
    @Override
    public String toString() {
        return "Transportation{" +
                "id=" + id +
                ", dispatch='" + dispatch + '\'' +
                ", arrival='" + arrival + '\'' +
                ", createDate=" + createDate +
                ", transportationDate=" + transportationDate +
                ", transportationTime=" + transportationTime +
                ", price=" + price +
                ", status=" + status +
                ", client=" + client +
                ", height=" + height +
                ", length=" + length +
                ", width=" + width +
                ", weight=" + weight +
                ", category=" + category +
                '}';
    }
}