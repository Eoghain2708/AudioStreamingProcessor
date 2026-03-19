package main;

import java.time.LocalDateTime;
import java.util.Objects;

public class TrackPlay extends AudioPlay {
	public enum Genre {
		POP, ROCK, JAZZ
	}
	
	private final String trackTitle;
	private final String artist;
	private final Genre genre;

	public TrackPlay(String playId, String userEmail, int durationSeconds, LocalDateTime playTimestamp, int rating, String trackTitle, String artist, Genre genre) {
		super(playId, userEmail, durationSeconds, playTimestamp, rating);
		this.trackTitle = validTitleAndArtist(trackTitle);
		this.artist = validTitleAndArtist(artist);
		this.genre = validGenre(genre);
	}
	
	private static String validTitleAndArtist(String val) {
		if (Objects.requireNonNull(val).isBlank() || val.isEmpty() || val.length() > 50) { throw new IllegalArgumentException(); }
		return val;
	}
	
	private static Genre validGenre(Genre val) {
		return Objects.requireNonNull(val);
	}

	public String getTrackTitle() {
		return trackTitle;
	}

	public String getArtist() {
		return artist;
	}

	public Genre getGenre() {
		return genre;
	}

	@Override
	public void displayPlay() {
		
	}

	@Override
	public void playToText() {
		// TODO Auto-generated method stub
		
	}

	
	
	
	
}
