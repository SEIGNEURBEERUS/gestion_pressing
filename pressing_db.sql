-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Hôte : 127.0.0.1:3306
-- Généré le : jeu. 04 déc. 2025 à 15:28
-- Version du serveur : 9.1.0
-- Version de PHP : 8.3.14

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de données : `pressing_db`
--

-- --------------------------------------------------------

--
-- Structure de la table `articles`
--

DROP TABLE IF EXISTS `articles`;
CREATE TABLE IF NOT EXISTS `articles` (
  `id_article` int NOT NULL AUTO_INCREMENT,
  `nom_article` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  `description` text COLLATE utf8mb4_unicode_ci,
  PRIMARY KEY (`id_article`),
  UNIQUE KEY `idx_nom_article_unique` (`nom_article`)
) ENGINE=InnoDB AUTO_INCREMENT=44 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Déchargement des données de la table `articles`
--

INSERT INTO `articles` (`id_article`, `nom_article`, `description`) VALUES
(22, 'Pantalon', ''),
(23, 'Chemise', ''),
(24, 'Tee-Shirt', ''),
(25, 'Complet Simple', ''),
(26, 'Boubou Complet', ''),
(27, 'Bazin Complet', ''),
(28, 'Danfani Simple', ''),
(29, 'Danfani Complet', ''),
(30, 'Danfani Evasé', ''),
(31, 'Complet Dame', ''),
(32, 'Robe Simple', ''),
(33, 'Drap de matelas', ''),
(34, 'Couverture', ''),
(35, 'Couette', ''),
(36, 'Cravate', ''),
(37, 'Chaussure', ''),
(38, 'Costume Complet', ''),
(39, 'Costume Simple', ''),
(40, 'Serviette', ''),
(41, 'Nounours', ''),
(42, 'Rideau', ''),
(43, 'Robe de mariage', '');

-- --------------------------------------------------------

--
-- Structure de la table `clients`
--

