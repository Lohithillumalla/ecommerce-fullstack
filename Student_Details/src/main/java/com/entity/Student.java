package com.entity;

import javax.persistence.Entity;

import javax.persistence.Id;

@Entity
public class Student {
        @Id
		private int id;
		private String name;
		private String emailId;
		private String password;
		private String stream;
		private String gender;
		
		public  Student()
		{
			
		}
		public Student(int id, String name, String emailId, String password, String stream, String gender) {
			super();
			this.id = id;
			this.name = name;
			this.emailId = emailId;
			this.password = password;
			this.stream = stream;
			this.gender = gender;
		}
		@Override
		public String toString() {
			return "Student [id=" + id + ", name=" + name + ", emailId=" + emailId + ", password=" + password
					+ ", stream=" + stream + ", gender=" + gender + "]";
		}
		public int getId() {
			return id;
		}
		public void setId(int id) {
			this.id = id;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getEmailId() {
			return emailId;
		}
		public void setEmailId(String emailId) {
			this.emailId = emailId;
		}
		public String getPassword() {
			return password;
		}
		public void setPassword(String password) {
			this.password = password;
		}
		public String getStream() {
			return stream;
		}
		public void setStream(String stream) {
			this.stream = stream;
		}
		public String getGender() {
			return gender;
		}
		public void setGender(String gender) {
			this.gender = gender;
		}

}
