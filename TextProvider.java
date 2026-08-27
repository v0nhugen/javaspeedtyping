import java.util.Random;
import java.util.List;

public class TextProvider {

    private static final String[] easyTexts = {

        "The sun is bright today. I like to walk in the park and enjoy the fresh air.",
        "My dog likes to run and play with a small red ball. We have fun together.",
        "The sky is blue and the clouds are white. Birds fly above the trees.",
        "I enjoy reading books in the evening. A good story can make time pass quickly.",
        "The coffee is hot and the bread is fresh. Breakfast is a great way to start the day."
    };

    private static final String[] mediumTexts = {
        "Learning to type quickly takes patience and regular practice. Try to focus on accuracy first, because speed will naturally improve over time.",
        "Java is a popular programming language used to create desktop applications, websites, games, and many other types of software.",
        "A good programmer does not try to solve every problem at once. Instead, they break a large problem into smaller pieces that are easier to understand.",
        "The best way to improve your typing skills is to practice for a few minutes every day. Keep your hands relaxed and avoid looking at the keyboard.",
        "Technology changes quickly, but the ability to learn new skills remains valuable. Consistent practice can turn difficult tasks into familiar ones."
    };

    private static final String[] hardTexts = {

        "Developing reliable software requires patience, attention to detail, and a willingness to investigate problems that are not immediately obvious. Small mistakes can sometimes produce unexpected results.",
        "Modern applications often communicate with databases, external services, and other programs simultaneously. Developers must carefully consider performance, security, and reliability when designing these systems.",
        "When a program behaves unexpectedly, experienced developers rarely guess randomly. They examine the available information, reproduce the problem, identify possible causes, and test each hypothesis systematically.",
        "Object-oriented programming encourages developers to organize complicated systems into smaller components with clearly defined responsibilities. This approach can make large applications easier to maintain, test, and expand.",
        "In 2026, software development continues to evolve rapidly as artificial intelligence, cloud computing, automation, and distributed systems become increasingly common. Developers who understand fundamental concepts can adapt more easily to new technologies.",
        "Writing efficient code is not always about making a program as short as possible; instead, the goal is to create code that is understandable, maintainable, and efficient enough for its intended purpose."
        
    };

    private static final Random random = new Random();

    public static String getRandomText(difficultyText) {
        
        int index = random.nextInt(difficultyText.length);
        return TEXTS[index];

    }

}