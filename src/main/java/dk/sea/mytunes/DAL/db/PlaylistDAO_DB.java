package dk.sea.mytunes.DAL.db;

import dk.sea.mytunes.BE.Playlist;
import dk.sea.mytunes.BE.Song;
import dk.sea.mytunes.DAL.IPlaylistDataAccess;
import javafx.fxml.FXMLLoader;

import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlaylistDAO_DB implements IPlaylistDataAccess {
    private DBConnector dbConnector = new DBConnector();

    public PlaylistDAO_DB() throws IOException {
    }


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
             //   List<Playlist> playlistList = (List<Playlist>) rs.getArray("Songs");

                //

                Playlist playlist = new Playlist(id,name);
                playlists.add(playlist);
            }
        }
        return playlists;
    }

    @Override
    public void updatePlaylist(Playlist playlist) throws Exception {
        String sql = "UPDATE Playlist SET Name=? WHERE Id=?";
        try (Connection conn = dbConnector.getConnection()) {
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, playlist.getName());
            stmt.setInt(2, playlist.getId());
            stmt.executeUpdate();
        }
    }

    @Override
    public void deletePlaylist(Playlist playlist) throws Exception {
        String sql = "DELETE FROM Playlist WHERE Id = ?";

        //Connects to the DB
        try (Connection conn = dbConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            //puts the id into the ? so it knows which one to delete
            stmt.setInt(1, playlist.getId());
            stmt.executeUpdate();
        }
    }

    @Override
    public Playlist createPlaylist(String playlistName) throws Exception {
        String sql = "INSERT INTO Playlist (Name) VALUES (?)";

        //Connect to the DB
        try (Connection conn = dbConnector.getConnection();
             //Returns id of playlist
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            //Put playlist name into the DB
            stmt.setString(1, playlistName);
            stmt.executeUpdate();

            //Gets the id that was just created
            ResultSet rs = stmt.getGeneratedKeys();
            int id = 0;
            if (rs.next()) {
                id = rs.getInt(1);
            }
            Playlist addedPlaylist = new Playlist(id,playlistName);
            return addedPlaylist;
        }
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

