package org.demo.application;

import java.util.ArrayList;

class Item{
    public String id;
    public VolumeInfo volumeInfo;
}


class VolumeInfo {
    public String title;
    public ArrayList<String> authors;
    public String publisher;
    public String publishedDate;
    public String description;
    public String language;
    public ArrayList<String> categories;
}



public record Book(ArrayList<Item> items) {
}


