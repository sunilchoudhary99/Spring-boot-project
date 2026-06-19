//package com.example.Learning.Repository;
//
////
////import com.example.Learning.Entity.Student;
////import org.springframework.beans.factory.annotation.Autowired;
////import org.springframework.jdbc.core.JdbcTemplate;
////import org.springframework.stereotype.Repository;
////
////import java.util.List;
////
////
////
////@Repository
////public class StudentRepository {
////
////    @Autowired
////    private JdbcTemplate jdbcTemplate;
////
////    public List<Student> getAllStudents() {
////
////        String sql = "SELECT * FROM student";
////
////        return jdbcTemplate.query(sql,
////                (rs,rowNum) -> {
////                    Student s = new Student();
////                    s.setId(rs.getInt("id"));
////                    s.setName(rs.getString("name"));
////                    s.setEmail(rs.getString("email"));
////                    return s;
////                });
////    }
////    public Student getById(Integer kd) {
////
////        String sql ="SELECT * FROM student WHERE id =?";
////        return jdbcTemplate.queryForObject(
////                sql,new Object[]{kd},
////                (rs,ron) ->{
////
////            Student s = new Student();
////            s.setId(rs.getInt("id"));
////            s.setName(rs.getString("name"));
////            s.setEmail(rs.getString("email"));
////            return s;
////
////            }
////        ) ;
////
////    }
////}
//import com.example.Learning.Entity.Student;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//
//import java.util.List;
//
//public interface StudentRepository
//        extends JpaRepository<Student, Long> {
//
//    @Query(
//            "SELECT s FROM Student s WHERE s.id > :id"
//    )
//    List<Student> getStudentsByAge(
//            @Param("id") int id
//    );
//
//    @Query(
//            value =
//                    "SELECT * FROM student WHERE name > :name",
//            nativeQuery = true
//    )
//    List<Student> getStudentAge(
//            @Param("name") String name
//    );
//}