package dk.sea.mytunes.DAL;

import dk.sea.mytunes.BE.Playlist;
import dk.sea.mytunes.BE.Song;

import java.util.List;

public interface IPlaylistDataAccess {

    List<Playlist> getAllPlaylists() throws Exception;

    Playlist addPlaylist(Playlist newPlaylist) throws Exception;

    void updatePlaylist(Playlist playlist) throws Exception;

    void deletePlaylist(Playlist playlist) throws Exception;

    Playlist createPlaylist(String playlistName);

    List<Song> getPlaylistSongs(int playlistId) throws Exception;

    void addSongsToPlaylist(int id, int id1);

    void removeSongFromPlaylist(int id, int id1);
}
