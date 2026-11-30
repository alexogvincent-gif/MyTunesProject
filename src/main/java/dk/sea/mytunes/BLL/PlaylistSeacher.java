package dk.sea.mytunes.BLL;

import dk.sea.mytunes.BE.Playlist;
import dk.sea.mytunes.BE.Song;

import java.util.ArrayList;
import java.util.List;

public class PlaylistSeacher {

    public List<Playlist> playlistSearcher (List<Playlist> searchBase, String query) {
        List<Playlist> searchResult = new ArrayList<>();

        for (Playlist playlist : searchBase) {
            if(compareToName(query, playlist) || compareToPlaylist(query, playlist))
            {
                searchResult.add(playlist);
            }
        }

        return searchResult;
    }

    private boolean compareToName(String query, Playlist song) {
        return song.getName().toLowerCase().contains(query.toLowerCase());
    }

    private boolean compareToPlaylist(String query, Playlist song) {
        return song.getPlaylist().contains(query.toLowerCase());
    }


}


