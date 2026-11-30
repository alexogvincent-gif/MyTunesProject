package dk.sea.mytunes.BE;

import java.util.ArrayList;
import java.util.List;

public class Playlist {
    private int id;
    private String name;
    private List<Song> songs;

    public Playlist(int id, String name) {
        this(id, name, new ArrayList<>());
    }

    public Playlist(int id, String name, List<Song> songs) {
        this.id = id;
        this.name = name;
        if (songs != null) {
            this.songs = songs;
        } else {
            this.songs = new ArrayList<>();
        }
    }

    public int getId() {return id;}

    public String getName() {return name;}

    public List<Song> getSongs() {return songs;}

    public void setId(int id) {this.id = id;}

    public void setName(String name) {this.name = name;}

    public void setSongs(List<Song> songs) {this.songs = songs;}

    @Override
    public String toString(){
        return name;
    }

}
