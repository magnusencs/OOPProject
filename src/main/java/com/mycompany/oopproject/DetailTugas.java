package com.mycompany.oopproject;

import java.io.Serializable;

public class DetailTugas implements Serializable {

    private static final long serialVersionUID = 1L;

    private String catatan;

    public DetailTugas() {
        this.catatan = "";
    }

    public String getCatatan() {
        return catatan;
    }

    public void setCatatan(String catatan) {
        this.catatan = catatan;
    }
}