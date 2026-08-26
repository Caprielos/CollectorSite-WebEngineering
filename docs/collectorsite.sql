-- CollectorSite - schema pulito per l'esecuzione locale
-- Il file non contiene account, email, password o upload di prova.

CREATE DATABASE IF NOT EXISTS `collectorsite`
  DEFAULT CHARACTER SET utf8mb4
  COLLATE utf8mb4_general_ci;
USE `collectorsite`;

SET FOREIGN_KEY_CHECKS = 0;
DROP TABLE IF EXISTS `traccia_musicisti`;
DROP TABLE IF EXISTS `feats`;
DROP TABLE IF EXISTS `disco_traccia`;
DROP TABLE IF EXISTS `disco_artista`;
DROP TABLE IF EXISTS `collezione_disco`;
DROP TABLE IF EXISTS `utente_disco`;
DROP TABLE IF EXISTS `disco`;
DROP TABLE IF EXISTS `traccia`;
DROP TABLE IF EXISTS `ccondivisa`;
DROP TABLE IF EXISTS `collezione_click`;
DROP TABLE IF EXISTS `collezione`;
DROP TABLE IF EXISTS `utente`;
DROP TABLE IF EXISTS `casadiscografica`;
DROP TABLE IF EXISTS `band_musicista`;
DROP TABLE IF EXISTS `artista_click`;
DROP TABLE IF EXISTS `artista`;
DROP TABLE IF EXISTS `ruolo_musicista`;
DROP TABLE IF EXISTS `genere`;
SET FOREIGN_KEY_CHECKS = 1;

