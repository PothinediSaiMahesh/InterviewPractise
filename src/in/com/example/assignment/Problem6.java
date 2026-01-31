package in.com.example.assignment;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public class Problem6 {

	public static void main(String[] args) {
		String s = "Mahesh Pothineedi channel, hello I Sai to Hello am welcome hello";

        Map<String, Long> wordCount = Arrays.stream(
                    s.toLowerCase()                       // ignore case
                     .replaceAll("[^a-z\\s]", "")          // remove punctuation (keep only letters and spaces)
                     .split("\\s+"))                       // split by spaces
                .collect(Collectors.groupingBy(
                        word -> word, Collectors.counting() // count each word
                ));

        // Print output in clean format
        wordCount.forEach((word, count) -> 
            System.out.println(word + " -> " + count + (count > 1 ? " times" : " time")));
    }
}