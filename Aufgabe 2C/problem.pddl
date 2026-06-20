; Aufgabe 2C - Problem
(define (problem vhs-c-problem)
  (:domain vhs-c)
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
    ; Wochenkapazitaeten wie in Teil B.
    (= (capacity-left ahorn) 7)
    (= (capacity-left eiche) 5)
    (= (capacity-left birke) 4)
    (= (capacity-left kiefer) 5)
    (= (total-courses) 0)
    ; Verfuegbarkeit:
    ; Ahorn und Eiche koennen vormittags und nachmittags.
    ; Birke kann nur vormittags.
    ; Kiefer kann nur nachmittags.
    (available ahorn vormittag)
    (available ahorn nachmittag)
    (available eiche vormittag)
    (available eiche nachmittag)
    (available birke vormittag)
    (available kiefer nachmittag)
  )
  ; Ziel fuer Teil C:
  ; Jeder Kurstyp soll vorkommen. Trotz Teilzeit sollen wieder
  ; alle 21 moeglichen Kurse geplant werden.
  (:goal (and
    (course-offered edv01)
    (course-offered edv02)
    (course-offered webdesign)
    (course-offered malerei)
    (course-offered tonformen)
    (>= (total-courses) 21)
  ))
  ; Falls der Planner Optimierung nutzt, bevorzugt er mehr Kurse.
  (:metric maximize (total-courses))
)
