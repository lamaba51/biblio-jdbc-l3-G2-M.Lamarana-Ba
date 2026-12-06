INSERT INTO category (label) VALUES
                                 ('Informatique'), ('Mathématiques'), ('Physique'), ('Littérature'), ('Histoire');

INSERT INTO author (last_name, first_name, nationality) VALUES
                                                            ('Gaye', 'Abdoulaye', 'Sénégalaise'),
                                                            ('Diop', 'Birago', 'Sénégalaise'),
                                                            ('Turing', 'Alan', 'Britannique'),
                                                            ('Knuth', 'Donald', 'Américaine'),
                                                            ('Cormen', 'Thomas', 'Américaine');

INSERT INTO book (isbn, title, publication_year, publisher, page_count, total_copies, available_copies, category_id, author_id) VALUES
                                                                                                                                    ('978-001', 'Algorithmes', 1990, 'Dunod', 450, 3, 3, 1, 4),
                                                                                                                                    ('978-002', 'Structure de données', 2000, 'Pearson', 600, 2, 2, 1, 5),
                                                                                                                                    ('978-003', 'Introduction à Java', 2015, 'Eyrolles', 500, 4, 4, 1, 1),
                                                                                                                                    ('978-004', 'Physique quantique', 1980, 'PUF', 300, 1, 1, 3, 3),
                                                                                                                                    ('978-005', 'Une si longue lettre', 1979, 'NEA', 200, 5, 5, 4, 2);

INSERT INTO student (student_number, last_name, first_name, email, program, level) VALUES
                                                                                       ('ETU001', 'Ndiaye', 'Moussa', 'moussa@isi.sn', 'Génie Logiciel', 'L3'),
                                                                                       ('ETU002', 'Fall', 'Awa', 'awa@isi.sn', 'Génie Logiciel', 'L3'),
                                                                                       ('ETU003', 'Sarr', 'Ibrahima', 'ibrahima@isi.sn', 'Réseaux', 'M1');

INSERT INTO loan (student_id, book_id, loan_date, due_date, return_date) VALUES
                                                                             (1, 1, CURRENT_DATE, CURRENT_DATE + 14, NULL),
                                                                             (2, 2, CURRENT_DATE - 20, CURRENT_DATE - 5, NULL);