CREATE TABLE `genere` (
  `id` int(11) UNSIGNED NOT NULL AUTO_INCREMENT,
  `nome` varchar(20) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO `genere` (`id`, `nome`) VALUES
  (1, 'ROCK'),
  (2, 'METAL'),
  (3, 'RAP'),
  (4, 'HIPHOP'),
  (5, 'DANCE'),
  (6, 'ELETTRONICA'),
  (7, 'POP'),
  (8, 'RnB'),
  (9, 'JAZZ'),
  (10, 'SOUL'),
  (11, 'DRUMnBASS');

CREATE TABLE `ruolo_musicista` (
  `id` int(11) UNSIGNED NOT NULL AUTO_INCREMENT,
  `ruolo` varchar(32) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO `ruolo_musicista` (`id`, `ruolo`) VALUES
  (1, 'CHITARRISTA'),
  (2, 'CORO'),
  (3, 'BATTERIA'),
  (4, 'BASSO'),
  (5, 'VOCE');

CREATE TABLE `artista` (
  `id` int(10) UNSIGNED NOT NULL AUTO_INCREMENT,
  `nomearte` varchar(45) NOT NULL,
  `nome` varchar(45) DEFAULT NULL,
  `cognome` varchar(60) DEFAULT NULL,
  `genere` int(10) UNSIGNED NOT NULL,
  `tipo` enum('CANTANTE','MUSICISTA','BAND') NOT NULL,
  PRIMARY KEY (`id`),
  KEY `fk_art_gen` (`genere`),
  CONSTRAINT `fk_art_gen` FOREIGN KEY (`genere`) REFERENCES `genere` (`id`)
    ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `artista_click` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `id_artista` int(10) UNSIGNED NOT NULL,
  `click` int(20) UNSIGNED NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `band_musicista` (
  `id` int(11) UNSIGNED NOT NULL AUTO_INCREMENT,
  `ruolo` int(11) UNSIGNED NOT NULL,
  `id_band` int(11) UNSIGNED NOT NULL,
  `id_musicista` int(11) UNSIGNED NOT NULL,
  PRIMARY KEY (`id`),
  KEY `fk_assocband_band` (`id_band`),
  KEY `fk_assocband_musicista` (`id_musicista`),
  KEY `fk_ruolo_musicista` (`ruolo`),
  CONSTRAINT `fk_assocband_band` FOREIGN KEY (`id_band`) REFERENCES `artista` (`id`)
    ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_assocband_musicista` FOREIGN KEY (`id_musicista`) REFERENCES `artista` (`id`)
    ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_ruolo_musicista` FOREIGN KEY (`ruolo`) REFERENCES `ruolo_musicista` (`id`)
    ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `casadiscografica` (
  `id` int(11) UNSIGNED NOT NULL AUTO_INCREMENT,
  `nome` varchar(255) NOT NULL,
  `logo` varchar(255) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `utente` (
  `id` int(11) UNSIGNED NOT NULL AUTO_INCREMENT,
  `nome` varchar(20) NOT NULL,
  `cognome` varchar(20) NOT NULL,
  `username` varchar(255) NOT NULL,
  `password` varchar(255) NOT NULL,
  `email` varchar(255) NOT NULL,
  `profile_pic` varchar(80) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `collezione` (
  `id` int(11) UNSIGNED NOT NULL AUTO_INCREMENT,
  `nome` varchar(25) NOT NULL,
  `tipo` tinyint(1) NOT NULL,
  `data` date NOT NULL,
  `id_proprietario` int(11) UNSIGNED NOT NULL,
  PRIMARY KEY (`id`),
  KEY `fk_coll_ut` (`id_proprietario`),
  CONSTRAINT `fk_coll_ut` FOREIGN KEY (`id_proprietario`) REFERENCES `utente` (`id`)
    ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `collezione_click` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `id_collezione` int(10) UNSIGNED NOT NULL,
  `click` int(20) UNSIGNED NOT NULL,
  PRIMARY KEY (`id`),
  KEY `fk_click_collezione` (`id_collezione`),
  CONSTRAINT `fk_click_collezione` FOREIGN KEY (`id_collezione`) REFERENCES `collezione` (`id`)
    ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `ccondivisa` (
  `id` int(11) UNSIGNED NOT NULL AUTO_INCREMENT,
  `id_proprietario` int(11) UNSIGNED NOT NULL,
  `id_u_condiviso` int(11) UNSIGNED NOT NULL,
  `id_collezione` int(11) UNSIGNED NOT NULL,
  PRIMARY KEY (`id`),
  KEY `fk_ccondivisa_proprietario` (`id_proprietario`),
  KEY `fk_ccondivisa_utentec` (`id_u_condiviso`),
  KEY `fk_ccondivisa_collezione` (`id_collezione`),
  CONSTRAINT `fk_ccondivisa_collezione` FOREIGN KEY (`id_collezione`) REFERENCES `collezione` (`id`)
    ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_ccondivisa_id_cond` FOREIGN KEY (`id_u_condiviso`) REFERENCES `utente` (`id`)
    ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_ccondivisa_id_prop` FOREIGN KEY (`id_proprietario`) REFERENCES `utente` (`id`)
    ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `traccia` (
  `id` int(11) UNSIGNED NOT NULL AUTO_INCREMENT,
  `titolo` varchar(255) NOT NULL,
  `durata` double NOT NULL,
  `genere` int(11) UNSIGNED NOT NULL,
  PRIMARY KEY (`id`),
  KEY `fk_id_genere_traccia` (`genere`),
  CONSTRAINT `fk_id_genere_traccia` FOREIGN KEY (`genere`) REFERENCES `genere` (`id`)
    ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `disco` (
  `id` int(11) UNSIGNED NOT NULL AUTO_INCREMENT,
  `titolo` varchar(255) NOT NULL,
  `durata` double NOT NULL,
  `genere` int(11) UNSIGNED NOT NULL,
  `copertina` varchar(255) NOT NULL,
  `anno` varchar(35) NOT NULL,
  `barcode` int(11) UNSIGNED NOT NULL,
  `retro` varchar(255) DEFAULT NULL,
  `libretto` varchar(255) DEFAULT NULL,
  `id_casa` int(10) UNSIGNED NOT NULL,
  PRIMARY KEY (`id`),
  KEY `fk_genere_genere` (`genere`),
  KEY `fk_idcdis_cdis` (`id_casa`),
  CONSTRAINT `fk_genere_genere` FOREIGN KEY (`genere`) REFERENCES `genere` (`id`)
    ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_idcdis_cdis` FOREIGN KEY (`id_casa`) REFERENCES `casadiscografica` (`id`)
    ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `utente_disco` (
  `id` int(11) UNSIGNED NOT NULL AUTO_INCREMENT,
  `quantita` int(11) UNSIGNED NOT NULL,
  `commento` varchar(255) NOT NULL,
  `valore` double NOT NULL,
  `stato` int(11) UNSIGNED NOT NULL,
  `id_utente` int(11) UNSIGNED NOT NULL,
  `id_disco` int(11) UNSIGNED NOT NULL,
  PRIMARY KEY (`id`),
  KEY `fk_assoc_id_utente` (`id_utente`),
  KEY `fk_assoc_id_disco` (`id_disco`),
  CONSTRAINT `fk_assoc_id_disco` FOREIGN KEY (`id_disco`) REFERENCES `disco` (`id`)
    ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_assoc_id_utente` FOREIGN KEY (`id_utente`) REFERENCES `utente` (`id`)
    ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `collezione_disco` (
  `id` int(11) UNSIGNED NOT NULL AUTO_INCREMENT,
  `id_disco_utente` int(11) UNSIGNED NOT NULL,
  `id_collezione` int(11) UNSIGNED NOT NULL,
  PRIMARY KEY (`id`),
  KEY `fk_id_collezione` (`id_collezione`),
  KEY `fk_id_disco_utente` (`id_disco_utente`),
  CONSTRAINT `fk_id_collezione` FOREIGN KEY (`id_collezione`) REFERENCES `collezione` (`id`)
    ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_id_disco_utente` FOREIGN KEY (`id_disco_utente`) REFERENCES `utente_disco` (`id`)
    ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `disco_artista` (
  `id` int(11) UNSIGNED NOT NULL AUTO_INCREMENT,
  `id_disco` int(11) UNSIGNED NOT NULL,
  `id_artista` int(11) UNSIGNED NOT NULL,
  PRIMARY KEY (`id`),
  KEY `fk____di_ar` (`id_disco`),
  KEY `fk____ar_di` (`id_artista`),
  CONSTRAINT `fk____ar_di` FOREIGN KEY (`id_artista`) REFERENCES `artista` (`id`)
    ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk____di_ar` FOREIGN KEY (`id_disco`) REFERENCES `disco` (`id`)
    ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `disco_traccia` (
  `id` int(11) UNSIGNED NOT NULL AUTO_INCREMENT,
  `id_disco` int(11) UNSIGNED NOT NULL,
  `id_traccia` int(11) UNSIGNED NOT NULL,
  PRIMARY KEY (`id`),
  KEY `fk_dt_disco` (`id_disco`),
  KEY `fk_dt_traccia` (`id_traccia`),
  CONSTRAINT `fk_dt_disco` FOREIGN KEY (`id_disco`) REFERENCES `disco` (`id`)
    ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_dt_traccia` FOREIGN KEY (`id_traccia`) REFERENCES `traccia` (`id`)
    ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `feats` (
  `id` int(10) UNSIGNED NOT NULL AUTO_INCREMENT,
  `id_traccia` int(10) UNSIGNED NOT NULL,
  `id_artista` int(10) UNSIGNED NOT NULL,
  PRIMARY KEY (`id`),
  KEY `fk_feat_traccia` (`id_traccia`),
  KEY `fk_feat_artista` (`id_artista`),
  CONSTRAINT `fk_feat_artista` FOREIGN KEY (`id_artista`) REFERENCES `artista` (`id`)
    ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_feat_traccia` FOREIGN KEY (`id_traccia`) REFERENCES `traccia` (`id`)
    ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `traccia_musicisti` (
  `id` int(11) UNSIGNED NOT NULL AUTO_INCREMENT,
  `id_musicista` int(11) UNSIGNED NOT NULL,
  `id_traccia` int(10) UNSIGNED NOT NULL,
  PRIMARY KEY (`id`),
  KEY `fk_tm_traccia` (`id_traccia`),
  KEY `fk_tm_musicista` (`id_musicista`),
  CONSTRAINT `fk_tm_musicista` FOREIGN KEY (`id_musicista`) REFERENCES `artista` (`id`)
    ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_tm_traccia` FOREIGN KEY (`id_traccia`) REFERENCES `traccia` (`id`)
    ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
