; Aufgabe 2A - Problem
(define (problem vhs-a-problem)
  (:domain vhs-a)

  (:objects
    ahorn eiche birke kiefer - teacher
    edv01 edv02 webdesign malerei tonformen - course
    montag dienstag mittwoch donnerstag freitag - day
    vormittag nachmittag - time
    raum01 raum02 raum03 raum04 - room
  )

  (:init
    ; Wer kann welchen Kurs unterrichten?
    (can-teach ahorn edv01)
    (can-teach ahorn edv02)
    (can-teach eiche edv02)
    (can-teach eiche webdesign)
    (can-teach birke webdesign)
    (can-teach birke malerei)
    (can-teach kiefer malerei)
    (can-teach kiefer tonformen)

    ; Geeignete Raeume
    (room-suitable-for raum01 edv01)
    (room-suitable-for raum01 edv02)
    (room-suitable-for raum02 edv01)
    (room-suitable-for raum02 edv02)
    (room-suitable-for raum02 webdesign)
    (room-suitable-for raum03 webdesign)
    (room-suitable-for raum03 malerei)
    (room-suitable-for raum04 malerei)
    (room-suitable-for raum04 tonformen)

    ; Zu Beginn hat keine Lehrperson an einem Tag Kurse
    (teacher-day-free ahorn montag)
    (teacher-day-free ahorn dienstag)
    (teacher-day-free ahorn mittwoch)
    (teacher-day-free ahorn donnerstag)
    (teacher-day-free ahorn freitag)

    (teacher-day-free eiche montag)
    (teacher-day-free eiche dienstag)
    (teacher-day-free eiche mittwoch)
    (teacher-day-free eiche donnerstag)
    (teacher-day-free eiche freitag)

    (teacher-day-free birke montag)
    (teacher-day-free birke dienstag)
    (teacher-day-free birke mittwoch)
    (teacher-day-free birke donnerstag)
    (teacher-day-free birke freitag)

    (teacher-day-free kiefer montag)
    (teacher-day-free kiefer dienstag)
    (teacher-day-free kiefer mittwoch)
    (teacher-day-free kiefer donnerstag)
    (teacher-day-free kiefer freitag)
  )

  ; Ziel fuer Teil A:
  ; Jeder Kurstyp soll mindestens einmal angeboten werden.
  ; Das ist bewusst eine minimale Zielsetzung fuer den ersten Schritt.
  (:goal (and
    (course-offered edv01)
    (course-offered edv02)
    (course-offered webdesign)
    (course-offered malerei)
    (course-offered tonformen)
  ))
)