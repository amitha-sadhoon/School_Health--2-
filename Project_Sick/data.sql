INSERT INTO class (ClassName)
VALUES
  (1,'Math',2),
  (2,'Science',1),
  (3,'English',3),
  (4,'History',5),
  (5,'Geography',4),
  (6,'Art',6),
  (7,'Music',7),
  (8,'Physical Education',8),
  (9,'Computer Science',9);

INSERT INTO teacher (TeacherID,Name, Subject)
VALUES
  (1,'Teacher A', 'Math'),
  (2,'Teacher B', 'Science'),
  (3,'Teacher C', 'English'),
  (4,'Teacher D', 'History'),
  (5,'Teacher E', 'Geography'),
  (6,'Teacher F', 'Art'),
  (7,'Teacher G', 'Music'),
  (8,'Teacher H', 'Computer Science'),
  (9,'Teacher J', 'Language Arts');

INSERT INTO student (Name, DateOfBirth, Gender)
VALUES
  (1,'Student 1', '1995-03-12', 'M'),
  (2,'Student 2', '1998-07-25', 'F'),
  (3,'Student 3', '2000-11-08', 'M'),
  (4,'Student 4', '1997-04-15', 'F'),
  (5,'Student 5', '2002-09-22', 'M'),
  (6,'Student 6', '1999-01-30', 'F'),
  (7,'Student 7', '2001-06-18', 'M'),
  (8,'Student 8', '1996-12-05', 'F'),
  (9,'Student 9', '2003-08-10', 'M'),
  (10,'Student 10', '1994-05-27', 'F');
INSERT INTO Student_Class (StudentID, ClassID)
VALUES
  ((1, 1), (1, 2), (1, 3), (1, 4), (1, 5), (1, 6), (1, 7), (1, 8),
  (2, 2), (2, 3), (2, 4), (2, 5), (2, 6), (2, 7), (2, 8), (2, 9),
  (3, 2), (3, 3), (3, 1), (3, 5), (3, 6), (3, 7), (3, 8), (3, 10),
  (4, 2), (4, 3), (4, 1), (4, 5), (4, 4), (4, 7), (4, 8), (4, 10));
  
  INSERT INTO Sickness (SicknessName, Symptoms, Precautions)
VALUES
  (1,'Common Cold', 'Runny nose, cough, sore throat', 'Rest, fluids, over-the-counter medication'),
  (2,'Flu', 'Fever, body aches, fatigue', 'Rest, fluids, over-the-counter medication'),
  (3,'Stomach Flu', 'Diarrhea, vomiting, nausea', 'Hydration, avoid solid foods'),
  (4,'Headache', 'Pain in the head', 'Rest, over-the-counter pain relievers'),
  (5,'Allergy', 'Sneezing, itchy eyes, runny nose', 'Avoid allergens, antihistamines');

 INSERT INTO HealthRecord (StudentID, SicknessID)
VALUES
  (1, 1), (2, 2), (3, 3); 

INSERT INTO IllnessPeriod (HealthRecordID, DateOfIllness, RecoveryDate)
VALUES
  (1, '2023-11-15', '2023-11-22'),
  (2, '2023-12-05', '2023-12-12'),
  (3, '2024-01-10', '2024-01-17');

