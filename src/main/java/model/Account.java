package model;

import java.io.Serializable;

public class Account implements Serializable {
    private String studentID;
    private String password;

    public Account(String studentID, String password) {
        this.studentID = studentID;
        setPassword(password);
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getStudentID() { return studentID; }
    public String getPassword() { return password; }
}

