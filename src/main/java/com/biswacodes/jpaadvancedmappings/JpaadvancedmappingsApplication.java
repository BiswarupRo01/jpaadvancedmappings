package com.biswacodes.jpaadvancedmappings;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.biswacodes.jpaadvancedmappings.dao.AppDAO;
import com.biswacodes.jpaadvancedmappings.entity.Course;
import com.biswacodes.jpaadvancedmappings.entity.Instructor;
import com.biswacodes.jpaadvancedmappings.entity.InstructorDetail;
import com.biswacodes.jpaadvancedmappings.entity.Review;
import com.biswacodes.jpaadvancedmappings.entity.Student;

@SpringBootApplication
public class JpaadvancedmappingsApplication {

	public static void main(String[] args) {
		SpringApplication.run(JpaadvancedmappingsApplication.class, args);
	}

	@Bean
	CommandLineRunner commandRunner(AppDAO appDAO) {

		return runner -> {
			// createInstructor(appDAO);

			// findInstructor(appDAO);

			// deleteInstructor(appDAO);

			// createInstructorWithCourses(appDAO);

			// findInstructorWithCourses(appDAO);

			// findCoursesWithInstructor(appDAO);

			// updateInstructor(appDAO);
				
			// updateCouse(appDAO);

			// deleteCourse(appDAO);

			// createCourseAndReviews(appDAO);

			// retrieveCourseAndReviews(appDAO);

			// createCourseAndStudents(appDAO);

			// findCourseAndStudents(appDAO);

			// findStudentAndCourses(appDAO);

			// addMoreCoursesForStudent(appDAO);

			deleteStudent(appDAO);
		};
		
		
	}

	private void deleteStudent(AppDAO appDAO) {
		
		// get the id 
		int theId = 1;

		// delete the student
		System.out.println("Deleting the student id - " + theId);

		appDAO.deleteStudentById(theId);

		System.out.println("Done.");
	}

	private void addMoreCoursesForStudent(AppDAO appDAO) {
		
		int theId = 2;
		Student tempStudent = appDAO.findStudentAndCoursesByStudentId(theId);

		// create more courses for the student
		Course tempCourse1 = new Course("Rubix cube - how to speed cube");
		Course tempCourse2 = new Course("Atari 2600 - Game Development");

		// add courses to Student
		tempStudent.addCourse(tempCourse1);
		tempStudent.addCourse(tempCourse2);

		System.out.println("Updating student: " + tempStudent);
		System.out.println("Associated courses: " + tempStudent.getCourses());

		appDAO.update(tempStudent);

		System.out.println("Done!");
	}

	private void findStudentAndCourses(AppDAO appDAO) {
		
		int theId = 2;
		Student tempStudent = appDAO.findStudentAndCoursesByStudentId(theId);

		System.out.println("Loaded student: " + tempStudent);
		System.out.println("Courses: " + tempStudent.getCourses());

		System.out.println("Done!!");
	}

	private void findCourseAndStudents(AppDAO appDAO) {

		int theId = 6;
		Course tempCourse = appDAO.findCourseAndStudentsByCourseId(theId);

		System.out.println("Loaded course: " + tempCourse);
		System.out.println("Students: " + tempCourse.getStudents());
	}

	private void createCourseAndStudents(AppDAO appDAO) {
		
		// create a course 
		Course tempCourse = new Course("Pacman - How To Score One Million Points");

		// create the students 
		Student tempStudent1 = new Student("John", "Doe", "john@demo.com");
		Student tempStudent2 = new Student("Jane", "Mae", "jane@demo.com");

		// add students to the course 
		tempCourse.addStudent(tempStudent1);
		tempCourse.addStudent(tempStudent2);

		// save the courses and the associated students 
		System.out.println("Saving the course: " + tempCourse);
		System.out.println("Associated students: " + tempCourse.getStudents());

		appDAO.save(tempCourse);

	}

	private void retrieveCourseAndReviews(AppDAO appDAO) {
		
		// get the course and reviews  
		int theId = 5;
		Course tempCourse = appDAO.findCourseAndReviewsByCourseId(theId);

		// print the course 
		System.out.println(tempCourse);

		// print the associated reviews 
		System.out.println(tempCourse.getReviews());

		System.out.println("Done!");
	}

	private void createCourseAndReviews(AppDAO appDAO) {
		
		// create a course 
		Course tempCourse = new Course("Pacman - How To Score One Million Points");

		// add some reviews 
		tempCourse.addReview(new Review("Great course .... loved it!"));
		tempCourse.addReview(new Review("Cool course, job well done."));
		tempCourse.addReview(new Review("What a waste of time, dawg!"));

		// save the courses ... and leverage the cascade all
		System.out.println("Saving the course ...");
		System.out.println(tempCourse);
		System.out.println(tempCourse.getReviews());

		appDAO.save(tempCourse);

		System.out.println("Done!");

	}

	private void deleteCourse(AppDAO appDAO) {
		
		int theId = 7;

		System.out.println("Deleting course id: " + theId);

		appDAO.deleteCourseById(theId);

		System.out.println("Done!");
	}

