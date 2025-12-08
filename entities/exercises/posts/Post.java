package entities.exercises.posts;

import java.util.Date;
import java.util.List;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Post {
	private LocalDateTime moment;
	private String title;
	private String content;
	private Integer likes;
	private List <Comment> comments = new ArrayList<Comment>();
	
	private static DateTimeFormatter sdf01 = DateTimeFormatter.ofPattern("yyyy.MM.dd HH:mm:ss");
	
	public Post(LocalDateTime moment, String title, String content, Integer likes/*, List<Comment> comments*/) {
		this.moment = moment;
		this.title = title;
		this.content = content;
		this.likes = likes;
		/*this.comments = comments;*/
	}
	public String getMoment() {
		return sdf01.format(this.moment);
	}
	/*public void setMoment(Date moment) {
		this.moment = moment;
	}*/
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getContent() {
		return content;
	}
	public void setContent(String content) {
		this.content = content;
	}
	public Integer getLikes() {
		return likes;
	}
	public void setLikes(Integer likes) {
		this.likes = likes;
	}
	public List<Comment> getComments() {
		return comments;
	}
	/*public void setComments(List<Comment> comments) {
		this.comments = comments;
	}*/
	
	public void addComment(Comment c) {
		this.comments.add(c);
	}
	public void removeComment(Comment c) {
		this.comments.remove(c);
	}
	
	@Override
	public String toString() {
		/*return "Post : " + this.title 
				+ "\n" + "Nr Likes : " + this.likes + " - " + sdf01.format(this.moment)
				+ "\n" + "Description : " + this.content
				+ "\n" + "Comments : ";*/
		
		StringBuilder sb01 = new StringBuilder();
		sb01.append("Post : " + this.getTitle());
		sb01.append("\n" + "Nr Likes : " + this.getLikes());
		sb01.append(" - " + this.getMoment());
		sb01.append("\n" + "Description : " + this.getContent());
		sb01.append("\n" + "Comments : ");
		for(Comment c : comments) {
			sb01.append(c.getComment() + "\n");
		}
		return sb01.toString();
	}
	
	
}
