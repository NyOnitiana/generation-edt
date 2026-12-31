CREATE TABLE IF NOT EXISTS EDT_TMP
(
    id_seance INT NOT NULL,
    id_edt INT NOT NULL,
    id_classe INT NOT NULL,
    id_matiere INT NOT NULL,
    id_prof VARCHAR(50) NOT NULL,
    id_salle INT NOT NULL,
    id_creneau INT NOT NULL,

    statut_seance ENUM('libre', 'prise') NOT NULL DEFAULT 'prise',

    PRIMARY KEY (id_seance),

    FOREIGN KEY (id_seance) REFERENCES SEANCE(id_seance),

    FOREIGN KEY (id_edt) REFERENCES EMPLOI_DU_TEMPS(id_edt),

    FOREIGN KEY (id_classe) REFERENCES CLASSE(id_classe),

    FOREIGN KEY (id_matiere) REFERENCES MATIERE(id_matiere),

    FOREIGN KEY (id_prof) REFERENCES PROF(id_prof),

    FOREIGN KEY (id_salle) REFERENCES SALLE(id_salle),

    FOREIGN KEY (id_creneau) REFERENCES CRENEAU(id_creneau)

) ENGINE=InnoDB