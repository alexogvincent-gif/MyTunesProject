package dk.sea.mytunes.BE;

import java.util.List;

public class Playlist {
    //Variables
    private List<Song> songs;
    private int id;
    private String name;

    //Constructor
    public Playlist(int id, String name) {
        this.id = id;
        this.name = name;

    }

    //getters and setters and toString
    public int getId() {return id;}

    public String getName() {return name;}


    public void setId(int id) {this.id = id;}

    public void setName(String name) {this.name = name;}

    @Override
    public String toString(){return name;}

    public List<Song> getSongs(){return songs;}

    public void setSongs(List<Song> songs) {this.songs = songs;}
}