DROP TABLE IF EXISTS `clients`;
CREATE TABLE IF NOT EXISTS `clients` (
  `id_client` int NOT NULL AUTO_INCREMENT,
  `nom` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  `prenom` varchar(150) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `telephone` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL,
  `email` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `adresse` text COLLATE utf8mb4_unicode_ci,
  `date_creation` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_client`),
  UNIQUE KEY `idx_telephone_unique` (`telephone`) COMMENT 'Clé pour la recherche rapide et éviter les doublons',
  KEY `idx_nom` (`nom`) COMMENT 'Accélère la recherche par nom'
) ENGINE=InnoDB AUTO_INCREMENT=22 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Déchargement des données de la table `clients`
--

INSERT INTO `clients` (`id_client`, `nom`, `prenom`, `telephone`, `email`, `adresse`, `date_creation`) VALUES
(18, 'sanou', 'brice', '33333333', '', '', '2025-12-01 20:13:42'),
(19, 'ouedraogo', 'moussa', '77777777', '', '', '2025-12-01 20:16:06'),
(20, 'ba', 'omar', '66666666', '', '', '2025-12-01 20:18:02'),
(21, 'rr', 'rr', 'rr', '', '', '2025-12-04 14:39:11');

-- --------------------------------------------------------

--
-- Structure de la table `commandes`
--

DROP TABLE IF EXISTS `commandes`;
CREATE TABLE IF NOT EXISTS `commandes` (
  `id_commande` int NOT NULL AUTO_INCREMENT,
  `id_client` int NOT NULL COMMENT 'Qui a déposé ?',
  `id_utilisateur` int DEFAULT NULL COMMENT 'Quel employé a enregistré ?',
  `date_depot` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `date_retrait_prevue` date DEFAULT NULL,
  `date_retrait_effective` datetime DEFAULT NULL COMMENT 'Date réelle de retrait par le client',
  `statut_commande` enum('Reçu','En traitement','Prêt','Retiré') COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT 'Reçu',
  `statut_paiement` enum('Non payé','Payé en partie','Payé') COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT 'Non payé',
  `montant_total` decimal(10,2) NOT NULL DEFAULT '0.00',
  `montant_paye` decimal(10,2) NOT NULL DEFAULT '0.00' COMMENT 'Somme des paiements reçus (facilite le calcul du "reste à payer")',
  PRIMARY KEY (`id_commande`),
  KEY `idx_statut_commande` (`statut_commande`),
  KEY `idx_date_depot` (`date_depot`),
  KEY `fk_commandes_clients` (`id_client`),
  KEY `fk_commandes_utilisateurs` (`id_utilisateur`)
) ENGINE=InnoDB AUTO_INCREMENT=39 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Déchargement des données de la table `commandes`
--

INSERT INTO `commandes` (`id_commande`, `id_client`, `id_utilisateur`, `date_depot`, `date_retrait_prevue`, `date_retrait_effective`, `statut_commande`, `statut_paiement`, `montant_total`, `montant_paye`) VALUES
(34, 18, NULL, '2025-12-01 20:14:10', '2025-12-04', NULL, 'Reçu', 'Payé', 1250.00, 0.00),
(35, 19, NULL, '2025-12-01 20:16:55', '2025-12-04', NULL, 'Reçu', 'Non payé', 900.00, 0.00),
(36, 20, NULL, '2025-12-01 23:08:35', '2025-12-04', NULL, 'Reçu', 'Non payé', 3500.00, 0.00),
(37, 21, NULL, '2025-12-04 14:39:28', '2025-12-07', NULL, 'Reçu', 'Payé', 2500.00, 0.00),
(38, 21, NULL, '2025-12-04 15:13:03', '2025-12-07', '2025-12-04 15:27:03', 'Retiré', 'Payé', 5000.00, 0.00);

-- --------------------------------------------------------

--
-- Structure de la table `depenses`
--

DROP TABLE IF EXISTS `depenses`;
CREATE TABLE IF NOT EXISTS `depenses` (
  `id_depense` int NOT NULL AUTO_INCREMENT,
  `id_utilisateur` int DEFAULT NULL COMMENT 'Qui a enregistré la dépense ?',
  `libelle` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL,
  `montant` decimal(10,2) NOT NULL,
  `date_depense` date NOT NULL,
  `categorie` enum('Loyer','Salaire','Fournitures','Electricité/Eau','Autre') COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id_depense`),
  KEY `idx_date_depense` (`date_depense`),
  KEY `fk_depenses_utilisateurs` (`id_utilisateur`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Déchargement des données de la table `depenses`
--

INSERT INTO `depenses` (`id_depense`, `id_utilisateur`, `libelle`, `montant`, `date_depense`, `categorie`) VALUES
(9, NULL, 'savon', 500.00, '2025-12-01', 'Autre');

-- --------------------------------------------------------

--
-- Structure de la table `lignes_commande`
--

DROP TABLE IF EXISTS `lignes_commande`;
CREATE TABLE IF NOT EXISTS `lignes_commande` (
  `id_ligne` int NOT NULL AUTO_INCREMENT,
  `id_commande` int NOT NULL,
  `id_tarif` int NOT NULL COMMENT 'Lien vers le tarif (ex: Chemise/Lavage)',
  `description_ligne` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'Note spécifique (ex: Tâche de vin sur la manche)',
  `quantite` int NOT NULL DEFAULT '1',
  `prix_unitaire_facture` decimal(10,2) NOT NULL COMMENT 'Prix au moment de la vente (ne doit pas changer si le tarif change)',
  PRIMARY KEY (`id_ligne`),
  KEY `idx_id_commande` (`id_commande`),
  KEY `fk_lignes_tarifs` (`id_tarif`)
) ENGINE=InnoDB AUTO_INCREMENT=34 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Déchargement des données de la table `lignes_commande`
--

INSERT INTO `lignes_commande` (`id_ligne`, `id_commande`, `id_tarif`, `description_ligne`, `quantite`, `prix_unitaire_facture`) VALUES
(28, 34, 20, NULL, 1, 1250.00),
(29, 35, 22, NULL, 3, 300.00),
(30, 36, 20, NULL, 2, 1250.00),
(31, 36, 34, NULL, 1, 1000.00),
(32, 37, 28, NULL, 2, 1250.00),
(33, 38, 24, NULL, 4, 1250.00);

-- --------------------------------------------------------

--
-- Structure de la table `paiements`
--

DROP TABLE IF EXISTS `paiements`;
CREATE TABLE IF NOT EXISTS `paiements` (
  `id_paiement` int NOT NULL AUTO_INCREMENT,
  `id_commande` int NOT NULL,
  `montant` decimal(10,2) NOT NULL,
  `methode_paiement` enum('Espèces','Mobile Money','Carte') COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT 'Espèces',
  `date_paiement` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `id_utilisateur` int DEFAULT NULL COMMENT 'Quel employé a encaissé ?',
  PRIMARY KEY (`id_paiement`),
  KEY `idx_id_commande` (`id_commande`),
  KEY `fk_paiements_utilisateurs` (`id_utilisateur`)
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Déchargement des données de la table `paiements`
--

INSERT INTO `paiements` (`id_paiement`, `id_commande`, `montant`, `methode_paiement`, `date_paiement`, `id_utilisateur`) VALUES
(10, 34, 1000.00, 'Espèces', '2025-12-01 20:14:52', NULL),
(11, 34, 250.00, 'Espèces', '2025-12-01 20:15:19', NULL),
(12, 38, 5000.00, 'Espèces', '2025-12-04 15:14:07', NULL),
(13, 37, 2500.00, 'Espèces', '2025-12-04 15:14:18', NULL);

-- --------------------------------------------------------

--
-- Structure de la table `parametres_app`
--

DROP TABLE IF EXISTS `parametres_app`;
CREATE TABLE IF NOT EXISTS `parametres_app` (
  `id` int NOT NULL,
  `nom_entreprise` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `adresse` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `telephone` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `email` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `message_recu` text COLLATE utf8mb4_unicode_ci,
  PRIMARY KEY (`id`)
) ENGINE=MyISAM DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Déchargement des données de la table `parametres_app`
--

INSERT INTO `parametres_app` (`id`, `nom_entreprise`, `adresse`, `telephone`, `email`, `message_recu`) VALUES
(1, 'Pressing Reference', 'Secteur 29', '00 00 00 00', 'contact@pressing.com', 'Merci de votre confiance ! A bientôt.');

-- --------------------------------------------------------

--
-- Structure de la table `services`
--

DROP TABLE IF EXISTS `services`;
CREATE TABLE IF NOT EXISTS `services` (
  `id_service` int NOT NULL AUTO_INCREMENT,
  `nom_service` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  PRIMARY KEY (`id_service`),
  UNIQUE KEY `idx_nom_service_unique` (`nom_service`)
) ENGINE=InnoDB AUTO_INCREMENT=28 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Déchargement des données de la table `services`
--

INSERT INTO `services` (`id_service`, `nom_service`) VALUES
(26, 'Lavage'),
(27, 'Repassage');

-- --------------------------------------------------------

--
-- Structure de la table `stocks`
--

DROP TABLE IF EXISTS `stocks`;
CREATE TABLE IF NOT EXISTS `stocks` (
  `id_stock` int NOT NULL AUTO_INCREMENT,
  `nom_produit` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  `quantite_actuelle` decimal(10,2) NOT NULL DEFAULT '0.00' COMMENT 'DECIMAL pour les liquides/poudres (ex: 2.5 L)',
  `unite` varchar(20) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'ex: Litre, Kg, Unité',
  `seuil_alerte` decimal(10,2) NOT NULL DEFAULT '0.00',
  PRIMARY KEY (`id_stock`),
  UNIQUE KEY `idx_nom_produit_unique` (`nom_produit`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- --------------------------------------------------------

--
-- Structure de la table `tarifs`
--

DROP TABLE IF EXISTS `tarifs`;
CREATE TABLE IF NOT EXISTS `tarifs` (
  `id_tarif` int NOT NULL AUTO_INCREMENT,
  `id_article` int NOT NULL,
  `id_service` int NOT NULL,
  `prix_final` decimal(10,2) NOT NULL DEFAULT '0.00',
  PRIMARY KEY (`id_tarif`),
  UNIQUE KEY `idx_tarif_unique` (`id_article`,`id_service`) COMMENT 'Empêche un doublon (ex: 2 prix pour Chemise/Lavage)',
  KEY `fk_tarifs_services` (`id_service`)
) ENGINE=InnoDB AUTO_INCREMENT=42 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Déchargement des données de la table `tarifs`
--

INSERT INTO `tarifs` (`id_tarif`, `id_article`, `id_service`, `prix_final`) VALUES
(20, 27, 26, 1250.00),
(21, 22, 26, 300.00),
(22, 23, 26, 300.00),
(23, 25, 26, 1250.00),
(24, 26, 26, 1250.00),
(25, 29, 26, 1500.00),
(26, 28, 26, 1250.00),
(27, 30, 26, 1250.00),
(28, 31, 26, 1250.00),
(29, 32, 26, 1250.00),
(30, 33, 26, 1000.00),
(31, 34, 26, 2000.00),
(32, 35, 26, 5000.00),
(33, 36, 26, 300.00),
(34, 37, 26, 1000.00),
(35, 38, 26, 2000.00),
(36, 39, 26, 1500.00),
(37, 40, 26, 1000.00),
(38, 41, 26, 2000.00),
(39, 42, 26, 500.00),
(40, 43, 26, 5000.00),
(41, 24, 26, 300.00);

-- --------------------------------------------------------

--
-- Structure de la table `utilisateurs`
--

DROP TABLE IF EXISTS `utilisateurs`;
CREATE TABLE IF NOT EXISTS `utilisateurs` (
  `id_utilisateur` int NOT NULL AUTO_INCREMENT,
  `nom_utilisateur` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  `mot_de_passe` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT 'Doit être stocké hashé (ex: SHA-256)',
  `role` enum('Admin','Employe') COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT 'Employe',
  `actif` tinyint(1) NOT NULL DEFAULT '1' COMMENT 'Permet de désactiver un compte sans le supprimer',
  `date_creation` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_utilisateur`),
  UNIQUE KEY `idx_nom_utilisateur_unique` (`nom_utilisateur`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Déchargement des données de la table `utilisateurs`
--

INSERT INTO `utilisateurs` (`id_utilisateur`, `nom_utilisateur`, `mot_de_passe`, `role`, `actif`, `date_creation`) VALUES
(1, 'admin', 'admin@', 'Admin', 1, '2025-11-10 10:08:02'),
(4, 'sanon', 'sanon', 'Employe', 1, '2025-12-02 01:23:06');

--
-- Contraintes pour les tables déchargées
--

--
-- Contraintes pour la table `commandes`
--
ALTER TABLE `commandes`
  ADD CONSTRAINT `fk_commandes_clients` FOREIGN KEY (`id_client`) REFERENCES `clients` (`id_client`) ON DELETE RESTRICT ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_commandes_utilisateurs` FOREIGN KEY (`id_utilisateur`) REFERENCES `utilisateurs` (`id_utilisateur`) ON DELETE SET NULL ON UPDATE CASCADE;

--
-- Contraintes pour la table `depenses`
--
ALTER TABLE `depenses`
  ADD CONSTRAINT `fk_depenses_utilisateurs` FOREIGN KEY (`id_utilisateur`) REFERENCES `utilisateurs` (`id_utilisateur`) ON DELETE SET NULL ON UPDATE CASCADE;

--
-- Contraintes pour la table `lignes_commande`
--
ALTER TABLE `lignes_commande`
  ADD CONSTRAINT `fk_lignes_commandes` FOREIGN KEY (`id_commande`) REFERENCES `commandes` (`id_commande`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_lignes_tarifs` FOREIGN KEY (`id_tarif`) REFERENCES `tarifs` (`id_tarif`) ON DELETE RESTRICT ON UPDATE CASCADE;

--
-- Contraintes pour la table `paiements`
--
ALTER TABLE `paiements`
  ADD CONSTRAINT `fk_paiements_commandes` FOREIGN KEY (`id_commande`) REFERENCES `commandes` (`id_commande`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_paiements_utilisateurs` FOREIGN KEY (`id_utilisateur`) REFERENCES `utilisateurs` (`id_utilisateur`) ON DELETE SET NULL ON UPDATE CASCADE;

--
-- Contraintes pour la table `tarifs`
--
ALTER TABLE `tarifs`
  ADD CONSTRAINT `fk_tarifs_articles` FOREIGN KEY (`id_article`) REFERENCES `articles` (`id_article`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_tarifs_services` FOREIGN KEY (`id_service`) REFERENCES `services` (`id_service`) ON DELETE CASCADE ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
