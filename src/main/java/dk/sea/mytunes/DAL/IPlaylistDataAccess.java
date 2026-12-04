package dk.sea.mytunes.DAL;

import dk.sea.mytunes.BE.Playlist;
import dk.sea.mytunes.BE.Song;

import java.util.List;

public interface IPlaylistDataAccess {

    //CRUD, getter, and saveOrder methods
    List<Playlist> getAllPlaylists() throws Exception;

    void updatePlaylist(Playlist playlist) throws Exception;

    void deletePlaylist(Playlist playlist) throws Exception;

    Playlist createPlaylist(String playlistName) throws Exception;

    List<Song> getPlaylistSongs(int playlistId) throws Exception;

    void addSongsToPlaylist(int playlistId, int songId)throws Exception;

    void removeSongFromPlaylist(Playlist playlist, Song song);

    void saveOrder(int playlistId, List<Song> songsInOrder) throws Exception;
}
