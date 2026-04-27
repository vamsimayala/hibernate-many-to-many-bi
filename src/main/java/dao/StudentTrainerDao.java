package dao;

import java.beans.PersistenceDelegate;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import dto.Student;
import dto.Trainer;

public class StudentTrainerDao {

	private EntityManagerFactory f = Persistence.createEntityManagerFactory("ManyToMany_bi");
	private EntityManager m = f.createEntityManager();
	private EntityTransaction t = m.getTransaction();

	public void saveStudent(Student student) {
		t.begin();
		m.persist(student);
		t.commit();

	}

	public void saveTrainer(Trainer trainer) {
		t.begin();
		m.persist(trainer);
		t.commit();

	}

	public void addStudent(Student student) {

		t.begin();
		m.persist(student);
		t.commit();
		System.out.println("Added Successfully");

	}

	public void addTrainer(Trainer trainer) {
		t.begin();
		m.persist(trainer);
		t.commit();
		System.out.println("Saved Successfully");
	}
	
	public void addTrainerToStudent(int sid,Trainer trainer) {
		Student student = m.find(Student.class, trainer);
		if(student!=null) {
			t.begin();
			student.getTrainers().add(trainer);
			m.merge(student);
			t.commit();
			System.out.println("Added Successfully");
		}
	}

	public void removeTrainer(int tid) {
		Trainer trainer = m.find(Trainer.class, tid);
		if (trainer != null) {
			trainer.getStudents().clear(); // removes the association in the join table
			//trainer.setStudents(null);
			t.begin();
			m.remove(trainer);
			t.commit();
			System.out.println("removed Successfuly");
		} else {
			throw new RuntimeException("Triner not found");
		}
	}
	
	public void addStudentToTrainer( int tid,Student student) {
		Trainer trainer = m.find(Trainer.class,tid );
		if(trainer!=null) {
			t.begin();
			trainer.getStudents().add(student);
			m.merge(trainer);
			t.commit();
			System.out.println("Added Successfully");
		}
		
		
	}
	
	public void UpdateStudentName(int sid,String name) {
		Student student = m.find(Student.class, sid);
		if(student!=null) {
			t.begin();
			student.setName(name);
			m.merge(student);
			t.commit();
		}
	}
}
