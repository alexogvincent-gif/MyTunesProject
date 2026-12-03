package dk.sea.mytunes.BLL;

import dk.sea.mytunes.BE.Playlist;
import dk.sea.mytunes.BE.Song;
import dk.sea.mytunes.DAL.IPlaylistDataAccess;
import dk.sea.mytunes.DAL.db.PlaylistDAO_DB;
import javafx.collections.ObservableList;

import java.io.IOException;
import java.util.List;

public class PlaylistManager {
    private IPlaylistDataAccess playlistDAO;


    public PlaylistManager() throws IOException {
        playlistDAO = new PlaylistDAO_DB();
    }
    public List<Playlist> getAllPlaylists() throws Exception {
        return playlistDAO.getAllPlaylists();
    }

    public List<Playlist> searchPlaylist(List<Playlist> allPlaylist, String query) throws Exception {
        List<Playlist> findAllPlaylist = getAllPlaylists();
        List<Playlist> searchResult = searchPlaylist(findAllPlaylist, query);

        return searchResult;
    }
;
    public Playlist createPlaylist(String name) throws Exception {
        if (name == null || name.isBlank()) {
            throw new Exception("Playlist name cannot be empty");
        }
        return playlistDAO.createPlaylist(name.trim());
    }


    public List<Song> getPlaylistSongs(Playlist playlist) throws Exception {
        playlist.setSongs(playlistDAO.getPlaylistSongs(playlist.getId()));
        return playlist.getSongs();
    }

    public void addSongsToPlaylist(Playlist playlist, Song song) throws Exception {
        for (Song s : playlistDAO.getPlaylistSongs(playlist.getId())) {
            if (s.getId() == song.getId()) {
                throw new Exception("Song already in the playlist");
            }
        }
        playlistDAO.addSongsToPlaylist(playlist.getId(), song.getId());
    }

    public void removeSongFromPlaylist(Playlist playlist, Song song) {
        playlistDAO.removeSongFromPlaylist(playlist.getId(), song.getId());
    }

    public void saveOrder(Playlist playlist, List<Song> songsInOrder) throws Exception {
        playlistDAO.saveOrder(playlist.getId(), songsInOrder);
    }
    public void deletePlaylist(Playlist playlist) throws Exception {
        playlistDAO.deletePlaylist(playlist);
    }
}
