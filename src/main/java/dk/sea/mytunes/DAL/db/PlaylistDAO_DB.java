package dk.sea.mytunes.DAL.db;

import dk.sea.mytunes.BE.Playlist;
import dk.sea.mytunes.BE.Song;
import dk.sea.mytunes.DAL.IPlaylistDataAccess;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.Statement;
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

