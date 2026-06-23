; Aufgabe 1C - Domain
; Ich nehme Teil B als Grundlage.
; Neu sind Kilometerstaende, Entfernungen und ein dritter LKW.
(define (domain sunshine-logistics-c)
  (:requirements :strips :typing :fluents)
  (:types
    warehouse district parcel truck driver
  )
  (:predicates
    ; Position vom LKW
    (truck-at ?t - truck ?w - warehouse)
    ; Position vom Paket
    (parcel-at ?p - parcel ?w - warehouse)
    ; Paket liegt im LKW
    (parcel-in ?p - parcel ?t - truck)
    ; LKW ist leer
    (truck-empty ?t - truck)
    ; Verbindung zwischen zwei Lagern
    (road ?from - warehouse ?to - warehouse)
    ; Position vom Fahrer
    (driver-at ?d - driver ?w - warehouse)
    ; Fahrer darf LKW fahren
    (has-license ?d - driver)
    ; Zuordnung: welches Lager liegt in welchem Bezirk?
    (warehouse-in-district ?w - warehouse ?d - district)
    ; Start- und Zielbezirk vom Paket
    (order-start ?p - parcel ?d - district)
    (order-target ?p - parcel ?d - district)
    ; Paket ist noch offen
    (undelivered ?p - parcel)
    ; Paket ist fertig geliefert
    (delivered ?p - parcel)
  )
  (:functions
    ; Kilometerstand vom LKW
    (mileage ?t - truck)
    ; Entfernung zwischen zwei Lagern
    (distance ?from - warehouse ?to - warehouse)
    ; Kleine Zusatzkosten pro Fahrt.
    ; Alte LKWs bekommen hoehere Kosten als der neue LKW.
    (truck-cost ?t - truck)
    ; Gesamtwert, den der Planner minimieren soll
    (total-cost)
  )
  ; LKW fahren.
  ; Bei jeder Fahrt wird der Kilometerstand erhoeht.
  (:action drive
    :parameters (?t - truck ?d - driver ?from - warehouse ?to - warehouse)
    :precondition (and
      (truck-at ?t ?from)
      (driver-at ?d ?from)
      (has-license ?d)
      (road ?from ?to)
    )
    :effect (and
      (not (truck-at ?t ?from))
      (truck-at ?t ?to)
      (not (driver-at ?d ?from))
      (driver-at ?d ?to)
      ; Kilometerstand wird um die gefahrene Strecke erhoeht.
      (increase (mileage ?t) (distance ?from ?to))
      ; total-cost enthaelt Strecke und eine kleine LKW-Bewertung.
      (increase (total-cost) (distance ?from ?to))
      (increase (total-cost) (truck-cost ?t))
    )
  )
  ; Paket laden.
  ; Es darf in einem Lager vom richtigen Startbezirk geladen werden.
  (:action load
    :parameters (?p - parcel ?t - truck ?w - warehouse ?start - district)
    :precondition (and
      (undelivered ?p)
      (parcel-at ?p ?w)
      (truck-at ?t ?w)
      (truck-empty ?t)
      (warehouse-in-district ?w ?start)
      (order-start ?p ?start)
    )
    :effect (and
      (not (parcel-at ?p ?w))
      (parcel-in ?p ?t)
      (not (truck-empty ?t))
    )
  )
  ; Paket ausladen.
  ; Es zaehlt als geliefert, wenn das Lager im Zielbezirk liegt.
  (:action unload
    :parameters (?p - parcel ?t - truck ?w - warehouse ?target - district)
    :precondition (and
      (parcel-in ?p ?t)
      (truck-at ?t ?w)
      (warehouse-in-district ?w ?target)
      (order-target ?p ?target)
    )
    :effect (and
      (not (parcel-in ?p ?t))
      (parcel-at ?p ?w)
      (truck-empty ?t)
      (not (undelivered ?p))
      (delivered ?p)
    )
  )
)