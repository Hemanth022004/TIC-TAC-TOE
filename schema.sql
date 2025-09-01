CREATE DATABASE IF NOT EXISTS hemanth;
USE hemanth;

CREATE TABLE IF NOT EXISTS game_results (
    id INT AUTO_INCREMENT PRIMARY KEY,
    player_name VARCHAR(100),
    opponent_name VARCHAR(100),
    result VARCHAR(50),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
