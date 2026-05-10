# SystemMonitor

Application Android pour apprendre les BroadcastReceivers.

## Fonctionnalites

- Detection du changement de mode avion (receiver dynamique)
- Detection du demarrage du telephone (receiver statique)
- Envoi et reception de broadcasts personnalises


## demo 




https://github.com/user-attachments/assets/44ddec1e-c769-4d84-b9f5-e8adf82a84b1


## Structure du projet

app/src/main/java/com/example/systemmonitor/
├── MainActivity.java          # Interface principale
├── FlightModeTracker.java     # Detecte mode avion
├── StartupReceiver.java       # Detecte demarrage
└── MessageReceiver.java       # Recoit broadcasts personnalises

## Installation

1. Ouvrir le projet dans Android Studio
2. Compiler et installer sur un telephone ou emulateur
3. API minimale: 24 (Android 7.0)

## Utilisation

1. Lancer l'application
2. Cliquer "Activer surveillance" pour detecter le mode avion
3. Aller dans Parametres > Activer/Desactiver mode avion
4. Un message s'affiche lors du changement
5. Cliquer "Envoyer signal test" pour tester le broadcast personnalise

## Test du demarrage

- Redemarrer l'emulateur ou le telephone
- Un message "Systeme demarre" apparait automatiquement

## Permissions

- RECEIVE_BOOT_COMPLETED : pour detecter le demarrage

## Auteur

 Salma laouy
