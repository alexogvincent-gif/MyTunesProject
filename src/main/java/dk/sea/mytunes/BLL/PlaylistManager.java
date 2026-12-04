package dk.sea.mytunes.BLL;

import dk.sea.mytunes.BE.Playlist;
import dk.sea.mytunes.BE.Song;
import dk.sea.mytunes.DAL.IPlaylistDataAccess;
import dk.sea.mytunes.DAL.db.PlaylistDAO_DB;

import java.io.IOException;
import java.util.List;

public class PlaylistManager {
    private IPlaylistDataAccess playlistDAO;

    //Constructor
    public PlaylistManager() throws IOException {
        playlistDAO = new PlaylistDAO_DB();
    }

    public List<Playlist> getAllPlaylists() throws Exception {
        return playlistDAO.getAllPlaylists();
    }

    public Playlist createPlaylist(String name) throws Exception {
        //Checks if the name is blank
        if (name == null || name.isBlank()) {
            throw new Exception("Playlist name cannot be empty");
        }
        //returns the name of the created playlist
        return playlistDAO.createPlaylist(name.trim());
    }


    public List<Song> getPlaylistSongs(Playlist playlist) throws Exception {
        //Gets all playlist song IDs
        playlist.setSongs(playlistDAO.getPlaylistSongs(playlist.getId()));
        return playlist.getSongs();
    }

    public void addSongsToPlaylist(Playlist playlist, Song song) throws Exception {
        //For loop that checks whether the added song is already in the playlist
        for (Song s : playlistDAO.getPlaylistSongs(playlist.getId())) {
            if (s.getId() == song.getId()) {
                throw new Exception("Song already in the playlist");
            }
        }
        //Returns this method which adds the song if no exception is found
        playlistDAO.addSongsToPlaylist(playlist.getId(), song.getId());
    }

    public void removeSongFromPlaylist(Playlist playlist,Song song) throws Exception {
      //Passes this method on to the GUI layer
      playlistDAO.removeSongFromPlaylist(playlist,song);
    }

    public void saveOrder(Playlist playlist, List<Song> songsInOrder) throws Exception {
        //Passes this method on to the GUI layer
        playlistDAO.saveOrder(playlist.getId(), songsInOrder);
    }

    public void deletePlaylist(Playlist playlist) throws Exception {
        //Passes this method on to the GUI layer
        playlistDAO.deletePlaylist(playlist);
    }
}
