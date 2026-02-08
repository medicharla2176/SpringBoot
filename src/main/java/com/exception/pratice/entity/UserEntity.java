package com.exception.pratice.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.time.ZoneId;

@Entity
@Table(name="exceptiontest")
public class UserEntity {
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String userName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public LocalDateTime getCreatedate() {
        return createdate;
    }

    public void setCreatedate(LocalDateTime createdate) {
        this.createdate = createdate;
    }

    public LocalDateTime getUpdatedate() {
        return updatedate;
    }

    public void setUpdatedate(LocalDateTime updatedate) {
        this.updatedate = updatedate;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name="User_ID")
    private Long id;

    public String getUserName() {
        return userName;
    }

    @Column(name="userName")
private String userName;
    @Column(name="userAddress")
private String address;
    @Column(name="userNumbr")
private String number;
    @Column(name="userCreatedate")
private LocalDateTime createdate;
    @Column(name="userUpdatedate")
private  LocalDateTime updatedate;


    // 🔥 AUTO SET ON INSERT
    @PrePersist
    protected void onCreate() {
        this.createdate = LocalDateTime.now(ZoneId.of("Asia/Kolkata"));
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedate = LocalDateTime.now(ZoneId.of("Asia/Kolkata"));
    }
}
