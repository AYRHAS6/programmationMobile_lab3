## Application Android - Formulaire avec Intent

***Description***
------------------

Cette application Android démontre l'utilisation des Intents explicites et implicites pour la navigation entre activités et le partage de données. Elle permet à l'utilisateur de remplir un formulaire d'informations personnelles, de visualiser un récapitulatif, et de partager ces informations via d'autres applications.

***Architecture de l'Application***
-----------------------------------

L'application est composée de deux écrans principaux :

**1. MainActivity (Écran de formulaire)**

-Collecte les informations de l'utilisateur

-Valide les données saisies

-Transmet les données vers la deuxième activité

**2. SecondActivity (Écran de récapitulatif)**

-Affiche les informations reçues

-Permet de revenir au formulaire

-Permet de partager les informations via d'autres apps

 ***Flux de Navigation Complet***
 --------------------------------
##  Flux de Navigation Complet

```
┌─────────────────────────────────────────────────────────────┐
│                     DÉMARRAGE DE L'APP                      │
│                    MainActivity s'affiche                   │
└─────────────────────────────────────────────────────────────┘
                              ↓
┌─────────────────────────────────────────────────────────────┐
│              ÉTAPE 1 : Saisie du formulaire                 │
│  L'utilisateur remplit les champs :                        │
│  • Nom et Prénom (obligatoire)                             │
│  • Email (obligatoire + format valide)                     │
│  • Téléphone (optionnel)                                   │
│  • Adresse (optionnel)                                     │
│  • Ville (optionnel)                                       │
└─────────────────────────────────────────────────────────────┘
                              ↓
                    [Clic sur "Valider"]
                              ↓
┌─────────────────────────────────────────────────────────────┐
│           ÉTAPE 2 : Validation des données                  │
│                                                             │
│  Test 1 : Les champs Nom ET Email sont-ils remplis ?        │
│  ├─ NON →  Toast "Veuillez remplir Nom et Email"          │
│  │         → Reste sur MainActivity                         │
│  └─ OUI → Continue                                         │
│                                                             │
│  Test 2 : L'email a-t-il un format valide ?                 │
│  ├─ NON →  Toast "Email invalide"                         │
│  │         → Reste sur MainActivity                         │
│  └─ OUI → Continue                                         │
└─────────────────────────────────────────────────────────────┘
                              ↓
              SI Toutes les validations passées
                              ↓
┌─────────────────────────────────────────────────────────────┐
│         ÉTAPE 3 : Création de l'Intent explicite            │
│  • Création d'un Intent vers SecondActivity                │
│  • Ajout des 5 données en tant qu'extras :                 │
│    - "nom" → valeur saisie                                 │
│    - "email" → valeur saisie                               │
│    - "phone" → valeur saisie (peut être vide)              │
│    - "address" → valeur saisie (peut être vide)            │
│    - "city" → valeur saisie (peut être vide)               │
│  • Lancement de SecondActivity                             │
└─────────────────────────────────────────────────────────────┘
                              ↓
┌─────────────────────────────────────────────────────────────┐
│        ÉTAPE 4 : Affichage du récapitulatif                 │
│  SecondActivity :                                           │
│  • Récupère l'Intent                                       │
│  • Extrait les 5 valeurs via getStringExtra()              │
│  • Pour chaque valeur :                                    │
│    - Si vide ou null → remplace par "—"                    │
│    - Sinon → affiche la valeur                             │
│  • Construit le texte de récapitulatif                     │
│  • Affiche dans le TextView                                │
└─────────────────────────────────────────────────────────────┘
                              ↓
              L'utilisateur a 2 choix possibles
                              ↓
        ┌─────────────────────┴─────────────────────┐
        ↓                                           ↓
┌──────────────────┐                    ┌──────────────────────┐
│ Clic "Retour"    │                    │  Clic "Partager"     │
└──────────────────┘                    └──────────────────────┘
        ↓                                           ↓
┌──────────────────┐              ┌─────────────────────────────┐
│ SecondActivity   │              │ Création Intent implicite   │
│ se ferme         │              │ ACTION_SEND                 │
│ (finish())       │              │ Type: text/plain            │
└──────────────────┘              │ Données: le récapitulatif   │
        ↓                         └─────────────────────────────┘
┌──────────────────┐                           ↓
│ Retour à         │              ┌─────────────────────────────┐
│ MainActivity     │              │ Sélecteur d'apps s'affiche  │
└──────────────────┘              │ (WhatsApp, Email, SMS...)   │
        ↓                         └─────────────────────────────┘
┌──────────────────┐                           ↓
│ onResume()       │              ┌─────────────────────────────┐
│ est appelé       │              │ Utilisateur choisit une app │
└──────────────────┘              │ et partage les infos        │
        ↓                         └─────────────────────────────┘
┌──────────────────┐
│ TOUS les champs  │
│ sont vidés       │
│ automatiquement  │
└──────────────────┘
        ↓
  Prêt pour une
  nouvelle saisie
```

***Scénarios de Tests***

---------------------------------

### Test 1 : Champs obligatoires vides

++++++++++++++++++++++++++++++++++++++

Situation : L'utilisateur ne remplit pas le nom et/ou l'email.
Resultat: Un message Toast apparaît : "Veuillez remplir les champs: Nom et Email."

### Test 2 : Email au format invalide

+++++++++++++++++++++++++++++++++++++

 L'utilisateur remplit un email qui ne respecte pas le format standard:

Exemple 1 : ayagmail.com (pas de @)

Exemple 2 : aya@ (pas de domaine)

Exemple 3 : @gmail.com (pas d'identifiant)

Resultat: Un message Toast apparaît : "Email invalide."

![1](https://github.com/user-attachments/assets/f02847d0-9439-4400-8213-0920d481a603)


------> Ainsi , si l'utilisateur remplit tous les champs correctement il naviguera  vers SecondActivity 

![2](https://github.com/user-attachments/assets/75c58a6f-f549-4195-902f-b2833fc028ed)

![3](https://github.com/user-attachments/assets/62ecb368-1b39-415c-b60a-584ce95f890c)


### Test 3 : Fonction Partager

++++++++++++++++++++++++++++++

L'utilisateur veut partager le récapitulatif via une autre application, il remplit et valide le formulaire pour arriver au récapitulatif
puis il clique sur le bouton "Partager".

Un sélecteur d'applications s'affiche (Intent Chooser) et liste des apps disponibles : WhatsApp, Email, Messages, Telegram, etc.

Le titre du sélecteur est : "Partager via"

![4](https://github.com/user-attachments/assets/5a241d1b-dc86-4973-8bb7-74ea3420fc38)

 
