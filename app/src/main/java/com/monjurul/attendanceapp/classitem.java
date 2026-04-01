package com.monjurul.attendanceapp;

public class classitem {



    private long cid;

  private   String classname;
   private String subjectname;

    public classitem(String classname,String subjectname) {
        this.subjectname = subjectname;
        this.classname=classname;
    }

    public classitem(long cid, String classname, String subjectname) {
        this.cid = cid;
        this.classname = classname;
        this.subjectname = subjectname;
    }

    public String getClassname() {
        return classname;
    }

    public void setClassname(String classname) {
        this.classname = classname;
    }

    public String getSubjectname() {
        return subjectname;
    }

    public void setSubjectname(String subjectname) {
        this.subjectname = subjectname;
    }

    public long getCid() {
        return cid;
    }

    public void setCid(int cid) {
        this.cid = cid;
    }

}
