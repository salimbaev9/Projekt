package models;

import enums.Gender;

public class Reader {
    private Long id;
    private String fullname;
    private String emaill;
    private String phonNmaber;
    private Gender gender;

    public Reader(Long id, String fullname, String emaill, String phonNmaber, Gender gender) {
        this.id = id;
        this.fullname = fullname;
        this.emaill = emaill;
        this.phonNmaber = phonNmaber;
        this.gender = gender;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public String getEmaill() {
        return emaill;
    }

    public void setEmaill(String emaill) {
        this.emaill = emaill;
    }

    public String getPhonNmaber() {
        return phonNmaber;
    }

    public void setPhonNmaber(String phonNmaber) {
        this.phonNmaber = phonNmaber;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    @Override
    public String toString() {
        return "Reader{" +
                "id=" + id +
                ", fullname='" + fullname + '\'' +
                ", emaill='" + emaill + '\'' +
                ", phonNmaber='" + phonNmaber + '\'' +
                ", gender=" + gender +
                '}';
    }
}