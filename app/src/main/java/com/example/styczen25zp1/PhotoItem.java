package com.example.styczen25zp1;

public class PhotoItem {

    private final int id;
    private final String alt;
    private final String filename;
    private final int category;
    private int downloads;

    public PhotoItem(int id, String alt, String filename, int category, int downloads) {
        this.id = id;
        this.alt = alt;
        this.filename = filename;
        this.category = category;
        this.downloads = downloads;
    }

    public int getId() {
        return id;
    }

    public String getAlt() {
        return alt;
    }

    public String getFilename() {
        return filename;
    }

    public int getCategory() {
        return category;
    }

    public int getDownloads() {
        return downloads;
    }

    public void incrementDownloads() {
        this.downloads++;
    }
}