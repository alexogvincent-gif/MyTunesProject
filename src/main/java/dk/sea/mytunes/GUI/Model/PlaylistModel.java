package dk.sea.mytunes.GUI.Model;

import dk.sea.mytunes.BE.Playlist;
import dk.sea.mytunes.BE.Song;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class PlaylistModel {
    private PlaylistModel playlistModel;
    private ObservableList<Playlist> playlists = FXCollections.observableArrayList();
    private ObservableList<Song> songs = FXCollections.observableArrayList();

}

