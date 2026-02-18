package model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.Period;
import java.util.List;

public class UserProfile implements Serializable {
    private String studentID;
    private String firstName;
    private String lastName;
    private String nickName;
    private String faculty;
    private String major;
    private String sex;
    private LocalDate birthDate;


    // lifestyle score 1-5
    private double sleepTime;
    private double wakeTime;
    private double cleanliness;
    private double noiseTolerance;
    private double socialLevel;

    private List<String> interests;

    public UserProfile(String studentID, String firstName, String lastName, String nickName,
                       String sex, LocalDate birthDate, String faculty, String major,
                       double sleepTime, double wakeTime, double cleanliness,
                       double noiseTolerance, double socialLevel,
                       List<String> interests) {

        // ===== VALIDATE STRING ห้ามว่าง =====
        if (isBlank(studentID) || isBlank(firstName) || isBlank(lastName) ||
                isBlank(nickName) || isBlank(sex) || isBlank(faculty) || isBlank(major)) {
            throw new IllegalArgumentException("All text fields must be filled");
        }

        // ===== VALIDATE วันเกิด =====
        if (birthDate == null) {
            throw new IllegalArgumentException("Birth date is required");
        }

        // ===== VALIDATE interests =====
        if (interests == null || interests.isEmpty()) {
            throw new IllegalArgumentException("Please select at least 1 interest");
        }

        // ===== VALIDATE StudentID =====
        if (!InputValidator.isValidStudentId(studentID)) {
            throw new IllegalArgumentException("Student ID must be 10 digits and start with entry year");
        }

        // ===== VALIDATE lifestyle score 1-5 =====
        if (!isScoreValid(sleepTime) || !isScoreValid(wakeTime) ||
                !isScoreValid(cleanliness) || !isScoreValid(noiseTolerance) ||
                !isScoreValid(socialLevel)) {
            throw new IllegalArgumentException("Lifestyle score must be between 1-5");
        }

        // ===== ถ้าผ่านหมด ค่อย assign =====
        this.studentID = studentID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.nickName = nickName;
        this.sex = sex;
        this.birthDate = birthDate;
        this.faculty = faculty;
        this.major = major;
        this.sleepTime = sleepTime;
        this.wakeTime = wakeTime;
        this.cleanliness = cleanliness;
        this.noiseTolerance = noiseTolerance;
        this.socialLevel = socialLevel;
        this.interests = interests;
    }


    // getters

    public String getStudentID() { return studentID;}

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getNickName() {
        return nickName;
    }

    public String getGender() {
        return sex;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public int getAge() {
        return Period.between(birthDate, LocalDate.now()).getYears();
    }


    public String getName(){
        return getFirstName()+" "+getLastName();
    }

    public String getFaculty() { return faculty; }
    public String getMajor() { return major; }

    public double getSleepTime() { return sleepTime; }
    public double getWakeTime() { return wakeTime; }
    public double getCleanliness() { return cleanliness; }
    public double getNoiseTolerance() { return noiseTolerance; }
    public double getSocialLevel() { return socialLevel; }

    public List<String> getInterests() { return interests; }

    // ===== setters for editing profile =====

    public void setFirstName(String firstName) {
        if(isBlank(firstName)) throw new IllegalArgumentException("First name required");
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        if(isBlank(lastName)) throw new IllegalArgumentException("Last name required");
        this.lastName = lastName;
    }

    public void setNickName(String nickName) {
        if(isBlank(nickName)) throw new IllegalArgumentException("Nickname required");
        this.nickName = nickName;
    }

    public void setGender(String sex) {
        if(isBlank(sex)) throw new IllegalArgumentException("Gender required");
        this.sex = sex;
    }

    public void setFaculty(String faculty) {
        if(isBlank(faculty)) throw new IllegalArgumentException("Faculty required");
        this.faculty = faculty;
    }

    public void setMajor(String major) {
        if(isBlank(major)) throw new IllegalArgumentException("Major required");
        this.major = major;
    }

    public void setBirthDate(LocalDate birthDate) {
        if(birthDate == null) throw new IllegalArgumentException("Birth date required");
        this.birthDate = birthDate;
    }

    public void setSleepTime(double sleepTime) {
        if(!isScoreValid(sleepTime)) throw new IllegalArgumentException("Score 1-5");
        this.sleepTime = sleepTime;
    }

    public void setWakeTime(double wakeTime) {
        if(!isScoreValid(wakeTime)) throw new IllegalArgumentException("Score 1-5");
        this.wakeTime = wakeTime;
    }

    public void setCleanliness(double cleanliness) {
        if(!isScoreValid(cleanliness)) throw new IllegalArgumentException("Score 1-5");
        this.cleanliness = cleanliness;
    }

    public void setNoiseTolerance(double noiseTolerance) {
        if(!isScoreValid(noiseTolerance)) throw new IllegalArgumentException("Score 1-5");
        this.noiseTolerance = noiseTolerance;
    }

    public void setSocialLevel(double socialLevel) {
        if(!isScoreValid(socialLevel)) throw new IllegalArgumentException("Score 1-5");
        this.socialLevel = socialLevel;
    }

    public void setInterests(List<String> interests) {
        if(interests == null || interests.isEmpty())
            throw new IllegalArgumentException("Select at least 1 interest");
        this.interests = interests;
    }


    private boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }

    private boolean isScoreValid(double score) {
        return score >= 1.0 && score <= 5.0;
    }


    class InputValidator {

        public static boolean isValidStudentId(String id) {
            if (id == null) return false;

            // ต้องเป็นเลข 10 หลัก
            if (!id.matches("\\d{10}")) return false;

            int year = Integer.parseInt(id.substring(0, 2));

            // ปีเข้า 60-80 (ปรับได้)
            return year >= 60 && year <= 80;
        }
    }

}
