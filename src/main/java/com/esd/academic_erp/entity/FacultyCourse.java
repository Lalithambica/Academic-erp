
package com.esd.academic_erp.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "faculty_courses")
public class FacultyCourse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "faculty", nullable = false)
    private Integer faculty;

    @Column(name = "course_id", nullable = false)
    private Integer courseId;

    public FacultyCourse() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getFaculty() { return faculty; }
    public void setFaculty(Integer faculty) { this.faculty = faculty; }

    public Integer getCourseId() { return courseId; }
    public void setCourseId(Integer courseId) { this.courseId = courseId; }
}
