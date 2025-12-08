package entities.exercises.posts;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class PostComment {

	public static void main(String[] args) throws ParseException {
		// TODO Auto-generated method stub
		Locale.setDefault(Locale.US);
		
		// SimpleDateFormat sdf01 = new SimpleDateFormat("yyyy.MM.dd HH:mm:ss");
		DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy.MM.dd HH:mm:ss");
		
		/*Scanner sc = new Scanner(System.in);
		
		for(int i = 2; i >= 1; i--)
		{
			System.out.println((i - 1) + "º Post:");
			String title = sc.nextLine();
			System.out.println((i - 1) + "º Content:");
			String content = sc.nextLine();
			System.out.println("How many likes will have the post?");
			int likes = sc.nextInt(); sc.nextLine();
			
			Post pst = new Post(sdf01.format(new Date()), title, content, likes);
			
			for(int j = 1; j <= 2; j++)
			{
				String text = "";
				while(text == "") {
					System.out.println(j + "º Comment:");
					text = sc.nextLine();
				}
				pst.addComment(new Comment(sc.nextLine()));
			}
		}*/
		
		String first_title = "Traveling to New Zealand", second_title = "Good night guys"
				, first_text = "I'm going to visit this wonderful country!" 
				, first_first_comment = "Have a nice trip!"
				, first_second_comment = "Wow that's awesome!"
				, second_text = "See you tomorrow!"
				, second_first_comment = "Good Night!"
				, second_second_comment = "May the Force be with you!"
		;
		int first_likes = 12, second_likes = 5;
		String first_post_date = "2018.06.21 13:05:24";
		String second_post_date = "2018.07.28 23:14:19";
		//Date fpd = sdf01.parse(first_post_date), spd = sdf01.parse(second_post_date);
		LocalDateTime fpd = LocalDateTime.parse(first_post_date, fmt)
					, spd = LocalDateTime.parse(second_post_date, fmt);
		
		Post pst01 = new Post(fpd, first_title, first_text, first_likes);
		Post pst02 = new Post(spd, second_title, second_text, second_likes);
		
		pst01.addComment(new Comment(first_first_comment));
		pst01.addComment(new Comment(first_second_comment));
		System.out.println(pst01.toString());
		pst02.addComment(new Comment(second_first_comment));
		pst02.addComment(new Comment(second_second_comment));
		System.out.println(pst02.toString());
	}

}
