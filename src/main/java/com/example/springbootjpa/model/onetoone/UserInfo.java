package com.example.springbootjpa.model.onetoone;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class UserInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private int userId;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "user_auth_id_fk")
    private UserAuth userAuth;
    // this is creates a fk column names user_auth_id_fk in UserInfo table

    private String fName;
    private String lName;

    public String getfName() {
        return fName;
    }

    public void setfName(String fName) {
        this.fName = fName;
    }

    public String getlName() {
        return lName;
    }

    public void setlName(String lName) {
        this.lName = lName;
    }
}
