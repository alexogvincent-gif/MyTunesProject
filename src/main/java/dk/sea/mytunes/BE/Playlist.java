package dk.sea.mytunes.BE;

import java.util.ArrayList;
import java.util.List;

public class Playlist {
    private List<Playlist> playlists;
    private int id;
    private String name;


    public Playlist(int id, String name, List<Playlist> playlists) {
        this.id = id;
        this.name = name;
        if (playlists != null) {
            this.playlists = playlists;
        } else {
            this.playlists = new ArrayList<>();
        }
    }

    public int getId() {return id;}

    public String getName() {return name;}

    public List<Playlist> getPlaylist() {return playlists;}

    public void setId(int id) {this.id = id;}

    public void setName(String name) {this.name = name;}

    public void setPlaylist(List<Playlist> playlists) {this.playlists = playlists;}

    @Override
    public String toString(){
        return name;
    }

}
