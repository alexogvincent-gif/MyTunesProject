package dk.sea.mytunes.GUI.Model;

import dk.sea.mytunes.BE.Playlist;
import dk.sea.mytunes.BE.Song;
import dk.sea.mytunes.BLL.PlaylistManager;
import dk.sea.mytunes.BLL.SongManager;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;

public class PlaylistModel {
    private PlaylistManager playlistManager;

    private FilteredList<Playlist> filteredList;

    private ObservableList<Playlist> playlistsToBeViewed;


    public PlaylistModel () throws Exception {
        playlistManager = new PlaylistManager();
        playlistsToBeViewed = FXCollections.observableArrayList();
        playlistsToBeViewed.addAll(playlistManager.getAllPlaylists());
        filteredList = new FilteredList<>(playlistsToBeViewed);
    }

    public ObservableList<Playlist> getPlaylistsToBeViewed() {
        return playlistsToBeViewed;
    }

    public ObservableList<Playlist> getObservarblePlaylist() {
        return filteredList;

    }
    public void addPlaylist(Playlist newPlaylist) throws Exception {
        Playlist addedPlaylist = playlistManager.createPlaylist(String.valueOf(newPlaylist));
       playlistsToBeViewed.add(addedPlaylist);
    }

    public void createPlaylist(String playlistName) throws Exception {
        playlists.add(playlistManager.createPlaylist(playlistName));
    }
}

