package dk.sea.mytunes.DAL.db;

import dk.sea.mytunes.BE.Playlist;
import dk.sea.mytunes.BE.Song;
import dk.sea.mytunes.DAL.IPlaylistDataAccess;
import javafx.fxml.FXMLLoader;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlaylistDAO_DB implements IPlaylistDataAccess {
    private DBConnector dbConnector;

    @Override
    public List<Playlist> getAllPlaylists() throws Exception {
        List<Playlist> playlists = new ArrayList<>();


        try (Connection conn = dbConnector.getConnection()) {
            Statement stmt = conn.createStatement();

            String sql = "SELECT * FROM Playlist";

            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {

                int id = rs.getInt("Id");
                String name = rs.getString("Name");
                List<Playlist> playlistList = (List<Playlist>) rs.getArray("Songs");

                Playlist playlist = new Playlist(id,name, playlistList);
            }
        }
        return playlists;
    }

    @Override
    public void updatePlaylist(Playlist playlist) throws Exception {

    }

    @Override
    public void deletePlaylist(Playlist playlist) throws Exception {
        String sql = "DELETE FROM Playlist WHERE Id = ?";

        try (Connection conn = dbConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, playlist.getId());
            stmt.executeUpdate();
        }
    }

    @Override
    public Playlist createPlaylist(String playlistName) {
        return null;
    }


    @Override
    public List<Song> getPlaylistSongs(int playlistId) throws Exception {
        return List.of();
    }

    @Override
    public void addSongsToPlaylist(int id, int id1) {

    }

    @Override
    public void removeSongFromPlaylist(int id, int id1) {

    }
}

