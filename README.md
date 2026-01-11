# Projet DataFlight - Catch me if you can!

## Prérequis
* [cite_start]**Java** : Version 11 minimum (développé sous Java 16)[cite: 83].
* **Bibliothèques** : 
    * [cite_start]**JavaFX** (modules controls et graphics).
    * [cite_start]**javax.json** (pour le traitement des flux de données de l'API)[cite: 330].

## Installation et Configuration

### Structure du projet
[cite_start]Pour le bon fonctionnement des chargements de fichiers, respectez l'arborescence suivante[cite: 89, 212]:
```text
.
├── src/                  # Classes Java (Interface, World, Aeroport, etc.)
├── data/                 # Ressources
│   ├── earth.png         # Texture du globe
│   └── airport-codes_no_comma.csv
├── lib/                  # Bibliothèques externes (.jar)
└── README.md
