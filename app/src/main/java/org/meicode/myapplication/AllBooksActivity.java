package org.meicode.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import android.widget.Toast;

import java.util.ArrayList;

public class AllBooksActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    BookAdapter adapter;
    ArrayList<Book> books;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_all_books);

        recyclerView = findViewById(R.id.allBooksRec);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        books = new ArrayList<>();
        books.add(new Book(1, "The Alchemist", "Paulo Coelho", 210, R.drawable.the_alchemist, 0,"An Andalusian shepherd boy named Santiago dreams of a treasure while in a ruined church. He consults a Gitano fortune-teller about the meaning of the recurring dream. The woman interprets it as a prophecy, telling the boy that he will discover a treasure at the Egyptian pyramids.\n" +
                "\n" +
                "After Santiago sets out, he meets Melchizedek, the king of Salem, who tells him to sell his sheep so as to travel to Egypt and accomplish his \"Personal Legend\". Early on his arrival in Africa, a man who claims to be able to take Santiago to the pyramids instead robs him of the money he had made from his flock. Santiago then has to work for a crystal merchant to earn enough to continue his journey.\n" +
                "\n" +
                "Along the way, the boy meets an Englishman who has come in search of an alchemist who can turn any metal to gold, and continues his travels with his new companion. When they reach an oasis, Santiago meets and falls in love with an Arabian girl named Fatima, to whom he proposes marriage. She promises to marry him only after he completes his journey. Frustrated at first, he later learns that true love will not stop nor must one sacrifice one's destiny to it, since to do so robs it of truth.\n" +
                "\n" +
                "\n" +
                "The Giza pyramid complex\n" +
                "The boy then encounters the wise alchemist, who teaches him to realise his true self. Together, they risk a journey through the territory of warring tribes, where Santiago is forced to demonstrate his oneness with the \"Soul of the World\" by turning himself into a dust storm before he is allowed to proceed.\n" +
                "\n" +
                "When he reaches the pyramids and begins digging, he is robbed by thieves, who ask him what he is digging for; he replies that a dream has led him to buried treasure. The thieves scoff, and the leader remarks about a dream he once had about treasure under a tree at a ruined church. Santiago realises that the treasure he sought was where he had had his original dream all along. After finding the treasure back at the ruined church, he decides to go back to Fatima, who awaits him."));
        books.add(new Book(2, "Atomic Habits", "James Clear", 280, R.drawable.atomic_habits, 0,"In Atomic Habits, James Clear gives readers advice on breaking any habit which negatively affects them—such as procrastinating or succumbing to an addiction—as well as replacing it with a positive habit, such as working efficiently or abstaining from an addiction. He claims that if the reader often displays negative habitual behavior, it is not caused by \"you\"—in that \"you\" specifically are inherently predisposed to perpetuating the habit, as the reader may believe—but rather by \"your system\": the reader's network of previously self-imposed mental barriers which now prevent the personal growth they need to break the habit. Clear writes that this \"system\" can also prevent the reader from naturally displaying positive habitual behavior, but says that they can break their system down over time.\n" +
                "\n" +
                "Clear says that all habits are made of a \"cue, craving, response, and reward”, which he exemplifies with people needing light to see: a person receives a \"cue\" that they need light to see inside of a room, they \"crave\" better vision and thus turn on a light in the room, they feel the \"response\" of better vision, and get the \"reward\" of seeing clearly.[5]\n" +
                "\n" +
                "The book's \"ethos\" is that a reader's \"lack of willpower\" towards displaying positive habits is best fought with \"getting 1% better each day\": if they make a routine of displaying \"atomic habits\", positive habits which require little exertion, they builds up their ability to display larger ones which, otherwise, they would not have enough willpower to do routinely.Clear says that \"designing the right environment to build habits\" is necessary for this; the reader should focus on the \"deepest layer of behavior change\"—changing their identity—which he simplifies by saying, \"the goal isn’t to run a marathon, it’s to become a runner.” For this task, the reader should engage in self-actualization, finding out \"who [they] want to be\" and proving their new identity to themselves by solving the tasks required to become that person.\n" +
                "\n" +
                "Similar to other self-help books, but with his own terminology, Clear recommends \"stacking\", or starting a task immediately after finishing another; and then \"temptation bundling\", giving yourself a small reward for doing the \"stacked\" habits. He notes that positive habits come more naturally to some people than others; as an example, he says that people with higher oxytocin levels are more likely to be \"high in agreeableness\", so they \"might be inclined to build habits like writing thank-you notes.\""));
        books.add(new Book(3, "Rich Dad Poor Dad", "Robert Kiyosaki", 195, R.drawable.rich_dad_poor_dad, 0,"The story begins with the author as a young boy, observing the contrasting financial mindsets and behaviors of his own father, the \"poor dad,\" and a friend's father, the \"rich dad.\" The poor dad held a high position in education and emphasized the importance of academic success, job security, and living within one's means. The rich dad, a successful entrepreneur, believed in building assets, investing wisely, and acquiring financial knowledge. It describes how the rich dad teaches the author and his friend finance through practical lessons.\n" +
                "\n" +
                "Throughout the book, Kiyosaki shares anecdotes and conversations that he had with the rich dad, who guided him on various aspects of money, wealth creation, and financial independence. He learns valuable lessons about the difference between assets and liabilities, the power of financial education, and the importance of taking calculated risks. Kiyosaki emphasizes the significance of acquiring assets that generate income, such as real estate and businesses, as opposed to liabilities that drain money, such as excessive consumer debt and unnecessary expenses. He introduces concepts like the cash flow quadrant, which categorizes individuals as employees, self-employed, business owners, or investors, highlighting the advantages and disadvantages of each quadrant.\n" +
                "\n" +
                "The book also delves into the mindset and beliefs around money, discussing the importance of developing a positive relationship with wealth and overcoming limiting beliefs. Kiyosaki stresses the need for financial literacy and encourages readers to take control of their financial destinies by seeking out opportunities, learning from mistakes, and continuously educating themselves about money."));
        books.add(new Book(4, "The Subtle Art", "Mark Manson", 220, R.drawable.the_subtle_art, 0,"The Subtle Art of Not Giving a Fuck argues that individuals should seek to find meaning through what they find to be important and only engage in values that they can control. Values (such as popularity) that are not under a person's control are, according to the book, 'bad values'. Furthermore, individuals should strive to replace these uncontrollable values with things they have the capability to change, such as punctuality, honesty, or kindness. Manson further cautions against claiming certainty about knowledge that is out of one's grasp, especially in the case of attempting to leave a legacy. Meaning can be found, Manson claims, when one seeks to create joy in the moment for one's self and those around one, as opposed to being concerned with building a body of work as a legacy."));
        books.add(new Book(5, "Deep Work", "Cal Newport", 250, R.drawable.deep_work, 0," Cal Newport reveals the extraordinary power of focused, distraction-free concentration in an age increasingly dominated by interruptions. He argues that mastering the art of deep work—a skill that enables individuals to tackle complex tasks and produce exceptional results—can set you apart in today's competitive economy. Divided into two insightful parts, Newport not only elucidates the profound benefits of cultivating a deep work ethic across various professions, but he also provides a practical framework through four essential \"rules\" to help readers develop this invaluable skill. Blending cultural criticism with actionable strategies, Newport shares compelling stories—from Carl Jung's unique methods to a tech entrepreneur's quest for distraction-free creativity—encouraging readers to reconsider their habits and embrace a more focused approach to productivity. Ultimately, *Deep Work* serves as a vital resource for anyone longing to thrive amidst the chaos of modern life."));
        books.add(new Book(6, "1984", "George Orwell", 328, R.drawable.book_1984, 0,"1984 is a dystopian novel set in a totalitarian society ruled by the Party, led by the omnipresent Big Brother. The story follows Winston Smith, a low-ranking member of the Party who works at the Ministry of Truth, rewriting historical records to fit the Party’s propaganda.\n" +
                "\n" +
                "Winston secretly hates the oppressive regime and dreams of rebellion. He begins a forbidden love affair with Julia, and they attempt to resist the Party’s control. However, the Party monitors everyone through constant surveillance, manipulates truth, and enforces loyalty through fear and torture.\n" +
                "\n" +
                "Eventually, Winston and Julia are caught by the Thought Police. Winston is brutally tortured until he betrays Julia and is forced to fully accept the Party’s ideology. By the end, his spirit is broken, showing the terrifying power of totalitarian control."));
        books.add(new Book(7, "To Kill a Mockingbird", "Harper Lee", 281, R.drawable.to_kill_a_mockingbird, 0,"To Kill a Mockingbird is set in the 1930s in the racially segregated town of Maycomb, Alabama. The story is narrated by Scout Finch, a young girl, whose father, Atticus Finch, is a lawyer defending Tom Robinson, a Black man falsely accused of raping a white woman.\n" +
                "\n" +
                "Through Scout’s eyes, the novel explores racial injustice, moral growth, and compassion. Scout and her brother Jem also experience childhood adventures, learning about the complexities and prejudices of their community. Atticus serves as a moral guide, teaching the importance of empathy and standing up for what is right."));
        books.add(new Book(8, "Brave New World", "Aldous Huxley", 268, R.drawable.brave_new_world, 0,"Brave New World is a dystopian novel set in a futuristic society where technology and conditioning control every aspect of human life. People are genetically engineered, socially conditioned, and kept content with pleasure, consumerism, and the drug soma.\n" +
                "\n" +
                "The story follows Bernard Marx, an Alpha who feels alienated in this rigidly controlled world, and John “the Savage”, who was raised outside the society. Through their eyes, the novel explores themes of individuality, freedom, and the cost of a superficially perfect society."));
        books.add(new Book(9, "The Great Gatsby", "F. Scott Fitzgerald", 180, R.drawable.great_gatsby, 0,"The Great Gatsby is set in the 1920s on Long Island, New York, and follows Jay Gatsby, a wealthy and mysterious man known for his extravagant parties. The story is narrated by Nick Carraway, Gatsby’s neighbor, who observes Gatsby’s obsessive love for Daisy Buchanan, a married woman from his past.\n" +
                "\n" +
                "The novel explores themes of the American Dream, love, wealth, and social class, revealing the emptiness and moral decay behind the glittering surface of high society."));
        books.add(new Book(10, "The Catcher in the Rye", "J.D. Salinger", 214, R.drawable.catcher_rye, 0,"The Catcher in the Rye follows Holden Caulfield, a teenage boy who has just been expelled from prep school. Disillusioned with the adult world, he wanders New York City, struggling with alienation, identity, and the loss of innocence.\n" +
                "\n" +
                "Through Holden’s cynical yet sensitive perspective, the novel explores adolescence, mental health, and the challenges of growing up."));
        books.add(new Book(11, "Sapiens", "Yuval Noah Harari", 498, R.drawable.sapiens, 0,"Sapiens explores the history of the human species from the emergence of Homo sapiens in the Stone Age to the modern era. Harari examines how cognitive, agricultural, and scientific revolutions shaped societies, cultures, economies, and human behavior.\n" +
                "\n" +
                "The book delves into themes of evolution, human cooperation, myths, and the impact of technology, providing a thought-provoking perspective on how humans have shaped—and continue to shape—the world."));
        books.add(new Book(12, "Homo Deus", "Yuval Noah Harari", 450, R.drawable.homo_deus, 0,"Homo Deus explores the potential future of humanity, focusing on how technology, artificial intelligence, and biotechnology might shape human life. Harari examines how humans could strive for immortality, happiness, and god-like abilities, and the ethical and social implications of these ambitions.\n" +
                "\n" +
                "The book raises questions about the meaning of life, human values, and the power dynamics in a technologically advanced future."));
        books.add(new Book(13, "The Power of Habit", "Charles Duhigg", 371, R.drawable.power_of_habit, 0,"The Power of Habit explores how habits shape our lives, both personally and professionally. Charles Duhigg explains the habit loop—cue, routine, reward—and shows how understanding and changing habits can lead to personal growth, productivity, and success.\n" +
                "\n" +
                "The book combines scientific research, real-life examples, and practical strategies to help readers transform their behaviors."));
        books.add(new Book(14, "Thinking, Fast and Slow", "Daniel Kahneman", 499, R.drawable.thinking_fast_slow, 0,"Thinking, Fast and Slow explores the two systems of thinking that drive human decision-making: System 1, which is fast, intuitive, and emotional, and System 2, which is slow, deliberate, and logical. Kahneman examines how these systems influence judgment, choices, and cognitive biases.\n" +
                "\n" +
                "The book provides insights into human behavior, decision-making errors, and strategies to improve reasoning and thinking."));
        books.add(new Book(15, "The 7 Habits of Highly Effective People", "Stephen R. Covey", 381, R.drawable.seven_habits, 0,"The 7 Habits of Highly Effective People presents a principle-centered approach to personal and professional effectiveness. Covey outlines seven key habits—from being proactive and beginning with the end in mind, to prioritizing important tasks and seeking win-win solutions—that help individuals achieve success, balance, and meaningful relationships.\n" +
                "\n" +
                "The book combines practical advice, real-life examples, and timeless principles for improving productivity and personal growth."));
        books.add(new Book(16, "How to Win Friends and Influence People", "Dale Carnegie", 288, R.drawable.win_friends, 0,"How to Win Friends and Influence People offers practical strategies for improving interpersonal skills and building positive relationships. Carnegie presents key principles—from showing genuine interest in others and remembering names, to handling disagreements tactfully and inspiring cooperation—that help individuals communicate effectively, earn trust, and influence people positively.\n" +
                "\n" +
                "The book combines actionable advice, real-life examples, and timeless techniques for personal growth, professional success, and stronger social connections."));
        books.add(new Book(17, "The Intelligent Investor", "Benjamin Graham", 624, R.drawable.intelligent_investor, 0,"The Intelligent Investor provides a comprehensive guide to value investing and long-term financial success. Graham outlines key principles—from analyzing stocks and bonds, to minimizing risk and avoiding speculative behavior—that help individuals make informed investment decisions.\n" +
                "\n" +
                "The book combines practical advice, historical examples, and timeless strategies for building wealth, managing risk, and achieving financial independence."));
        books.add(new Book(18, "Mindset", "Carol S. Dweck", 320, R.drawable.mindset, 0,"Mindset explores the transformative power of our beliefs about ability and intelligence. Dweck distinguishes between a fixed mindset and a growth mindset, showing how adopting a growth-oriented approach—from embracing challenges and learning from criticism to persisting through setbacks—can foster personal and professional development.\n" +
                "\n" +
                "The book combines research-based insights, real-life examples, and practical strategies for achieving greater success, resilience, and fulfillment."));
        books.add(new Book(19, "The Lean Startup", "Eric Ries", 336, R.drawable.lean_startup, 0,"The Lean Startup introduces a systematic approach to creating and managing successful startups in an uncertain world. Ries presents key principles—from testing ideas quickly with minimal resources and measuring progress, to pivoting based on feedback—that help entrepreneurs build sustainable businesses efficiently.\n" +
                "\n" +
                "The book combines practical guidance, real-world examples, and proven strategies for innovation, reducing waste, and achieving long-term business growth."));
        books.add(new Book(20, "The Four Agreements", "Don Miguel Ruiz", 160, R.drawable.four_agreements, 0,"The Four Agreements offers a practical guide to personal freedom and spiritual growth. Ruiz presents four key principles—from being impeccable with your word and not taking anything personally, to avoiding assumptions and always doing your best—that help individuals transform their mindset and relationships.\n" +
                "\n" +
                "The book combines timeless wisdom, practical guidance, and real-life examples for achieving greater happiness, inner peace, and personal empowerment."));


        adapter = new BookAdapter(this, books);
        recyclerView.setAdapter(adapter);
    }
}
