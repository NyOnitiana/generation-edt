
CREATE DATABASE IF NOT EXISTS gestion_edt_test
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE gestion_edt_test;

-- ADMINISTRATEUR
CREATE TABLE ADMIN (
    id_admin VARCHAR(50) PRIMARY KEY,
    identifiant VARCHAR(100) NOT NULL UNIQUE,
    mot_de_passe_hash VARCHAR(255) NOT NULL
);

-- PROFESSEURS
CREATE TABLE PROF (
    id_prof VARCHAR(50) PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    prenom VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    mot_de_passe_hash VARCHAR(255) NOT NULL
);

-- CLASSES
CREATE TABLE CLASSE (
    id_classe INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    niveau VARCHAR(50) NOT NULL
);

-- ETUDIANTS
CREATE TABLE ETUDIANT (
    id_etudiant VARCHAR(50) PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    prenom VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL,
    id_classe INT NOT NULL,

    FOREIGN KEY (id_classe)
        REFERENCES CLASSE(id_classe)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
);

-- MATIERES
CREATE TABLE MATIERE (
    id_matiere INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(150) NOT NULL,
    credit INT NOT NULL,

    CHECK (credit > 0)
);

-- SALLES
CREATE TABLE SALLE (
    id_salle INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL UNIQUE,
    capacite INT NOT NULL,
    statut ENUM ('DISPONIBLE', 'INDISPONIBLE') NOT NULL DEFAULT 'DISPONIBLE',

    CHECK (capacite > 0)
);

-- CRENEAUX HORAIRES
CREATE TABLE CRENEAU (
    id_creneau INT AUTO_INCREMENT PRIMARY KEY,
    jour ENUM('LUNDI', 'MARDI', 'MERCREDI', 'JEUDI', 'VENDREDI') NOT NULL,
    heure_debut TIME NOT NULL,
    heure_fin TIME NOT NULL,

    CHECK (heure_debut >= '08:00:00'),
    CHECK (heure_fin <= '17:00:00'),
    CHECK (heure_debut < heure_fin),

    UNIQUE (jour, heure_debut, heure_fin)
);

-- ASSOCIATION PROF - MATIERE
CREATE TABLE PROF_MATIERE (
    id_prof VARCHAR(50) NOT NULL,
    id_matiere INT NOT NULL,

    PRIMARY KEY (id_prof, id_matiere),

    FOREIGN KEY(id_prof)
        REFERENCES PROF(id_prof)
        ON UPDATE CASCADE
        ON DELETE CASCADE,

    FOREIGN KEY (id_matiere)
        REFERENCES MATIERE(id_matiere)
        ON UPDATE CASCADE
        ON DELETE CASCADE
);

-- ASSOCIATION CLASSE - MATIERE
CREATE TABLE CLASSE_MATIERE (
    id_classe INT NOT NULL,
    id_matiere INT NOT NULL,
    duree_seance_minutes INT NOT NULL,
    heure_par_semaine DECIMAL(5,2) NOT NULL,
    nb_seances_max_semaines INT NOT NULL,

    PRIMARY KEY (id_classe, id_matiere),

    FOREIGN KEY(id_classe)
        REFERENCES CLASSE(id_classe)
        ON UPDATE CASCADE
        ON DELETE CASCADE,

    FOREIGN KEY(id_matiere)
        REFERENCES MATIERE(id_matiere)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,

    CHECK (duree_seance_minutes > 0),
    CHECK (heure_par_semaine > 0),
    CHECK (nb_seances_max_semaines > 0)
);

-- SEMESTRE
CREATE TABLE SEMESTRE (
    id_semestre INT AUTO_INCREMENT PRIMARY KEY,
    nom ENUM('pair', 'impair') NOT NULL,
    date_debut DATE NOT NULL,
    date_fin DATE NOT NULL,

    CHECK (date_debut < date_fin)
);

-- JOURS FERIES
CREATE TABLE JOUR_FERIE (
    id_jour_ferie INT AUTO_INCREMENT PRIMARY KEY,
    date_ferie DATE NOT NULL UNIQUE,
    nom VARCHAR(150) NOT NULL
);

-- EMPLOIS DU TEMPS
CREATE TABLE EMPLOI_DU_TEMPS (
    id_edt INT AUTO_INCREMENT PRIMARY KEY,
    id_classe INT NOT NULL,
    id_semestre INT NOT NULL,
    annee_scolaire VARCHAR(9) NOT NULL,
    date_generation DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    statut ENUM('BROUILLON', 'GENERE', 'PROPOSE', 'VALIDE') NOT NULL DEFAULT 'BROUILLON',

    FOREIGN KEY (id_classe)
        REFERENCES CLASSE(id_classe)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    FOREIGN KEY (id_semestre)
        REFERENCES SEMESTRE(id_semestre)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,

    UNIQUE (id_classe, annee_scolaire, id_semestre),
    UNIQUE (id_edt, id_classe)
);

-- SEANCES
CREATE TABLE SEANCE (
    id_seance INT AUTO_INCREMENT PRIMARY KEY,
    id_edt INT NOT NULL,
    id_classe INT NOT NULL,
    id_matiere INT NOT NULL,
    id_prof VARCHAR(50) NOT NULL,
    id_salle INT NOT NULL,
    id_creneau INT NOT NULL,

    statut_prof ENUM('A_PROPOSER', 'ACCEPTEE', 'REFUSEE') NOT NULL DEFAULT 'A_PROPOSER',

    -- Verifier que la classe appartient a cet EDT
    FOREIGN KEY (id_edt, id_classe)
        REFERENCES EMPLOI_DU_TEMPS(id_edt, id_classe)
        ON UPDATE CASCADE
        ON DELETE CASCADE,

    -- Verifier que la matiere appartient a la classe
    FOREIGN KEY (id_classe, id_matiere)
        REFERENCES CLASSE_MATIERE(id_classe, id_matiere)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,

    -- Verifier que le professeur enseigne cette matiere
    FOREIGN KEY (id_prof, id_matiere)
        REFERENCES PROF_MATIERE(id_prof, id_matiere)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,

    FOREIGN KEY (id_salle)
        REFERENCES SALLE(id_salle)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,

    FOREIGN KEY (id_creneau)
        REFERENCES CRENEAU(id_creneau)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,

    -- Une classe ne peut pas avoir deux seances au meme creneau dans le meme EDT
    UNIQUE (id_edt, id_classe, id_creneau)
);