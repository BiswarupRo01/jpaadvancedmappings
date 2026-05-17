package com.biswacodes.jpaadvancedmappings.dao;

import java.util.List;

import com.biswacodes.jpaadvancedmappings.entity.Course;
import com.biswacodes.jpaadvancedmappings.entity.Instructor;
import com.biswacodes.jpaadvancedmappings.entity.Student;

public interface AppDAO {
    
    /**
     * save the instructor
     * @param theInstructor
     */
    void save(Instructor theInstructor);

    /**
     * save the course 
     * @param course
     */
    void save(Course course);

    /**
     * find instructor by ID.
     * NOTE: this will also load the details object because of EAGER fetch due to the @OneToOne mapping
     * @param theId
     * @return the instructor     
     */
    Instructor findInstructorById(int theId);

    /**
     * find the course by ID 
     * @param theId the course ID
     * @return the course entity
     */
    Course findCourseById(int theId);

    /**
     * deletes the instructor, details and also breaks the association with courses
     * @param theId
     */
    void deleteInstructorById(int theId);

    /**
     * find the courses by Instructor Id (to bypass the lazy fetch type)
     * @param theId  - the id for the required instructor courses 
     * @return the list of courses
     */
    List<Course> findCoursesByInstructorId(int theId);

    /**
     * Finds the instructor along with the courses and instructor details
     * @param theId
     * @return the entire Instructor including the courses (bypassing lazy fetch type)
     */
    Instructor findInstructorByIdJoinFetch(int theId);

    /**
     * Update the instructor 
     * @param instructor the instructor entity
     */
    void update(Instructor instructor);

    /**
     * Update the course
     * @param course the course entity
     */
    void update(Course course);

    /**
     * delete hte course by id 
     * @param theId the course id
     */
    void deleteCourseById(int theId);

    /**
     * find course and its reviews by the course id 
     * @param theid the course id
     * @return the course entity
     */
    Course findCourseAndReviewsByCourseId(int theid);

    /**
     * find course and its students by course id 
     * @param theId the course id 
     * @return course entity with associated students (byapssing lazy load)
     */
    Course findCourseAndStudentsByCourseId(int theId);

    /**
     * find the student and the associated courses by student id 
     * @param theId
     * @return the student entity (containing the courses bypassing lazy load)
     */
    Student findStudentAndCoursesByStudentId(int theId);

    /**
     * update a student
     * @param tempStudent
     */
    void update(Student tempStudent);

    /**
     * Delete the student by id
     * @param theId the student id
     */
    void deleteStudentById(int theId);

}
