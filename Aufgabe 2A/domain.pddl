; Aufgabe 2A - Domain
(define (domain vhs-a)
  (:requirements :strips :typing :negative-preconditions)

  (:types
    teacher course day time room
  )

  (:predicates
    ; Lehrperson darf diesen Kurs unterrichten
    (can-teach ?t - teacher ?c - course)

    ; Raum ist fuer diesen Kurstyp geeignet
    (room-suitable-for ?r - room ?c - course)

    ; Raum ist in diesem Zeitslot belegt
    (busy-room ?r - room ?d - day ?time - time)

    ; Lehrperson ist in diesem Zeitslot belegt
    (busy-teacher ?t - teacher ?d - day ?time - time)

    ; Zaehlt grob, wie viele Kurse eine Lehrperson an einem Tag schon hat
    (teacher-day-free ?t - teacher ?d - day)
    (teacher-day-one ?t - teacher ?d - day)
    (teacher-day-full ?t - teacher ?d - day)

    ; Kurstyp wurde mindestens einmal eingeplant
    (course-offered ?c - course)

    ; Eintrag im Stundenplan
    (scheduled ?c - course ?t - teacher ?r - room ?d - day ?time - time)
  )

  ; Erster Kurs einer Lehrperson an einem Tag
  (:action schedule-first-course
    :parameters (?t - teacher ?c - course ?r - room ?d - day ?time - time)
    :precondition (and
      (can-teach ?t ?c)
      (room-suitable-for ?r ?c)
      (teacher-day-free ?t ?d)
      (not (busy-room ?r ?d ?time))
      (not (busy-teacher ?t ?d ?time))
    )
    :effect (and
      (scheduled ?c ?t ?r ?d ?time)
      (course-offered ?c)
      (busy-room ?r ?d ?time)
      (busy-teacher ?t ?d ?time)

      (not (teacher-day-free ?t ?d))
      (teacher-day-one ?t ?d)
    )
  )

  ; Zweiter und letzter Kurs einer Lehrperson an einem Tag
  (:action schedule-second-course
    :parameters (?t - teacher ?c - course ?r - room ?d - day ?time - time)
    :precondition (and
      (can-teach ?t ?c)
      (room-suitable-for ?r ?c)
      (teacher-day-one ?t ?d)
      (not (teacher-day-full ?t ?d))
      (not (busy-room ?r ?d ?time))
      (not (busy-teacher ?t ?d ?time))
    )
    :effect (and
      (scheduled ?c ?t ?r ?d ?time)
      (course-offered ?c)
      (busy-room ?r ?d ?time)
      (busy-teacher ?t ?d ?time)

      (not (teacher-day-one ?t ?d))
      (teacher-day-full ?t ?d)
    )
  )
)