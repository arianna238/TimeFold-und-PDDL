; Aufgabe 1C - Problem
; Neu: truck3 kommt dazu und alle Trucks haben Kilometerstaende.
(define (problem sunshine-problem-c)
  (:domain sunshine-logistics-c)
  (:objects
    ; Lager
    warehouse1 warehouse2 warehouse3 warehouse4 warehouse5 - warehouse
    ; Bezirke
    spandau pankow lichtenberg neukoelln - district
    ; Pakete
    parcel1 parcel2 parcel3 parcel4
    parcel5 parcel6 parcel7 parcel8 - parcel
    ; Jetzt gibt es drei LKWs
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
    ; LKWs starten im Hauptlager.
    (truck-at truck1 warehouse1)
    (truck-at truck2 warehouse1)
    (truck-at truck3 warehouse1)
    (truck-empty truck1)
    (truck-empty truck2)
    (truck-empty truck3)
    ; Pakete starten auch im Hauptlager.
    (parcel-at parcel1 warehouse1)
    (parcel-at parcel2 warehouse1)
    (parcel-at parcel3 warehouse1)
    (parcel-at parcel4 warehouse1)
    (parcel-at parcel5 warehouse1)
    (parcel-at parcel6 warehouse1)
    (parcel-at parcel7 warehouse1)
    (parcel-at parcel8 warehouse1)
    ; Am Anfang ist noch kein Paket fertig.
    (undelivered parcel1)
    (undelivered parcel2)
    (undelivered parcel3)
    (undelivered parcel4)
    (undelivered parcel5)
    (undelivered parcel6)
    (undelivered parcel7)
    (undelivered parcel8)
    ; Mitarbeiter starten auch im Hauptlager.
    (driver-at meyer warehouse1)
    (driver-at berger warehouse1)
    (driver-at schmitz warehouse1)
    (driver-at fischer warehouse1)
    ; Fischer hat keinen LKW-Fuehrerschein.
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
    ; Beispiel-Entfernungen.
    ; Da keine echten Kilometer in der Aufgabe stehen, setze ich einfache Werte.
    (= (distance warehouse1 warehouse2) 10)
    (= (distance warehouse2 warehouse1) 10)
    (= (distance warehouse1 warehouse3) 14)
    (= (distance warehouse3 warehouse1) 14)
    (= (distance warehouse1 warehouse4) 12)
    (= (distance warehouse4 warehouse1) 12)
    (= (distance warehouse1 warehouse5) 12)
    (= (distance warehouse5 warehouse1) 12)
    ; Kilometerstaende aus der Aufgabenstellung.
    (= (mileage truck1) 14725)
    (= (mileage truck2) 14690)
    (= (mileage truck3) 150)
    ))
