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
  )
  ; Ziel fuer Teil A:
  ; Jeder Kurstyp soll mindestens einmal angeboten werden.
  (:goal (and
    (course-offered edv01)
    (course-offered edv02)
    (course-offered webdesign)
    (course-offered malerei)
    (course-offered tonformen)
  ))
)