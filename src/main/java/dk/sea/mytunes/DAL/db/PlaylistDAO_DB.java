package dk.sea.mytunes.DAL.db;

import dk.sea.mytunes.BE.Playlist;
import dk.sea.mytunes.BE.Song;
import dk.sea.mytunes.DAL.IPlaylistDataAccess;

import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlaylistDAO_DB implements IPlaylistDataAccess {
    //creates a connection through the DBConnector
    private DBConnector dbConnector = new DBConnector();

    //Constructor
    public PlaylistDAO_DB() throws IOException {
    }

    @Override
    public List<Playlist> getAllPlaylists() throws Exception {
        List<Playlist> playlists = new ArrayList<>();

        //Try-with-resources
        try (Connection conn = dbConnector.getConnection()) {
            Statement stmt = conn.createStatement();

            String sql = "SELECT * FROM Playlist";

            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                //Gets all IDs of all playlists
                int id = rs.getInt("Id");
                //Gets all Names of all playlists
                String name = rs.getString("Name");


                Playlist playlist = new Playlist(id, name);
                playlists.add(playlist);
            }
        }
        return playlists;
    }

    //Try-with-resources
    @Override
    public void updatePlaylist(Playlist playlist) throws Exception {
        //sql string and connecting to DB
        String sql = "UPDATE Playlist SET Name=? WHERE Id=?";
        try (Connection conn = dbConnector.getConnection()) {
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, playlist.getName());
            stmt.setInt(2, playlist.getId());
            stmt.executeUpdate();
        }
    }

    //try-with-resources
    @Override
    public void deletePlaylist(Playlist playlist) throws Exception {
    //DB connection, also sets autocommit to false meaning no permanent changes until .commit() or .rollback() is used
        try(Connection conn = dbConnector.getConnection() ) {
            conn.setAutoCommit(false);
            try {
                //First statement
                    String sql = "DELETE FROM SongsInPlaylist WHERE PlaylistId = ?";
                    try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                    stmt.setInt(1, playlist.getId());
                    stmt.executeUpdate();
                    }
                //Second statement
                String sql2 = "DELETE FROM Playlist WHERE Id = ?";
                    try (PreparedStatement stmt = conn.prepareStatement(sql2)) {
                    stmt.setInt(1, playlist.getId());
                    stmt.executeUpdate();
                    }
                //Commits to the DB
                conn.commit();
                }
            catch (Exception e) {
                //Rolls back if there is an exception
                    conn.rollback();
                    throw e;
                }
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
            //Creates the new playlist and returns it
            Playlist addedPlaylist = new Playlist(id,playlistName);
            return addedPlaylist;
        }
    }


    @Override
    public List<Song> getPlaylistSongs(int playlistId) throws Exception {
        List<Song> songs = new ArrayList<>();
        String sql = """
                SELECT * FROM Song s
                INNER JOIN SongsInPlaylist p ON s.Id = p.SongId
                
                WHERE PlaylistId = ?
                
                ORDER BY SortOrder
                """;
        //Connect to DB
        try (Connection conn = dbConnector.getConnection()) {
           PreparedStatement stmt = conn.prepareStatement(sql);

           stmt.setInt(1,playlistId);
           try(ResultSet rs = stmt.executeQuery()) {


               while (rs.next()) {
                   //Gets song information
                   int id = rs.getInt("Id");
                   String title = rs.getString("Title");
                   String artist = rs.getString("Artist");
                   String category = rs.getString("Category");
                   int length = rs.getInt("Length");
                   String filePath = rs.getString("filePath");

                   //Creates song and adds it to the list
                   Song song = new Song(id, title, artist, category, length, filePath);
                   songs.add(song);
               }
           }
        }

        return songs;
    }

    @Override
    public void addSongsToPlaylist(int playlistId, int songId) throws Exception {
        //sql string and DB connection
        String sql = "INSERT INTO SongsInPlaylist (PlaylistId,SongId, SortOrder) VALUES ( ?, ?, ?)";
        try (Connection conn = dbConnector.getConnection()) {
            PreparedStatement stmt = conn.prepareStatement(sql);

            //Sets values in the sql string to these
            stmt.setInt(1, playlistId);
            stmt.setInt(2, songId);
            stmt.setInt(3, getNextPosition(playlistId));

            stmt.executeUpdate();
        }


    }

    private int getNextPosition(int playlistId) throws Exception {
        //sql string and DB connection
        String sql = "SELECT MAX(SortOrder) FROM SongsInPlaylist WHERE PlaylistId = ?";
        try (Connection conn = dbConnector.getConnection()) {
            PreparedStatement stmt = conn.prepareStatement(sql);

            //inserts a value into the sql string
            stmt.setInt(1, playlistId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                //finds the max sort order
                return rs.getInt(1) + 1;
            }
        }
        return 0;
    }
    //Try-with-resources
    @Override
    public void removeSongFromPlaylist(Playlist playlist, Song song) {
        //DB connection, autocommit turned off
        try (Connection connPlaylist = dbConnector.getConnection()) {
            connPlaylist.setAutoCommit(false);
            try {
                //sql string that removes a song from a certain playlist
                String sqlRemove = "DELETE FROM SongsInPlaylist WHERE SongId = ? AND PlaylistId = ?";
                try (PreparedStatement stmt = connPlaylist.prepareStatement(sqlRemove)) {
                    //Replaces the ? with the given information
                    stmt.setInt(1, song.getId());
                    stmt.setInt(2, playlist.getId());
                    stmt.executeUpdate();
                }
                //commits
                connPlaylist.commit();
            } catch (Exception e) {
                //Rolls back if there's an exception
                connPlaylist.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void saveOrder(int playlistId, List<Song> songsInOrder) throws Exception {
        String sql = "UPDATE SongsInPlaylist SET SortOrder = ? WHERE PlaylistId = ? AND SongId = ?";

        try (Connection conn = dbConnector.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            int position = 1;
            for (Song song : songsInOrder) {
                stmt.setInt(1, position);
                stmt.setInt(2, playlistId);
                stmt.setInt(3, song.getId());
                stmt.addBatch();
                position++;
            }
            stmt.executeBatch();
        }
    }
}

