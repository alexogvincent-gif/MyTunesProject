package dk.sea.mytunes.DAL.db;

import dk.sea.mytunes.BE.Song;
import dk.sea.mytunes.DAL.ISongDataAccess;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import java.sql.Connection;
import java.io.IOException;


public class SongDAO_DB implements ISongDataAccess {

    private DBConnector dbConnector = new DBConnector();

    public SongDAO_DB() throws IOException {
    }

    @Override
    public List<Song> getAllSongs() throws Exception {
        //Get the List<Song>, and define it as song
        List<Song> songs = new ArrayList<>();

        //Defining Connecntion and Statement so that it may be called later in the method
        try (Connection conn = dbConnector.getConnection()) {
            Statement stmt = conn.createStatement();
            //Create a sql String where we are Selecting all from the song table in the databse
            String sql = "SELECT * FROM Song";

            //Define ResultSet as rs, and make it execute sql when the stmt is executed
            ResultSet rs = stmt.executeQuery(sql);


              //When we insert a new song into the ResultSet, we assert the different columns with a value
            while (rs.next()) {

                int id = rs.getInt("Id");
                String title = rs.getString("Title");
                String artist = rs.getString("Artist");
                String category = rs.getString("Category");
                int length = rs.getInt("Length");
                String filePath = rs.getString("filePath");
                // We take the values that have been defined, and input them in their parameter, and create a new song
                Song song = new Song(id, title, artist, category, length, filePath);  // 2. lav sangen
                songs.add(song);
            }
        }
        //Returns the songs that have been created
        return songs;
    }

    @Override
    public Song addSong(Song song) throws Exception {
        /**
         * Sql statement where ww want to insert something into the Song table in the DB, where we specify what information it must contain, and that the values currently are unknown
         */
        String sql = "INSERT INTO Song (title, artist, category, length, filePath) VALUES (?,?,?,?,?)";

        /**
         * Same as before, define Connection to conn and PreparedStatement to stmt. stmt then returns the genereted keyfor the key, so has its own key(id)
         */

        try (Connection conn = dbConnector.getConnection()) {
            PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        //It sets the String input, from each column
            stmt.setString(1, song.getTitle());
            stmt.setString(2, song.getArtist());
            stmt.setString(3, song.getCategory());
            stmt.setInt(4, song.getLength());
            stmt.setString(5, song.getFilePath());

            stmt.executeUpdate();

            /**
             * We fetch the generatedKeys, we define id as 0, we ask the program, if there is a next id, we say that we want to fetch new id, and insert it into column 1
             */
            ResultSet rs = stmt.getGeneratedKeys();
            int id = 0;
            if (rs.next()) {
                id = rs.getInt(1);
            }
            //We add the song with the parameters that was definered earlier
            Song addedSong = new Song(id, song.getTitle(), song.getArtist(), song.getCategory(), song.getLength(), song.getFilePath());
            //Return the added song
            return addedSong;
        }
    }

    @Override
    public void updateSong(Song song) throws Exception {

        //Just like before, we create a sql statement where we want to set the variables to something new
        String sql = "UPDATE Song SET Title = ?, Artist = ?, Category = ?, length = ?, Filepath = ? WHERE id = ?";

        try (Connection conn = dbConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            // We set the string and int to the variable
            stmt.setString(1, song.getTitle());
            stmt.setString(2, song.getArtist());
            stmt.setString(3, song.getCategory());
            stmt.setInt(4, song.getLength());
            stmt.setString(5, song.getFilePath());
            stmt.setInt(6, song.getId());
            stmt.executeUpdate();
        }
    }

    @Override
    public void deleteSong(Song song) throws Exception {
        /**
         * We first create 2 sql statements
         * First we delete the song from the Song DB
         * Second we delete the song from the SongsInPlaylist
         */
        String sql2 = "DELETE FROM Song WHERE id = ?";
        String sql = "DELETE FROM SongsInPlaylist WHERE SongId = ?";

        //First removes the song from the playlist
        try(Connection conn2 = dbConnector.getConnection();
        PreparedStatement stmt2 = conn2.prepareStatement(sql)){
            //Gets the song ID and updates the playlist
            stmt2.setInt(1,song.getId());
            stmt2.executeUpdate();

        }
        //Gets the song ID but this time from the Song DB and delets it
        try (Connection conn = dbConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql2)){

            stmt.setInt(1, song.getId());
            stmt.executeUpdate();
        }



    }
}

