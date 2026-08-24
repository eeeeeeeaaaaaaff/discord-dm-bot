# 🤖 Discord DM Bot - Java

Un bot Discord en Java pour envoyer des messages directs (DM) à tous les utilisateurs ou à tous les membres d'un serveur.

## 📋 Fonctionnalités

- ✅ **!dmall** - Envoie un DM à tous les utilisateurs du bot
- ✅ **!dmguild** - Envoie un DM à tous les membres d'un serveur
- ✅ **!help** - Affiche l'aide des commandes

## 🚀 Installation

### Prérequis
- Java 11 ou supérieur
- Maven
- Un token Discord

### Étapes

1. **Clone le dépôt:**
```bash
git clone https://github.com/eeeeeeeaaaaaaff/discord-dm-bot.git
cd discord-dm-bot
```

2. **Configure ton token Discord:**
```bash
cp .env.example .env
```
Ensuite, édite `.env` et ajoute ton token Discord.

3. **Compile et lance le bot:**
```bash
mvn clean package
java -jar target/dm-bot-1.0.jar
```

## 📌 Configuration

Dans `DMBot.java`, remplace `YOUR_USER_ID` par ton ID Discord pour autoriser seulement toi à utiliser les commandes admin.

Pour obtenir ton ID Discord:
1. Active le mode développeur dans Discord (Paramètres → Avancés → Mode développeur)
2. Fais un clic droit sur ton profil et clique "Copier l'ID utilisateur"

## 🔐 Sécurité

- **NE PARTAGE PAS** ton token Discord!
- Stocke le token dans un fichier `.env` (non commité)
- Utilise des variables d'environnement en production

## 📜 Licence

MIT
