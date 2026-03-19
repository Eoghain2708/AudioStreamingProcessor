package main;

import java.time.LocalDateTime;
import java.util.Objects;

public abstract class AudioPlay implements Displayable {
	
	private final String playId;
	private final String userEmail;
	private final int durationSeconds;
	private final LocalDateTime playTimestamp;
	private final int rating;
	
	public AudioPlay(String playId, String userEmail, int durationSeconds, LocalDateTime playTimestamp, int rating) {
		this.playId = validPlayId(playId);
		this.userEmail = validUserEmail(userEmail);
		this.durationSeconds = validDurationSeconds(durationSeconds);
		this.playTimestamp = validPlayTimestamp(playTimestamp);
		this.rating = validRating(rating);
	}
	
	
	public String getPlayId() {
		return playId;
	}


	public String getUserEmail() {
		return userEmail;
	}


	public int getDurationSeconds() {
		return durationSeconds;
	}


	public LocalDateTime getPlayTimestamp() {
		return playTimestamp;
	}


	public int getRating() {
		return rating;
	}


	private static String validPlayId(String val) {
		char[] chars = val.toCharArray();
		if (!Character.isDigit(chars[0])) {
			throw new IllegalArgumentException();
		}
		return val;
	}
	
	private static String validUserEmail(String val) {
		if (!val.contains("@") || !val.contains(".") || (val.lastIndexOf("@") > val.lastIndexOf("."))) {
			throw new IllegalArgumentException();
		}
		
		if (Objects.requireNonNull(val).isBlank()) {
			throw new IllegalArgumentException();
		}
		
		return val;
	}
	
	private static int validDurationSeconds(int val) {
		if (!(val > 0)) { throw new IllegalArgumentException(); }
		return val;
	}
	
	private static LocalDateTime validPlayTimestamp(LocalDateTime val) {
		return Objects.requireNonNull(val);
	}
	
	private static int validRating(int val) {
		if (val < 1 || val > 5) { throw new IllegalArgumentException(); } 
		return val;
	}
	
}	
