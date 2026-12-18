# Release notes

Overzicht van wijzigingen per versie van de Samenwerkfunctionaliteit-plugin.

## 0.2.9

- ZonedDateTime aangepast naar OffsetDateTime voor getNotificaties. ZonedDateTime wordt niet altijd goed opgepakt door de API, OffsetDateTime zou dit moeten oplossen.
- Optie toegevoegd aan getNotificaties service-functie om items per pagina te bepalen.
- Bug-fix: de juiste query param werd niet gebruikt voor pagina bij getNotifications

## 0.2.2

Ondersteuning voor Valtimo 13.48.0.

## 0.1.3

Ondersteuning voor Valtimo 13.42.0.

## 0.1.2

Valtimo-versies worden niet langer afgedwongen op consumers van de plugin: de Valtimo dependency-BOM wordt nu alleen
tijdens compilatie en tests toegepast en niet meer gepubliceerd als afhankelijkheidsbeperking.
