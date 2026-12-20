package chapter_six;

public class Student {
	String name;
	double score;
	public Student(String name,double score) {
		this.name = name;
		this.score = score;
		}
		public String getName() {
			return name;
		}
		public double getScore() {
			return score;
		}
	public double[] min_max_ave(Student[] students) {
		if (students == null || students.length == 0) {
			return new double[0];			
		}
		double minscore = students[0].getScore();
		String minname = students[0].getName();
		double maxscore = students[0].getScore();
		String maxname = students[0].getName();
		double sum=0.0;
		for (Student s:students) {
			double score = s.getScore();
			sum += score;
			
			if (score < minscore) {
				minscore = score;
				minname = s.getName();
			}
			if (score > maxscore) {
				maxscore = score;
				maxname = s.getName();
			}
		}
		double avgscore =sum / students.length;
		System.out.println("最低成绩："+minscore+"对应的学生是："+minname);
		System.out.println("最高成绩："+maxscore+"对应的学生是："+maxname);
		System.out.println("平均成绩是："+avgscore);
		return new double [] {minscore,maxscore, avgscore};
	}
	public static void main(String[] args) {
		Student[] stu = new Student[5];
		stu[0] = new Student("张三",85.5);
		stu[1] = new Student("李四",40.5);
		stu[2] = new Student("赵五",98.5);
		stu[3] = new Student("孙六",78.5);
		stu[4] = new Student("何七",91.1);
		
		Student student = new Student("", 0);
		double[] result = student.min_max_ave(stu);

	}
}


