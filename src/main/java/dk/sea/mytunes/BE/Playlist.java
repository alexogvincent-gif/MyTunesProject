package dk.sea.mytunes.BE;

import java.util.ArrayList;
import java.util.List;

public class Playlist {
    private List<Playlist> playlist;
    private int id;
    private String name;


    public Playlist(int id, String name, List<Playlist> playlist) {
        this.id = id;
        this.name = name;
        if (playlist != null) {
            this.playlist = playlist;
        } else {
            this.playlist = new ArrayList<>();
        }
    }

    public int getId() {return id;}

    public String getName() {return name;}

    public List<Playlist> getPlaylist() {return playlist;}

    public void setId(int id) {this.id = id;}

    public void setName(String name) {this.name = name;}

    public void setPlaylist(List<Playlist> playlist) {this.playlist = playlist;}

    @Override
    public String toString(){
        return name;
    }

}
