package dk.sea.mytunes.DAL.db;

import dk.sea.mytunes.BE.Playlist;
import dk.sea.mytunes.DAL.IPlaylistDataAccess;

import java.util.List;

public class PlaylistDAO_DB implements IPlaylistDataAccess {


    @Override
    public List<Playlist> getAllPlaylists() throws Exception {
        return List.of();
    }

    @Override
    public Playlist addPlaylist(Playlist newPlaylist) throws Exception {
        return null;
    }

    @Override
    public void updatePlaylist(Playlist playlist) throws Exception {

    }

    @Override
    public void deletePlaylist(Playlist playlist) throws Exception {

    }

    @Override
    public Playlist createPlaylist(String playlistName) {
        return null;
    }
}

