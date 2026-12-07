package student;

import java.util.ArrayList;

public class Main {
	public static void main(String[] args) {
		Student s1 = new Student();
		s1.name = "홍길동";
		s1.score = 90;
		
		
		Student s2 = new Student();
		s2.name = "김길동";
		s2.score = 23;
		
		
		Student s3 = new Student();
		s3.name = "마길동";
		s3.score = 13;
		
		
		ArrayList<Student> list = new ArrayList<>();
		list.add(s1);
		list.add(s2);
		list.add(s3);
		
		int sum=0;
		
		
		for(int i=0; i<list.size();i++) {
			Student s=list.get(i);
			System.out.println(s.name+ " "+ s.score);
			
			sum+=s.score;
			
		}
		
		double avg = (double) sum / list.size();
		System.out.println(avg);

	}

}
