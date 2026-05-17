package com.biswacodes.jpaadvancedmappings.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.biswacodes.jpaadvancedmappings.entity.Course;
import com.biswacodes.jpaadvancedmappings.entity.Instructor;
import com.biswacodes.jpaadvancedmappings.entity.Student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@Repository
public class AppDAOImpl implements AppDAO {

    private EntityManager entityManager;

    public AppDAOImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    @Transactional
    public void save(Instructor theInstructor) {
        entityManager.persist(theInstructor);
    }

    @Override
    public Instructor findInstructorById(int theId) {

        // this will also load the details object because of EAGER fetch due to the
        // @OneToOne mapping
        return entityManager.find(Instructor.class, theId);
    }

    @Override
    public Course findCourseById(int theId) {
        
        return entityManager.find(Course.class, theId);
    }

    @Override
    @Transactional
    public void deleteInstructorById(int theId) {

        // retrieve the instructor
        Instructor tempInstructor = entityManager.find(Instructor.class, theId);

        if (tempInstructor == null) {
            throw new NullPointerException("Instructor not found. Instructor id - " + theId);
        }

        // get the courses
        List<Course> courses = tempInstructor.getCourses();

        // break association of all courses for the instructor 
        for(Course tempCourse : courses) {
            tempCourse.setInstructor(null);
        }

        // delete the instructor, also deletes the details object because of
        // CascadeType.ALL
        entityManager.remove(tempInstructor);
        
    }

    @Override
    public List<Course> findCoursesByInstructorId(int theId) {

        TypedQuery<Course> theQuery = entityManager.createQuery("FROM Course WHERE instructor.id = :data",
                Course.class);

        theQuery.setParameter("data", theId);

        return theQuery.getResultList();
    }

    @Override
    public Instructor findInstructorByIdJoinFetch(int theId) {

        TypedQuery<Instructor> query = entityManager.createQuery(
                "FROM Instructor i "
                        + "JOIN FETCH i.courses "
                        + "JOIN FETCH i.instructorDetail "
                        + "WHERE i.id = :data",
                Instructor.class);

        query.setParameter("data", theId);

        // execute query and return the result
        return query.getSingleResult();
    }

    @Override
    @Transactional
    public void update(Instructor instructor) {
        entityManager.merge(instructor);
    }

    @Override
    @Transactional
    public void update(Course course) {
        entityManager.merge(course);
    }

    @Override
    @Transactional
    public void deleteCourseById(int theId) {
        
        // retrieve the course 
        Course tempCourse = entityManager.find(Course.class, theId);

        // delete the course 
        entityManager.remove(tempCourse);
    }

    @Override
    @Transactional
    public void save(Course course) {
        
        // saves the course and associated reviews
        entityManager.persist(course);
    }

    @Override
    public Course findCourseAndReviewsByCourseId(int theid) {
        
        // create query
        TypedQuery<Course> query = entityManager.createQuery(
            "SELECT c from Course c " 
            + "JOIN FETCH c.reviews "
            + "WHERE c.id = :data", Course.class
        );
        query.setParameter("data", theid);

        // execute query and return 
        return query.getSingleResult();
    }

    @Override
    public Course findCourseAndStudentsByCourseId(int theId) {

        // create query 
        TypedQuery<Course> query = entityManager.createQuery(
            "SELECT c FROM Course c "
            + "JOIN FETCH c.students " 
            + "WHERE c.id = :data", Course.class
        );
        query.setParameter("data", theId);

        // execute the query and return the course
        return query.getSingleResult();
    }

    @Override
    public Student findStudentAndCoursesByStudentId(int theId) {

        // create query 
        TypedQuery<Student> query = entityManager.createQuery(
            "SELECT s FROM Student s "
            + "JOIN FETCH s.courses "
            + "WHERE s.id = :data", Student.class
        );
        query.setParameter("data", theId);

        // execute query and return the result
        return query.getSingleResult();
    }

    @Override
    @Transactional
    public void update(Student tempStudent) {
        
        entityManager.merge(tempStudent);
    }

    @Override
    @Transactional
    public void deleteStudentById(int theId) {
        
        // retrieve the student
        Student theStudent = entityManager.find(Student.class, theId);

        if (theStudent == null) {
            throw new NullPointerException("Student not found. Student id - " + theId);
        }

        // get the courses
        List<Course> theCourses = theStudent.getCourses();

        // break the association of all courses for hte student
        for (Course tempCourse : theCourses) {
            tempCourse.getStudents().remove(theStudent);
        }

        // finally remove the student 
        entityManager.remove(theStudent);
    }

}
