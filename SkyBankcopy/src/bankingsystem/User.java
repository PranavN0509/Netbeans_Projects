package bankingsystem;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.text.*;

import java.text.SimpleDateFormat;

public class User {

    String name;
    String username;
    String acc_num;
    double balance;
    String dob;
    String password;
    String email;

    public User() {

    }

    public User(String name, String email, String dob, String acc_num) {
        this.name = name;
        this.email = email;
        this.dob = dob;
        this.acc_num = acc_num;
        this.balance = 0;
    }

    public User(String username, String email, String dob, String acc_num, double balance, String name) {
        this.username = username;
        this.name = name;
        this.email = email;
        this.dob = dob;
        this.acc_num = acc_num;
        this.balance = balance;
    }


    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }
    
    public void setAcc_num(String acc_num) {
        this.acc_num = acc_num;
    }
    
    public String getAcc_num() {
        return this.acc_num;
    }
    
    public String getusername(){
        return this.username;
    }
    
    public void setusername(String username){
        this.username = username;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

// Method to get date with week day
    String getDate() {
        String pattern = "E, dd-MMMMMMMMMM-yyyy";
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
        String date = simpleDateFormat.format(new Date());
        return date;
    }

    String getDateTime() {
        String pattern = "dd-M-yyyy hh:mm:ss";
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
        String date = simpleDateFormat.format(new Date());
        return date;
    }
}
