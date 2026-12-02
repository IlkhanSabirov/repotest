CREATE TABLE levels (
    id SERIAL PRIMARY KEY,
    name VARCHAR(20) NOT NULL UNIQUE
);

CREATE TABLE users (
    id SERIAL PRIMARY KEY,
    email VARCHAR(255) NOT NULL UNIQUE,
    name VARCHAR(100) NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL CHECK (role IN ('CANDIDATE', 'INTERVIEWER', 'ADMIN'))
);

CREATE TABLE resumes (
    id SERIAL PRIMARY KEY,
    user_id INT NOT NULL UNIQUE REFERENCES users (id),
    original_file_name VARCHAR(255) NOT NULL,
    storage_file_name VARCHAR(60) NOT NULL,
    size BIGINT NOT NULL,
    type VARCHAR(100) NOT NULL
);

CREATE TABLE topics (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    description TEXT
);

CREATE TABLE questions (
    id SERIAL PRIMARY KEY,
    topic_id INT NOT NULL REFERENCES topics (id),
    author_id INT NOT NULL REFERENCES users (id),
    level_id INT NOT NULL REFERENCES levels (id),
    text TEXT NOT NULL,
    answer TEXT NOT NULL
);

CREATE TABLE roadmaps (
    id SERIAL PRIMARY KEY,
    topic_id INT NOT NULL REFERENCES topics (id),
    level_id INT NOT NULL REFERENCES levels (id),
    author_id INT NOT NULL REFERENCES users (id),
    name VARCHAR(150) NOT NULL,
    description TEXT
);

CREATE TABLE roadmap_questions (
    roadmap_id INT NOT NULL REFERENCES roadmaps (id),
    question_id INT NOT NULL REFERENCES questions (id),
    position INT NOT NULL,
    PRIMARY KEY (roadmap_id, question_id)
);

CREATE TABLE progress (
    user_id INT NOT NULL REFERENCES users (id),
    question_id INT NOT NULL REFERENCES questions (id),
    status VARCHAR(20) NOT NULL CHECK (status IN ('NEW', 'LEARNING', 'LEARNED')),
    PRIMARY KEY (user_id, question_id)
);

CREATE TABLE interviewer_topics (
    interviewer_id INT NOT NULL REFERENCES users (id),
    topic_id INT NOT NULL REFERENCES topics (id),
    level_id INT NOT NULL REFERENCES levels (id),
    PRIMARY KEY (interviewer_id, topic_id)
);

CREATE TABLE slots (
    id SERIAL PRIMARY KEY,
    interviewer_id INT NOT NULL REFERENCES users (id),
    topic_id INT NOT NULL REFERENCES topics (id),
    level_id INT NOT NULL REFERENCES levels (id),
    start_time TIMESTAMP NOT NULL,
    end_time TIMESTAMP NOT NULL
);

CREATE TABLE interviews (
    id SERIAL PRIMARY KEY,
    slot_id INT NOT NULL UNIQUE REFERENCES slots (id),
    candidate_id INT NOT NULL REFERENCES users (id),
    result_level_id INT REFERENCES levels (id),
    status VARCHAR(20) NOT NULL CHECK (status IN ('SCHEDULED', 'COMPLETED', 'CANCELLED')),
    feedback TEXT
);