# 🧪 Automation BouletCorp

![Java](https://img.shields.io/badge/Java-17-orange?logo=java)
![Selenium](https://img.shields.io/badge/Selenium-WebDriver-43B02A?logo=selenium)
![Cucumber](https://img.shields.io/badge/Cucumber-BDD-23D96C?logo=cucumber)
![JUnit](https://img.shields.io/badge/JUnit-5-25A162?logo=junit5)
![Status](https://img.shields.io/badge/Status-En%20cours-yellow)

Projet de tests automatisés pour le site **BouletCorp**, basé sur **Selenium WebDriver**, **Cucumber (BDD)** et **JUnit 5**, suivant le pattern **Page Object**.

## 📁 Organisation du projet

```
automation-bouletcorp/
├── src/
│   └── test/java/classes/
│       ├── page_objects/
│       │   └── BouletCorpPage.java         # Page Object : locators + actions de la page d'accueil
│       ├── step_definitions/
│       │   └── BouletCorpStepDefinition.java # Steps Cucumber liées au scénario BouletCorp
│       └── utils/
│           ├── ConfigFileReader.java       # Lecture du fichier de configuration
│           └── Setup.java                  # Initialisation du driver Selenium
├── src/test/resources/
│   ├── config.properties                   # Données de test (ex. home.url)
│   └── features/
│       └── BouletCorp.feature               # Scénarios Gherkin
├── pom.xml                                 # Dépendances et configuration Maven
└── README-bouletcorp.md
```

## 🧭 Fonctionnalités testées

### Navigation vers la page "À propos"

- Ouvre la page d'accueil de BouletCorp
- Clique sur le lien "À propos"
- Vérifie que l'URL contient bien `/about`

### Widgets de réseaux sociaux (page d'accueil)

- Vérifie que l'ensemble des widgets sont affichés simultanément (`tous les widgets sont bien affichés`) :
  - Twitch
  - Mastodon
  - Instagram (compte 1)
  - Instagram (compte 2)
  - ArtStation
  - Les Nouilles Rampantes (Spotify)

🚧 **En cours de développement** : les steps individuelles par widget (`le widget twitch est bien affiché`, `le widget mastodon est bien affiché`, etc.) sont déclarées mais pas encore implémentées.

## ⚙️ Prérequis

- Java JDK installé
- Maven installé
- Navigateur Chrome + ChromeDriver compatible
- Un fichier `.properties` configuré avec la clé `home.url` pointant vers le site BouletCorp

## ▶️ Exécution des tests

### Depuis Eclipse
Clic droit sur le fichier `.feature` ou le Runner Cucumber → **Run As** → **Cucumber Feature** / **JUnit Test**

### Via Maven
```bash
mvn test
```

## 🌿 Stratégie de branches

| Branche | Rôle |
|---|---|
| `main` | Version stable, prête à être livrée |
| `develop` | Intégration des fonctionnalités en cours de développement |
| `feature/*` | Une branche par fonctionnalité (ex. `feature/widgets-individuels`) |
| `fix/*` | Correction de bug isolée |

**Workflow recommandé :**
```bash
git checkout develop
git pull
git checkout -b feature/nom-de-la-fonctionnalite
# ... développement + commits ...
git push -u origin feature/nom-de-la-fonctionnalite
```
Puis ouvrir une **Pull Request** vers `develop` sur GitHub pour revue avant fusion.

> ℹ️ Adaptez cette section aux branches réellement utilisées sur ce dépôt si elles diffèrent.

## 📌 À faire

- [ ] Implémenter les steps individuelles de vérification par widget (actuellement vides)
- [ ] Ajouter un scénario de test pour un widget non chargé (cas d'échec)
- [ ] Ajouter la vérification des liens de redirection de chaque widget (pas seulement leur affichage)
