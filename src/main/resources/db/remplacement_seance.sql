-- ============================================================
-- 1. CREATION DE LA TABLE HISTORIQUE_REMPLACEMENT
-- ============================================================

CREATE TABLE HISTORIQUE_REMPLACEMENT (

    id_remplacement INT AUTO_INCREMENT PRIMARY KEY,

    -- Identifiant de la séance initialement refusée
    id_seance_refusee INT NOT NULL,

    -- Identifiant de la nouvelle séance proposée
    id_seance_remplacement INT NOT NULL,

    -- Date et heure du remplacement
    date_remplacement DATETIME NOT NULL
        DEFAULT CURRENT_TIMESTAMP,

    -- Relation avec l'ancienne séance
    CONSTRAINT fk_remplacement_ancienne
        FOREIGN KEY (id_seance_refusee)
        REFERENCES SEANCE(id_seance),

    -- Relation avec la nouvelle séance
    CONSTRAINT fk_remplacement_nouvelle
        FOREIGN KEY (id_seance_remplacement)
        REFERENCES SEANCE(id_seance),

    -- Une séance refusée ne peut être remplacée
    -- qu'une seule fois
    UNIQUE KEY unique_seance_refusee (id_seance_refusee),

    -- Une séance de remplacement ne peut être
    -- associée qu'à un seul historique
    UNIQUE KEY unique_seance_remplacement
        (id_seance_remplacement)

) ENGINE=InnoDB;


-- ============================================================
-- 2. AJOUT D'UN INDEX NON UNIQUE SUR SEANCE
-- ============================================================

-- Facilite les recherches par emploi du temps et par classe.

CREATE INDEX idx_seance_edt_classe
ON SEANCE (id_edt, id_classe);


-- ============================================================
-- 3. SUPPRESSION DE L'ANCIEN INDEX UNIQUE
-- ============================================================

-- L'ancien index unique empêchait de conserver une ancienne
-- séance refusée et de créer une nouvelle séance au même
-- créneau pour la même classe et le même emploi du temps.
--
-- La vérification des conflits est désormais assurée
-- par la logique métier du DAO.

ALTER TABLE SEANCE
DROP INDEX id_edt;
