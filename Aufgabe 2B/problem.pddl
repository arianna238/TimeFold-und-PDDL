; Aufgabe 2B - Problem
(define (problem vhs-b-problem)
  (:domain vhs-b)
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
    ; Wochenkapazitaeten aus der Aufgabenstellung.
    (= (capacity-left ahorn) 7)
    (= (capacity-left eiche) 5)
    (= (capacity-left birke) 4)
    (= (capacity-left kiefer) 5)
    ; Am Anfang ist noch kein Kurs geplant.
    (= (total-courses) 0)
  )
  ; Ziel fuer Teil B:
  ; Jeder Kurstyp soll vorkommen und es sollen alle 21 moeglichen
  ; Wochenkapazitaeten genutzt werden.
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