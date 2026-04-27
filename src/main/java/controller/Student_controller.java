package controller;

import java.util.ArrayList;
import java.util.List;

import dao.StudentTrainerDao;
import dto.Student;
import dto.Trainer;

public class Student_controller {
	
	public static void main(String[] args) {
		
		
		Student student1 = new Student();
		student1.setSid(14);
		student1.setName("babu");
	student1.setEmail("babu@gmail.com");
		student1.setPassword("babu@2004");
		
		
		Student student2 = new Student();
		student2.setSid(15);
		student2.setName("cherryctk");
		student2.setEmail("cherryctk@gmail.com");
		student2.setPassword("cherry@2004");
		
		
		Trainer trainer1 = new Trainer();
		trainer1.setTid(1054);
		trainer1.setName("scott");
		trainer1.setSubject("Dsa");
		trainer1.setEmail("Scott@123");
		
		Trainer trainer2 = new Trainer();
		trainer2.setTid(1064);
		trainer2.setName("prem");
		trainer2.setSubject("AdvanceJava");
		trainer2.setEmail("Prem@123");
		
		Trainer trainer3 = new Trainer();
		trainer3.setTid(1039);
		trainer3.setName("yeswanth");
		trainer3.setSubject("Web");
		trainer3.setEmail("Yash@123");
		
		List<Student> students = new ArrayList<>();
		students.add(student1);
		students.add(student2);
		
		List<Trainer> trainers  = new ArrayList<>();
		trainers.add(trainer1);
		trainers.add(trainer2);
		trainers.add(trainer3);
		
		
		StudentTrainerDao dao = new StudentTrainerDao();
		
		// case 1 : Student has Trainer and Trainer has Student
		
//		student1.setTrainers(trainers);
//		student2.setTrainers(trainers);
//		
//		trainer1.setStudents(students);
//		trainer2.setStudents(students);
//		trainer3.setStudents(students);
//		dao.saveStudent(student2);
//     	dao.saveStudent(student1);
		
		
		// case 2 : Trainer has Student and student has trainer
		
		
		
//		trainer1.setStudents(students);
//		trainer2.setStudents(students);
//		trainer3.setStudents(students);
//		student1.setTrainers(trainers);
//		student2.setTrainers(trainers);
//		dao.saveTrainer(trainer1);
//		dao.saveTrainer(trainer2);
//		dao.saveTrainer(trainer3);
//		
		
		
		// case 3 : Student has Trainer but trainer does't have student
		
		student1.setTrainers(trainers);
		student2.setTrainers(trainers);
		
		trainer1.setStudents(null);
		trainer2.setStudents(null);
		trainer3.setStudents(null);
		dao.saveStudent(student1);
		dao.saveStudent(student2);
		
		
		// case 4 : Trainer has Student but student doesn't have  trainer
		
		trainer1.setStudents(students);
		trainer2.setStudents(students);
		trainer3.setStudents(students);
		student1.setTrainers(null);
		student2.setTrainers(null);
		dao.saveTrainer(trainer1);
		dao.saveTrainer(trainer2);
		dao.saveTrainer(trainer3);
         // dao.addStudent(student1);
		
		//dao.saveTrainer(trainer1);
		
		//dao.removeTrainer(102);
		//dao.addStudentToTrainer(103, student2);
		
		//dao.UpdateStudentName(6, "chenavi");
	}

}
