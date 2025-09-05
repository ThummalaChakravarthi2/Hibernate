package com.chakri;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

@Entity
@Table(name="alien_table")
public class Alien {
         @Id
	    private int aid;
         @Column(name="alien name")
		private String name;
         @Transient
        /*Transient in Hibernate / JPA

        Purpose: Marks a field in an entity so that it will NOT be persisted in the database.

       The field will exist in the Java object but Hibernate will ignore it when saving/updating the entity */
		private String tech;
		@Override
		public String toString() {
			return "Alien [aid=" + aid + ", name=" + name + ", tech=" + tech + "]";
		}
		public int getAid() {
			return aid;
		}
		public void setAid(int aid) {
			this.aid = aid;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getTech() {
			return tech;
		}
		public void setTech(String tech) {
			this.tech = tech;
		}

	

}
