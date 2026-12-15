import java.util.Scanner;

public class Quiz
{
    public static void main(String[] args)
    {
        String[] questions = {
            "1. Who made Hamilton?\n   A. Lin-Manuel Miranda\n   B. Stephen Sondheim\n   C. Walt Disney",
            "2. Who created The Guy Who Didn't Like Musicals?\n   A. Team Starkid\n   B. Richard Rodgers\n   C. Alan Menken",
            "3. What is not an instrument in percussion?\n   A. Glockenspiel\n   B. Marimba\n   C. Oboe",
            "4. What musical does the song I'm Alive come from?\n   A. Waitress\n   B. Next to Normal\n   C. The Book of Mormon",
            "5. What does the musical term forte mean?\n   A. Soft\n   B. Loud\n   C. Fast",
            "6. What is the longest-running musical in West End history?\n   A. Les Miserables\n   B. Heathers\n   C. SIX",
            "7. What is the name of the plant in Little Shop of Horrors?\n   A. Audrey II\n   B. Frankie II\n   C. Aubrey II",
            "8. What is the term for a gradual increase in volume?\n   A. Crescendo\n   B. Staccato\n   C. Ritardando",
            "9. Who was the actor that originated Elphaba?\n   A. Idina Menzel\n   B. Cynthia Erivo\n   C. Kristen Chenoweth",
            "10. What musical is Whizzer from?\n   A. Falsettos\n   B. Come From Away\n   C. Into the Woods"
        };

        char[] answers = {'A', 'A', 'C', 'B', 'B', 'A', 'A', 'A', 'A', 'A'};

        Scanner input = new Scanner(System.in);
        int correct = 0;
        int incorrect = 0;

        System.out.println("Music and Theatre Quiz");
        System.out.println("Answer each question with A, B, or C.");
        System.out.println();

        for (int i = 0; i < questions.length; i++)
        {
            System.out.println(questions[i]);
            char response = getValidAnswer(input);

            if (response == answers[i])
            {
                System.out.println("Correct!");
                correct++;
            }
            else
            {
                System.out.println("The correct answer is " + answers[i]);
                incorrect++;
            }
            System.out.println();
        }

        System.out.println("Number correct: " + correct);
        System.out.println("Number incorrect: " + incorrect);

        input.close();
    }

    public static char getValidAnswer(Scanner input)
    {
        String response = "";
        boolean valid = false;

        while (!valid)
        {
            System.out.print("Your answer (A, B, or C): ");
            response = input.nextLine().trim().toUpperCase();
            if (response.equals("A") || response.equals("B") || response.equals("C"))
            {
                valid = true;
            }
            else
            {
                System.out.println("Invalid entry. Please enter A, B, or C.");
            }
        }

        return response.charAt(0);
    }
}