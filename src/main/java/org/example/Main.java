package org.example;
import java.io.*;

public class Main {

    public static void main(String[] args) {
        String input_file = "studentsGroup6.txt";
        String output_file = "studentsENwith5.txt";
        String target_score = "5";
        try (
                BufferedReader bufferedReader = new BufferedReader(new FileReader(input_file));
                BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(output_file))
        )
        {
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                String trimmedLine = line.trim();
                if (trimmedLine.isEmpty()) continue;
                String[] words = trimmedLine.split("\\s");
                if (words.length >= 3) {
                    String surname = words[0].trim();
                    String name = words[1].trim();
                    String score = words[2].trim();
                    if (score.equals("5")) {
                        System.out.println("Surname : " + surname + " name: " + name + " score " + score);
                        bufferedWriter.write(surname + " " + name + " " + score + "\n");
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error IO");
        }
    }
}