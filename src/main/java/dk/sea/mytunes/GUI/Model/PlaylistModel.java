package dk.sea.mytunes.GUI.Model;

import dk.sea.mytunes.BE.Playlist;
import dk.sea.mytunes.BE.Song;
import dk.sea.mytunes.BLL.PlaylistManager;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class PlaylistModel {
    private PlaylistManager playlistManager;
    private PlaylistModel playlistModel;
    private ObservableList<Playlist> playlists = FXCollections.observableArrayList();
    private ObservableList<Song> playlistSongs = FXCollections.observableArrayList();

    public PlaylistModel (PlaylistManager playlistManager) throws Exception {
        this.playlistManager = playlistManager;
        playlists.addAll(playlistManager.getAllPlaylists());
    }

    public ObservableList<Playlist> getPlaylists() {
        return playlists;
    }

    public ObservableList<Song> getPlaylistSongs() {
        return playlistSongs;
    }

    public void createPlaylist(String playlistName) throws Exception {
        Playlist createdPlaylist = playlistManager.createPlaylist(playlistName);
        playlists.add(createdPlaylist);
    }

    public void loadPlaylist(Playlist playlist) throws Exception {
        playlistSongs.setAll(playlistManager.getPlaylistSongs(playlist));
    }

    public void addSongsToPlaylist(Playlist playlist, Song song) throws Exception {
        playlistManager.addSongsToPlaylist(playlist, song);
        playlistSongs.add(song);
    }

    public void removeSongFromPlaylist(Playlist playlist, Song song) {
        playlistManager.removeSongFromPlaylist(playlist, song);
        playlistSongs.remove(song);
    }


    public void addSongToPlaylist(Playlist playlist, Song song) throws Exception {
        playlistManager.addSongsToPlaylist(playlist, song);
        playlistSongs.add(song);
    }
}

