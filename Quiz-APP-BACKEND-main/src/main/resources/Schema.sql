
DROP TABLE IF EXISTS quizQuestion;

CREATE TABLE quizQuestion(
                            id BIGINT AUTO_INCREMENT PRIMARY KEY,
                            question        VARCHAR(255),
                            optionA        VARCHAR(100),
                            optionB        VARCHAR(100),
                            optionC        VARCHAR(100),
                            optionD        VARCHAR(100),
                            answer  CHAR(1));