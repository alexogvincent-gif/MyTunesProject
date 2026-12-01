package dk.sea.mytunes.BLL;

import dk.sea.mytunes.BE.Playlist;
import dk.sea.mytunes.BE.Song;

import java.util.ArrayList;
import java.util.List;

public class PlaylistSeacher {

    public List<Playlist> playlistSearcher (List<Playlist> searchBase, String query) {
        List<Playlist> searchResult = new ArrayList<>();

        for (Playlist playlist : searchBase) {
            if(compareToName(query, playlist))
            {
                searchResult.add(playlist);
            }
        }

        return searchResult;
    }

    private boolean compareToName(String query, Playlist playlist) {
        return playlist.getName().toLowerCase().contains(query.toLowerCase());
    }




}


