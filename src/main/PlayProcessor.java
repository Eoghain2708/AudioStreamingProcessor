package main;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

public class PlayProcessor {
	
	public static LinkedList<TrackPlay> processTrackPlays(String fileName) {
		List<TrackPlay> list = new LinkedList<>();
		int attempted = 0;
		int successful = 0;
		try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
			String line;
			br.readLine(); // skip headers
			while ((line = br.readLine()) != null) {
				try {
					attempted++;
					
					// split up line into array 
					String[] fields = line.split(",");
					String playId = fields[0].strip();
					String userEmail = fields[1].strip();
					String trackTitle = fields[2].strip();
					String artist = fields[3].strip();
					String tempDurationSeconds = fields[4].strip();
					String tempGenre = fields[5].strip();
					String timeStamp = fields[6].strip();
					String tempRating = fields[7].strip();
					
					// parse
					int durationSeconds = Integer.parseInt(tempDurationSeconds);
					TrackPlay.Genre genre = Enum.valueOf(TrackPlay.Genre.class, tempGenre.toUpperCase());
					LocalDateTime playTimestamp = LocalDateTime.parse(timeStamp);
					int rating = Integer.parseInt(tempRating);
					
					var t = new TrackPlay(playId, userEmail, durationSeconds, playTimestamp, rating, trackTitle, artist, genre);
					
					if (list.add(t)) { successful++; System.out.println("Line read successfully.");}
					else { System.out.println("Line not read successfully."); }
					delay(500);
					
				} catch (IllegalArgumentException | DateTimeParseException | NullPointerException e) {
					System.out.println("Error creating Track from this data.");
				}
			}
		} catch (IOException e) {
			System.err.println("Error writing to file " + fileName);
		}
		System.out.println("Lines attempted: " + attempted);
		System.out.println("Lines read successfully: " + successful);
		return new LinkedList<>(list);
	}
	
	public static void playList(List<TrackPlay> list) {
		for (var a : list) {
			PlayProcessor.playTrack(a);
		}
	}
	
	// Enum.valueOf(Category.class, cardValues[3].toUpperCase())
	
	public static void playTrack(TrackPlay t) {
		System.out.println("Playing: " + t.getTrackTitle());
	}
	
	public static List<String> uniqueUsers(List<? extends AudioPlay> list) {
		List<String> res = list.stream().map(AudioPlay::getUserEmail).distinct().toList();
		return res;
	}
	
	public static Map<String, Integer> playsPerGenre(List<TrackPlay> list) {
		Map<String, Integer> map = new HashMap<>();
		for (var g : TrackPlay.Genre.values()) {
			map.put(g.toString(), 0);
		}
		
		for (var t : list) {
			map.put(t.getGenre().toString(), map.get(t.getGenre().toString()) + 1);
		}
		return map;
	}
	
	public static Map<String, Integer> playsPerUser(List<TrackPlay> list) {
		Map<String, Integer> map = new HashMap<>();
		for (var user : new TreeSet<>(list)) {
			map.put(user.getUserEmail(), 0);
		}
		
		for (var user : list) {
			map.put(user.getUserEmail(), map.get(user.getUserEmail() + 1));
		}
		return map;
	}
	
	public List<TrackPlay> listTopRatedTracks(List<TrackPlay> list) {
		list.sort(Comparator.comparingInt(t -> t.getRating()));
		Collections.reverse(list);
		return list.stream().distinct().toList();
	}
	
	public List<TrackPlay> listLongestDown(List<TrackPlay> list) {
		var res = list.stream()
				.sorted(Comparator.comparingInt(t -> t.getDurationSeconds()))
				.distinct()
				.toList();
		
		return res.reversed();
	}
	
	public List<TrackPlay> listLongerThan300s(List<TrackPlay> list) {
		return list.stream()
				.filter(t -> t.getDurationSeconds() > 300)
				.distinct()
				.toList();
	}
	
	
	/**
	 * Helper method to Thread.sleep() so as to avoid multiple try catches
	 * @param ms
	 */
	private static void delay(int ms) {
		try { 
			Thread.sleep(ms);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}

}
