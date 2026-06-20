; Aufgabe 1B - Problem
; Unterschied zu Teil A: Die Ziele sind jetzt Bezirke.
(define (problem sunshine-problem-b)
  (:domain sunshine-logistics-b)
  (:objects
    ; Lager
    warehouse1 warehouse2 warehouse3 warehouse4 warehouse5 - warehouse
    ; Bezirke
    spandau pankow lichtenberg neukoelln - district
    ; Pakete
    parcel1 parcel2 parcel3 parcel4
    parcel5 parcel6 parcel7 parcel8 - parcel
    ; LKWs
    truck1 truck2 - truck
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
    ; Startbezirk ist bei allen Paketen Spandau.
    (order-start parcel1 spandau)
    (order-start parcel2 spandau)
    (order-start parcel3 spandau)
    (order-start parcel4 spandau)
    (order-start parcel5 spandau)
    (order-start parcel6 spandau)
    (order-start parcel7 spandau)
    (order-start parcel8 spandau)
    ; Zielbezirke.
    ; parcel1,3,4,5 sollen in den Bezirk von warehouse2.
    (order-target parcel1 lichtenberg)
    (order-target parcel3 lichtenberg)
    (order-target parcel4 lichtenberg)
    (order-target parcel5 lichtenberg)
    ; parcel7 soll in den Bezirk von warehouse3.
    (order-target parcel7 pankow)
    ; parcel2,6,8 sollen in den Bezirk von warehouse4.
    (order-target parcel2 neukoelln)
    (order-target parcel6 neukoelln)
    (order-target parcel8 neukoelln)
  )
  (:goal (and
    ; Ziel: alle Pakete sind fertig geliefert.
    (delivered parcel1)
    (delivered parcel2)
    (delivered parcel3)
    (delivered parcel4)
    (delivered parcel5)
    (delivered parcel6)
    (delivered parcel7)
    (delivered parcel8)
  ))
)