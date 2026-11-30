package dk.sea.mytunes.DAL;

import dk.sea.mytunes.BE.Playlist;
import java.util.List;

public interface IPlaylistDataAccess {

    List<Playlist> getAllPlaylists() throws Exception;

    void updatePlaylist(Playlist playlist) throws Exception;

    void deletePlaylist(Playlist playlist) throws Exception;

    Playlist createPlaylist(String playlistName);
}
