-- Création de la base de données
CREATE DATABASE IF NOT EXISTS bibliotheque;
USE bibliotheque;

-- Création de la table livres
CREATE TABLE IF NOT EXISTS livres (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titre VARCHAR(255) NOT NULL,
    auteur VARCHAR(255) NOT NULL,
    annee INT NOT NULL,
    disponible BOOLEAN DEFAULT TRUE
);

-- Insertion des 5 livres de départ
INSERT INTO livres (titre, auteur, annee, disponible) VALUES
('L''Étranger', 'Albert Camus', 1942, TRUE),
('La Peste', 'Albert Camus', 1947, TRUE),
('Les Misérables', 'Victor Hugo', 1862, TRUE),
('Le Petit Prince', 'Antoine de Saint-Exupéry', 1943, TRUE),
('1984', 'George Orwell', 1949, TRUE);
