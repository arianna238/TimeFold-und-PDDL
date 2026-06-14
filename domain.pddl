;Header and description

(define (domain domain_name)

;remove requirements that are not needed
(:requirements :strips :fluents :durative-actions :timed-initial-literals :typing :conditional-effects :negative-preconditions :duration-inequalities :equality)

(:types ;todo: enumerate types and their hierarchy here, e.g. car truck bus - vehicle
)

; un-comment following line if constants are needed
;(:constants )

(:predicates ;todo: define predicates here
)


(:functions ;todo: define numeric functions here
)

;define actions here

)


____________________________________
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
__________________________________________________________
; Aufgabe 1B - Domain
; Hier geht es nicht mehr nur um feste Lagerziele.
; Die Auftraege haben jetzt Start- und Zielbezirke.
(define (domain sunshine-logistics-b)
  (:requirements :strips :typing)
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
  ; LKW fahren.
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

____________________________________________________________________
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