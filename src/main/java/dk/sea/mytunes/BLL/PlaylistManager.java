package dk.sea.mytunes.BLL;

import dk.sea.mytunes.BE.Playlist;
import dk.sea.mytunes.BE.Song;
import dk.sea.mytunes.DAL.IPlaylistDataAccess;
import dk.sea.mytunes.DAL.ISongDataAccess;
import dk.sea.mytunes.DAL.db.PlaylistDAO_DB;

import java.io.IOException;
import java.util.List;

public class PlaylistManager {
    private IPlaylistDataAccess playlistDAO;


    public PlaylistManager() throws IOException {
        playlistDAO = new PlaylistDAO_DB();
    }

    public Playlist createPlaylist(String name) throws Exception {
        if (name == null || name.isBlank()) {
            throw new Exception("Playlist name cannot be empty");
        }
        return playlistDAO.createPlaylist(name.trim());
    }

    public List<Song> getPlaylistSongs(Playlist playlist) throws Exception {
        return playlistDAO.getPlaylistSongs(playlist.getId());
    }
}
