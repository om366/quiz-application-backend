package org.example.quiztest.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.example.quiztest.entity.quizQuetsion;

import java.util.List;

@Repository
public class quizQuestionRepository {
private final JdbcTemplate jdbcTemplate;

    public quizQuestionRepository(JdbcTemplate jdbcTemplate){
    this.jdbcTemplate=jdbcTemplate;
}

public quizQuetsion addQuestion(quizQuetsion question){
    String sql = "INSERT INTO quizQuestion (question, optionA, optionB, optionC, optionD, answer) VALUES (?, ?, ?, ?,?,?)";
    jdbcTemplate.update(sql,
            question.getQuestion(),
            question.getOptionA(),
            question.getOptionB(),
            question.getOptionC(),
            question.getOptionD(),
            question.getCorrectOption());

    return question;
}

public List<quizQuetsion> getAll(){
    String sql ="SELECT id, question, optionA, optionB, optionC, optionD FROM quizQuestion";
    return jdbcTemplate.query(sql,this::mapRowToQuestion);
}

    public String getCorrectAnswer(Long id) {
        String sql = "SELECT answer FROM quizQuestion WHERE id = ?";
        return jdbcTemplate.queryForObject(sql, String.class, id);
    }

    private quizQuetsion mapRowToQuestion(java.sql.ResultSet rs, int rowNum) throws java.sql.SQLException {
        quizQuetsion question= new quizQuetsion();
        question.setId(rs.getLong("id"));
       question.setQuestion(rs.getString("question"));
        question.setOptionA(rs.getString("optionA"));
        question.setOptionB(rs.getString("optionB"));
        question.setOptionC(rs.getString("optionC"));
        question.setOptionD(rs.getString("optionD"));
        return question;
    }
}
