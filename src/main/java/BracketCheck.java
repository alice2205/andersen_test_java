    public class BracketCheck {
        public static void main(String[] args) {
            String s = "[((())()(())]]";
            int round = 0;
            int square = 0;

            for (char c : s.toCharArray()) {
                if (c == '(') round++;
                if (c == ')') round--;
                if (c == '[') square++;
                if (c == ']') square--;

                if (round < 0 || square < 0) {
                    System.out.println("Incorrect bracket sequence.");
                    return;
                }
            }

            if (round == 0 && square == 0) {
                System.out.println("Correct bracket sequence.");
            } else {
                System.out.println("Incorrect bracket sequence.");
            }
        }
    }
