; Aufgabe 1C - Problem
; Neu: truck3 kommt dazu und alle Trucks haben Kilometerstaende
(define (problem sunshine-problem-c)
  (:domain sunshine-logistics-c)
    (:requirements :action-costs)
  (:objects
    ; Lager
    warehouse1 warehouse2 warehouse3 warehouse4 warehouse5 - warehouse
    ; Bezirke
    spandau pankow lichtenberg neukoelln - district
    ; Pakete
    parcel1 parcel2 parcel3 parcel4 parcel5 parcel6 parcel7 parcel8 - parcel
    ; Jetzt gibt es drei LKWs.
    truck1 truck2 truck3 - truck
    ; Mitarbeiter
    meyer berger schmitz fischer - driver
  )
  (:init
    ; Aktuelle Lagerstruktur
    (warehouse-in-district warehouse1 spandau)
    (warehouse-in-district warehouse2 lichtenberg)
    (warehouse-in-district warehouse3 pankow)
    (warehouse-in-district warehouse4 neukoelln)
    (warehouse-in-district warehouse5 neukoelln)
    ; LKWs starten im Hauptlager
    (truck-at truck1 warehouse1)
    (truck-at truck2 warehouse1)
    (truck-at truck3 warehouse1)
    (truck-empty truck1)
    (truck-empty truck2)
    (truck-empty truck3)
    ; Pakete starten auch im Hauptlager
    (parcel-at parcel1 warehouse1)
    (parcel-at parcel2 warehouse1)
    (parcel-at parcel3 warehouse1)
    (parcel-at parcel4 warehouse1)
    (parcel-at parcel5 warehouse1)
    (parcel-at parcel6 warehouse1)
    (parcel-at parcel7 warehouse1)
    (parcel-at parcel8 warehouse1)
    ; Am Anfang ist kein Paket fertig
    (undelivered parcel1)
    (undelivered parcel2)
    (undelivered parcel3)
    (undelivered parcel4)
    (undelivered parcel5)
    (undelivered parcel6)
    (undelivered parcel7)
    (undelivered parcel8)
    ; Mitarbeiter starten auch im Hauptlager
    (driver-at meyer warehouse1)
    (driver-at berger warehouse1)
    (driver-at schmitz warehouse1)
    (driver-at fischer warehouse1)
    ; Fischer hat keinen LKW-Fuehrerschein
    (has-license meyer)
    (has-license berger)
    (has-license schmitz)
    ; Wege vom Hauptlager zu den anderen Lagern und zurueck
    (road warehouse1 warehouse2)
    (road warehouse2 warehouse1)
    (road warehouse1 warehouse3)
    (road warehouse3 warehouse1)
    (road warehouse1 warehouse4)
    (road warehouse4 warehouse1)
    (road warehouse1 warehouse5)
    (road warehouse5 warehouse1)
    ; Beispiel-Entfernungen
    ; Es stehen keine echten Kilometer in der Aufgabe stehen -> deswegen einfache Werte
    (= (distance warehouse1 warehouse2) 10)
    (= (distance warehouse2 warehouse1) 10)
    (= (distance warehouse1 warehouse3) 14)
    (= (distance warehouse3 warehouse1) 14)
    (= (distance warehouse1 warehouse4) 12)
    (= (distance warehouse4 warehouse1) 12)
    (= (distance warehouse1 warehouse5) 16)
    (= (distance warehouse5 warehouse1) 16)
    ; Startbezirk: alle Pakete starten in Spandau
    (order-start parcel1 spandau)
    (order-start parcel2 spandau)
    (order-start parcel3 spandau)
    (order-start parcel4 spandau)
    (order-start parcel5 spandau)
    (order-start parcel6 spandau)
    (order-start parcel7 spandau)
    (order-start parcel8 spandau)
    ; Zielbezirke aus der Aufgabenstellung
    (order-target parcel1 lichtenberg)
    (order-target parcel3 lichtenberg)
    (order-target parcel4 lichtenberg)
    (order-target parcel5 lichtenberg)
    (order-target parcel7 pankow)
    (order-target parcel2 neukoelln)
    (order-target parcel6 neukoelln)
    (order-target parcel8 neukoelln)
    ; Einfache Aufteilung
    ; truck3 ist neu und soll deshalb den groessten Teil fahren
    ; truck1 und truck2 bekommen jeweils ein Paket, damit sie nicht komplett
    ; ungenutzt bleiben
    (assigned parcel1 truck3)
    (assigned parcel2 truck3)
    (assigned parcel3 truck3)
    (assigned parcel4 truck3)
    (assigned parcel5 truck3)
    (assigned parcel7 truck3)
    (assigned parcel6 truck2)
    (assigned parcel8 truck1)
    ; Kilometerstaende aus der Aufgabenstellung
    (= (mileage truck1) 14725)
    (= (mileage truck2) 14690)
    (= (mileage truck3) 150)
    ; Kleine Strafkosten zur LKW-Auswahl
    ; truck1 hat die meisten Kilometer, truck3 die wenigsten
    (= (truck-cost truck1) 3)
    (= (truck-cost truck2) 2)
    (= (truck-cost truck3) 1)
    ; Anfangswert fuer die Optimierung
    (= (total-cost) 0)
  )
  (:goal (and
    (delivered parcel1)
    (delivered parcel2)
    (delivered parcel3)
    (delivered parcel4)
    (delivered parcel5)
    (delivered parcel6)
    (delivered parcel7)
    (delivered parcel8)
  ))
  ; Der Planner soll kurze Fahrten bevorzugen
  ; Durch truck-cost wird truck3 etwas attraktiver als die alten LKWs
  (:metric minimize (total-cost))
)