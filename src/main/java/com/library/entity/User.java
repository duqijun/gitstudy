package com.library.entity;

public class User {
    private Integer id;
    private String name;
    private String username;
    private String email;
    private String password;
    private String gender;
    private String birth_day;
    private int isAdmin; // 0-普通用户，1-管理员

    public Integer getId() {return id;}
    public void setId(Integer id) {this.id = id;}
    public String getName() {return name;}
    public void setName(String name) {this.name = name;}
    public String getUsername() {return username;}
    public void setUsername(String username) {this.username = username;}
    public String getEmail() {return email;}
    public void setEmail(String email) {this.email = email;}
    public String getPassword() {return password;}
    public void setPassword(String password) {this.password = password;}

    public void setGender(String gender) {this.gender=gender;
    }
    public String getGender() {return gender;
    }
    public void setBirthDate(String birthDate) {
        this.birth_day=birthDate;
    }

    public String getBirthDate() {return birth_day;
    }
    
    public int getIsAdmin() {return isAdmin;}
    public void setIsAdmin(int isAdmin) {this.isAdmin = isAdmin;}
}
