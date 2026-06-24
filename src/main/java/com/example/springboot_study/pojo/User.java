/**
 * @Author:Lenovo
 * @Description:User
 * @DATA 2026/6/24/10:50
 * @Modified By:
 */


package com.example.springboot_study.pojo;

import jakarta.persistence.*;

@Table(name = "tabel_user")
@Entity
public class User {
    //主键注解
@Id
@GeneratedValue(strategy = GenerationType.AUTO)
@Column(name = "user_id")
    private Integer userid;
@Column(name = "username")
    private String username;
@Column(name = "password")
    private String password;
@Column(name = "email")
    private String email;

    @Override
    public String toString() {
        return "User{" +
                "userid=" + userid +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", email='" + email + '\'' +
                '}';
    }

    public Integer getUserid() {
        return userid;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getEmail() {
        return email;
    }
}
