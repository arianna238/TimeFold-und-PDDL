; Aufgabe 1A - Domain
; Ich habe das Modell einfach gehalten.
; Ein LKW nimmt immer nur ein Paket mit.
(define (domain sunshine-logistics)
  (:requirements :strips :typing)
  (:types
    location parcel truck driver
  )
  (:predicates
    ; Position vom LKW
    (truck-at ?t - truck ?l - location)
    ; Position vom Paket
    (parcel-at ?p - parcel ?l - location)
    ; Paket liegt im LKW
    (parcel-in ?p - parcel ?t - truck)
    ; LKW ist leer
    ; Das verhindert, dass ein LKW alle Pakete auf einmal laedt.
    (truck-empty ?t - truck)
    ; Verbindung zwischen zwei Orten
    (road ?from - location ?to - location)
    ; Position vom Fahrer
    (driver-at ?d - driver ?l - location)
    ; Fahrer darf LKW fahren
    (has-license ?d - driver)
  )
  ; LKW fahren.
  ; Fahrer und LKW muessen am selben Ort sein.
  (:action drive
    :parameters (?t - truck ?d - driver ?from - location ?to - location)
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
    )
  )
  ; Paket laden.
  ; Der LKW muss dafuer leer sein.
  (:action load
    :parameters (?p - parcel ?t - truck ?l - location)
    :precondition (and
      (parcel-at ?p ?l)
      (truck-at ?t ?l)
      (truck-empty ?t)
    )
    :effect (and
      (not (parcel-at ?p ?l))
      (parcel-in ?p ?t)
      (not (truck-empty ?t))
    )
  )
  ; Paket ausladen.
  ; Danach kann der LKW wieder ein neues Paket laden.
  (:action unload
    :parameters (?p - parcel ?t - truck ?l - location)
    :precondition (and
      (parcel-in ?p ?t)
      (truck-at ?t ?l)
    )
    :effect (and
      (not (parcel-in ?p ?t))
      (parcel-at ?p ?l)
      (truck-empty ?t)
    )
  )
)