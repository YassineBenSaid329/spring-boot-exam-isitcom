-- Use the database
USE exam_isitcom;

-- Insert sample Entreprise data
INSERT INTO entreprise (intitule, ville) VALUES
('TechCorp Solutions', 'Tunis'),
('Digital Innovations', 'Sfax'),
('Web Services Pro', 'Sousse'),
('Software House Tunisia', 'Tunis'),
('IT Consulting Group', 'Ariana');

-- Insert sample Employe data
INSERT INTO employe (nom, qualite, anciennete, entreprise_id) VALUES
-- Employees for TechCorp Solutions (id=1)
('Ahmed Ben Ali', 'Ingénieur Senior', 8, 1),
('Salma Trabelsi', 'Chef de Projet', 5, 1),
('Mohamed Hamdi', 'Développeur', 3, 1),
('Leila Mansour', 'Architecte Logiciel', 10, 1),

-- Employees for Digital Innovations (id=2)
('Youssef Gharbi', 'Développeur Full Stack', 4, 2),
('Amina Sassi', 'Designer UX/UI', 6, 2),
('Karim Mejri', 'Développeur Junior', 1, 2),

-- Employees for Web Services Pro (id=3)
('Fatma Bouaziz', 'Consultante Senior', 12, 3),
('Rami Khaled', 'Analyste Système', 7, 3),
('Nour Jlassi', 'Chef de Produit', 9, 3),

-- Employees for Software House Tunisia (id=4)
('Ines Mrad', 'Développeur Backend', 2, 4),
('Walid Slimani', 'DevOps Engineer', 5, 4),

-- Employees for IT Consulting Group (id=5)
('Sarra Benzarti', 'Scrum Master', 6, 5),
('Hichem Dridi', 'Développeur Frontend', 3, 5),
('Mariem Chemli', 'Business Analyst', 4, 5);