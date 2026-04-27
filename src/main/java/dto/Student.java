package dto;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToMany;

import java.util.List;

@Entity
public class Student {
	@Id
	private int sid;
	private String name;
	private String email;
	private String password;
	
      @ManyToMany(cascade = CascadeType.ALL)
	private List<Trainer> trainers;

	  public int getSid() {
		  return sid;
	  }

	  public void setSid(int sid) {
		  this.sid = sid;
	  }

	  public String getName() {
		  return name;
	  }

	  public void setName(String name) {
		  this.name = name;
	  }

	  public String getEmail() {
		  return email;
	  }

	  public void setEmail(String email) {
		  this.email = email;
	  }

	  public String getPassword() {
		  return password;
	  }

	  public void setPassword(String password) {
		  this.password = password;
	  }

	  public List<Trainer> getTrainers() {
		  return trainers;
	  }

	  public void setTrainers(List<Trainer> trainers) {
		  this.trainers = trainers;
	  }
      
}
