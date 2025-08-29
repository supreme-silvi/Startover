package Part6;

public class P27_MusicDownloader {
    // Create a public class called MusicDownloader, and create the following private variables:
    private String songName;
    private String artistName;
    private String album;
    private String fileLink;
    private int releaseYear;

    // Add a constructor method to populate the date for every variable.
    public P27_MusicDownloader(String songName, String artistName, String album, String fileLink, int releaseYear) {
        this.songName = songName;
        this.artistName = artistName;
        this.album = album;
        this.fileLink = fileLink;
        this.releaseYear = releaseYear;
    }

    // Create a public method called showFileLink(String songName)
    // that returns the link of a provided song title in the following format:
    public void showFileLink(String songName){
        if (this.songName.equalsIgnoreCase(songName)) {
            System.out.println("Link for " + songName + " is: " + fileLink);
        } else {
            System.out.println("Song not found.");
        }
    }

    public static void main(String[] args) {
     P27_MusicDownloader song = new P27_MusicDownloader(
             "Pink Pony Club",
             "Chappell Roan",
             "Midwest Princess",
             "https://www.spotify.com/pink-pony-club.mp3",
             2023
     );

     song.showFileLink("Pink Pony Club");
    }
}
