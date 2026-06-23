; Aufgabe 1A - Problem
; Hier steht der konkrete Fall aus der Aufgabenstellung.
(define (problem sunshine-problem-a)
  (:domain sunshine-logistics)
  (:objects
    ; Lager
    warehouse1 warehouse2 warehouse3 warehouse4 warehouse5 - location
    ; Pakete
    parcel1 parcel2 parcel3 parcel4
    parcel5 parcel6 parcel7 parcel8 - parcel
    ; LKWs
    truck1 truck2 - truck
    ; Mitarbeiter
    meyer berger schmitz fischer - driver
  )
  (:init
    ; LKWs starten im Hauptlager.
    (truck-at truck1 warehouse1)
    (truck-at truck2 warehouse1)
    (truck-empty truck1)
    (truck-empty truck2)
    ; Pakete starten auch im Hauptlager.
    (parcel-at parcel1 warehouse1)
    (parcel-at parcel2 warehouse1)
    (parcel-at parcel3 warehouse1)
    (parcel-at parcel4 warehouse1)
    (parcel-at parcel5 warehouse1)
    (parcel-at parcel6 warehouse1)
    (parcel-at parcel7 warehouse1)
    (parcel-at parcel8 warehouse1)
    ; Mitarbeiter starten auch dort.
    (driver-at meyer warehouse1)
    (driver-at berger warehouse1)
    (driver-at schmitz warehouse1)
    (driver-at fischer warehouse1)
    ; Fischer hat keinen LKW-Fuehrerschein, deshalb steht er hier nicht.
    (has-license meyer)
    (has-license berger)
    (has-license schmitz)
    ; Wege vom Hauptlager zu den anderen Lagern und zurueck.
    (road warehouse1 warehouse2)
    (road warehouse2 warehouse1)
    (road warehouse1 warehouse3)
    (road warehouse3 warehouse1)
    (road warehouse1 warehouse4)
    (road warehouse4 warehouse1)
    (road warehouse1 warehouse5)
    (road warehouse5 warehouse1)
  )
  (:goal (and
    ; Ziele aus der Aufgabenstellung
    (parcel-at parcel1 warehouse2)
    (parcel-at parcel3 warehouse2)
    (parcel-at parcel4 warehouse2)
    (parcel-at parcel5 warehouse2)
    ; parcel7 nach warehouse3
    (parcel-at parcel7 warehouse3)
    ; parcel2, parcel6 und parcel8 nach warehouse4
    (parcel-at parcel2 warehouse4)
    (parcel-at parcel6 warehouse4)
    (parcel-at parcel8 warehouse4)
  ))
)