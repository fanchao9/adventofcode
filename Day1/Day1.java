
public class DialPassword {
    public static void main(String[] args) throws Exception {
        List<String> rotations = Files.readAllLines(Paths.get("rotations.txt"));

        int position = 50;
        int countAtZero = 0;

        for (String rotation : rotations) {
            if (line.trim().isEmpty()) continue;

            char direction = rotation.charAt(0);
            int steps = Integer.parseInt(rotation.substring(1));

            if (direction == 'L') {
                position = (position - steps) % 100;
            } else if (direction == 'R') {
                position = (position + steps) % 100;
            }
        }
    }
}