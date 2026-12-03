package dk.sea.mytunes.GUI.Model;

import dk.sea.mytunes.BE.Playlist;
import dk.sea.mytunes.BE.Song;
import dk.sea.mytunes.BLL.PlaylistManager;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class PlaylistModel {
    private PlaylistManager playlistManager;
    private PlaylistModel playlistModel;
    private ObservableList<Playlist> playlistsToBeViewed;
    private ObservableList<Song> playlistSongs;


    public PlaylistModel () throws Exception {
        playlistManager = new PlaylistManager();

        playlistsToBeViewed = FXCollections.observableArrayList();

        playlistsToBeViewed.addAll(playlistManager.getAllPlaylists());

        playlistSongs = FXCollections.observableArrayList();
    }

    public ObservableList<Playlist> getPlaylistsToBeViewed() {
        return playlistsToBeViewed;
    }

    public ObservableList<Song> getPlaylistSongs() {
        return playlistSongs;
    }

    public void showSongsInPlaylist(Playlist playlist) throws Exception {
        playlistSongs.clear();
        if(playlist != null){
            playlistSongs.setAll(playlistManager.getPlaylistSongs(playlist));
        }

    }

    public void addPlaylist(Playlist newPlaylist) throws Exception {
        Playlist addedPlaylist = playlistManager.createPlaylist(String.valueOf(newPlaylist));
        playlistsToBeViewed.add(addedPlaylist);
    }

    public void loadPlaylist(Playlist playlist) throws Exception {
        playlistSongs.setAll(playlistSongs);
    }

    public void removeSongFromPlaylist(Playlist playlist, Song song) {
        playlistManager.removeSongFromPlaylist(playlist, song);
        playlistSongs.remove(playlist);
    }


    public void addSongToPlaylist(Playlist playlist, Song song) throws Exception {
        playlistManager.addSongsToPlaylist(playlist, song);
        playlistSongs.add(song);
    }

    public int moveSong(Playlist playlist, int index, int direction) throws Exception {
        int newIndex = index + direction;
        if (newIndex < 0 || newIndex >= playlistSongs.size()) {
            return index;
        }

        Song moving = playlistSongs.get(index);
        Song other = playlistSongs.get(newIndex);
        playlistSongs.set(index, other);
        playlistSongs.set(newIndex, moving);

        playlistManager.saveOrder(playlist, playlistSongs);
        return (newIndex);
    }

    public void deletePlaylist(Playlist playlist) throws Exception {
        playlistManager.deletePlaylist(playlist);
        playlistsToBeViewed.remove(playlist);
        playlistSongs.clear();
    }
}

