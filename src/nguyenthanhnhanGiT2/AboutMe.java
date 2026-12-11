package nguyenthanhnhanGiT2;


	import java.util.Arrays;
	import java.util.List;

	class Developer {
	    private String name;
	    private String university;
	    private String major;
	    private String location;
	    private List<String> skills;
	    private List<String> hobbies;
	    private String goal;

	    public Developer(String name, String university, String major, String location,
	                     List<String> skills, List<String> hobbies, String goal) {
	        this.name = name;
	        this.university = university;
	        this.major = major;
	        this.location = location;
	        this.skills = skills;
	        this.hobbies = hobbies;
	        this.goal = goal;
	    }

	    public void introduce() {
	        System.out.println("====================================================");
	        System.out.println("Hi there! I'm " + name + " 👋");
	        System.out.println("🎓 University : " + university);
	        System.out.println("💻 Major      : " + major);
	        System.out.println("📍 Location   : " + location);
	        System.out.println("🛠️ Tech Stack : " + String.join(", ", skills));
	        System.out.println("🏋️ Hobbies    : " + String.join(", ", hobbies));
	        System.out.println("🚀 Goal       : " + goal);
	        System.out.println("====================================================");
	    }
	}

	public class AboutMe {
	    public static void main(String[] args) {
	        Developer nhan = new Developer(
	            "Nguyễn Thành Nhân",
	            "Vietnam - Korea University of Information and Communication Technology (VKU)",
	            "Software Engineering (Bilingual Vietnamese - English)",
	            "Da Nang, Vietnam",
	            Arrays.asList("Java", "C++", "MySQL", "HTML/CSS", "Git & GitHub"),
	            Arrays.asList("Gym & Weightlifting", "Running", "Badminton", "Pickleball"),
	            "Become a Full Stack & Cloud Software Engineer"
	        );

	        nhan.introduce();
	    }
	}