	private void updateCouse(AppDAO appDAO) {
		
		// course Id
		int theId = 2;

		System.out.println("Finding the course id: " + theId);
		Course tempCourse = appDAO.findCourseById(theId);

		tempCourse.setTitle("The Ultimate Rummy Masterclass");

		System.out.println("Course title changed to: " + tempCourse.getTitle());

		System.out.println("Updating...");

		appDAO.update(tempCourse);

		System.out.println("Done!");
	}

	private void updateInstructor(AppDAO appDAO) {
		
		int theId = 4;

		// find the instructor
		System.out.println("Finding the instructor by id: " + theId); 
		Instructor tempInstructor = appDAO.findInstructorById(theId);
		
		tempInstructor.setLastName("TESTER");
		
		System.out.println("Last name changed to : " + tempInstructor.getLastName());

		System.out.println("Updating...");

		appDAO.update(tempInstructor);

		System.out.println("Done!");
	}

	private void findCoursesWithInstructor(AppDAO appDAO) {
		
		int theId = 4;

		System.out.println("Finding the instructor with the id - " + theId);

		Instructor tempInstructor = appDAO.findInstructorByIdJoinFetch(theId);
		List<Course> courses = tempInstructor.getCourses();

		System.out.println("The instructor");
		System.out.println(tempInstructor);

		System.out.println("The courses are: ");
		for (Course course : courses) {
			System.out.println(course);
		}
		
	}

	private void findInstructorWithCourses(AppDAO appDAO) {

		int theId = 4;
		System.out.println("Finding instructor id: " + theId);

		Instructor tempInstructor = appDAO.findInstructorById(theId);
		
		System.out.println("tempInstructor: " + tempInstructor);

		// finding courses for the instructor
		System.out.println("Finding courses for instructor id: " + theId);

		List<Course> courses = appDAO.findCoursesByInstructorId(theId);

		tempInstructor.setCourses(courses);

		System.out.println("the associated courses: " + tempInstructor.getCourses());
	}

	private void createInstructorWithCourses(AppDAO appDAO) {
		
		// create the instructor 
		Instructor tempInstructor = new Instructor("Susan", "Public", "susan.public@luv2code.com");

		// create the instructor detail
		InstructorDetail tempInstructorDetail = 
				new InstructorDetail(
					"http://www.luv2code.com/youtube",
					"Video Games"
				);

		// associate the objects
		tempInstructor.setInstructorDetail(tempInstructorDetail);

		// create some courses
		Course tempCourse1 = new Course("Air Guitar - The Ultimate Guide");
		Course tempCourse2 = new Course("The Pinball Masterclass");

		// associate the courses with the instructor
		tempInstructor.add(tempCourse1);
		tempInstructor.add(tempCourse2);

		// save the instructor
		// NOTE: this will ALSO save the courses because of CascadeType.PERSIST
		System.out.println("Saving instructor: " + tempInstructor);
		System.out.println("the courses: " + tempInstructor.getCourses());
		appDAO.save(tempInstructor);
		

		System.out.println("Done.");
	}

	private void deleteInstructor(AppDAO appDAO) {
		
		int theId = 4;
		System.out.println("Deleting instructor id: " + theId);

		appDAO.deleteInstructorById(theId);
		
		System.out.println("Done.");
	}

	private void findInstructor(AppDAO appDAO) {
		
		int theId = 4;
		System.out.println("Finding instructor id: " + theId);

		Instructor tempInstructor = appDAO.findInstructorById(theId);
		
		System.out.println("tempInstructor: " + tempInstructor);
		System.out.println("the associated instructorDetail only: " + tempInstructor.getInstructorDetail());
		// System.out.println("The associated courses: " + tempInstructor.getCourses());

	}

	private void createInstructor(AppDAO appDAO) {
		
		/* 
		// create instructor 
		Instructor tempInstructor = new Instructor("Chad", "Darby", "darby@luv2code.com");

		// create instructor detail 
		InstructorDetail tempInstructorDetail = 
				new InstructorDetail(
					"http://www.luv2code.com/youtube",
					"love to code!!!"
				);

		// associate the objects 
		tempInstructor.setInstructorDetail(tempInstructorDetail);

		// save the instructor
		// 
		// NOTE: this will also save the details object 
		// because of CascadeType.ALL
		System.out.println("Saving the instructor: " + tempInstructor);
		appDAO.save(tempInstructor);
		System.out.println("Done.");
		*/

		// create instructor 
		Instructor tempInstructor = new Instructor("Chad", "Darby", "darby@luv2code.com");

		// create instructor detail 
		InstructorDetail tempInstructorDetail = 
				new InstructorDetail(
					"http://www.luv2code.com/youtube",
					"love to code!!!"
				);

		// associate the objects 
		tempInstructor.setInstructorDetail(tempInstructorDetail);

		// save the instructor
		// 
		// NOTE: this will also save the details object 
		// because of CascadeType.ALL
		System.out.println("Saving the instructor: " + tempInstructor);
		appDAO.save(tempInstructor);
		System.out.println("Done.");
	}

}
