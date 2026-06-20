; Aufgabe 2A - Domain
(define (domain vhs-a)
  (:requirements :strips :typing :negative-preconditions)
  (:types
    teacher course day time room
  )
  (:predicates
    ; Diese Lehrperson darf diesen Kurs unterrichten.
    (can-teach ?t - teacher ?c - course)
    ; Raum ist in diesem Zeitfenster schon belegt.
    (busy-room ?r - room ?d - day ?time - time)
    ; Lehrperson ist in diesem Zeitfenster schon belegt.
    (busy-teacher ?t - teacher ?d - day ?time - time)
    ; Der Kurstyp wurde mindestens einmal eingeplant.
    (course-offered ?c - course)
    ; Das ist der eigentliche Eintrag im Stundenplan.
    (scheduled ?c - course ?t - teacher ?r - room ?d - day ?time - time)
  )
  (:action schedule-course
    :parameters (?t - teacher ?c - course ?r - room ?d - day ?time - time)
    :precondition (and
      ; Die Lehrperson muss den Kurs koennen.
      (can-teach ?t ?c)
      ; Raum und Lehrperson duerfen in diesem Slot noch nicht belegt sein.
      (not (busy-room ?r ?d ?time))
      (not (busy-teacher ?t ?d ?time))
    )
    :effect (and
      ; Der Kurs steht jetzt im Plan.
      (scheduled ?c ?t ?r ?d ?time)
      (course-offered ?c)
      ; Raum und Lehrperson sind danach fuer diesen Slot belegt.
      (busy-room ?r ?d ?time)
      (busy-teacher ?t ?d ?time)
    )
  )
)