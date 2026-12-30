# ebank-ms-app
1. création module customer-service
2. Création de la classe Customer 
2. création de l'interface customer repository 
3. création classe CustomerService avec ses méthodes 
4. Création Controler CustomerRestController avec navigation et methodes
5. insertion de customers dans la base de donnée
6. test customers/
![img.png](img.png)
7. test http://localhost:8056/swagger-ui/index.html
![img_1.png](img_1.png)
8. création d'un nouveau module:ebank-service
9. création bankaccount 
10. création de l'interface BankAccountRepository
12. création de la classe EbankService avec ses méthodes
13. création du contrôleur EbankRestController
14. création de EbankServiceApplication avec l'insertion des comptes
15. configuration des fichiers application.properties
16. test GET and POST http://localhost:8057/swagger-ui.html 
![img_2.png](img_2.png)
![img_3.png](img_3.png)
17. création du module gateway-service
18. configuration du routage statique dans application.yml (port 9999, routes /customers/** et /accounts/**)
19. équivalent en application.properties
20. test via la gateway : http://localhost:9999/customers et http://localhost:9999/accounts
![img_4.png](img_4.png)
21. accès a la plateforme eureka 
![img_5.png](img_5.png)
22. contact d'un service via le gateway et recupération customer avec id 
![img_6.png](img_6.png)
23. test avec tous les services joignables et avec un service injoignable
![img_7.png](img_7.png)
![img_8.png](img_8.png)
24. premiere communication avec le chatbot 
![img_9.png](img_9.png)
![img_10.png](img_10.png)
25. instauration de la mémoire 
![img_11.png](img_11.png)
26. séparation de l'agent et du contrôleur : la classe EbankAIAgent communique avec le LLM (Gemini), le contrôleur ne fait que recevoir la requête. La capture montre que le chatbot répond toujours à « Bonjour » après cette séparation
![img_12.png](img_12.png)
27. exposition de customer-service en serveur MCP (annotations @McpTool et @McpToolParam, protocole STREAMABLE) et connexion du chatbot en client MCP. La capture montre le chatbot qui appelle le tool getAllCustomers et affiche les vrais clients de la base
![img_13.png](img_13.png)
28. ajout d'un client en langage naturel. La capture montre le chatbot qui appelle le tool saveCustomer : le client Awa est créé avec l'ID 4
![img_14.png](img_14.png)
29. recherche d'un client par son ID. La capture montre le chatbot qui retrouve le nom du client numéro 3
![img_15.png](img_15.png)
30. ajout d'un prompt système pour limiter le chatbot aux clients et aux comptes bancaires. La capture montre qu'il refuse de répondre à « Je veux manger », une question hors sujet
![img_16.png](img_16.png)
31. exposition de ebank-service en serveur MCP. La capture montre la liste des comptes bancaires obtenue avec le tool getAllBankAccounts
![img_17.png](img_17.png)
32. filtrage et mise en forme par le chatbot. La capture montre uniquement les comptes du client numéro 1, sous forme de tableau
![img_18.png](img_18.png)
33. ajout d'un compte bancaire en langage naturel. La capture montre la création d'un compte SAVING_ACCOUNT de 4000 pour le client numéro 2
![img_19.png](img_19.png)
34. vérification directe dans ebank-service : http://localhost:8057/accounts. La capture montre que le compte de 4000 ajouté par le chatbot est bien enregistré (dernier élément de la liste)
![img_20.png](img_20.png)
35. accès au chatbot à travers la gateway, avec une réponse en texte simple (produces = TEXT_PLAIN) : http://localhost:9999/EBANK-BOT/chat?query=liste des comptes bancaires. La capture montre la liste des comptes, avec le nouveau compte
![img_21.png](img_21.png)
36. liste des clients à travers la gateway : http://localhost:9999/EBANK-BOT/chat?query=liste des clients. La capture montre les 4 clients, y compris Awa ajoutée par le chatbot
![img_22.png](img_22.png)
37. connexion du chatbot à Discord (classe DiscordBot, token dans secrets.properties). La capture montre le bot ajouté à mon serveur Discord, qui répond à « liste des clients » avec les clients de la base
![img_23.png](img_23.png)
38. connexion du chatbot à Telegram (classe TelegramBot, bot créé avec BotFather). La capture montre la même question posée au bot Telegram. Il n'y a plus que 3 clients, car la base en mémoire est recréée à chaque redémarrage : Awa, ajoutée à l'étape 28, n'y est plus
![img_24.png](img_24.png)
39. création du front end angular-front (Angular 21, Bootstrap). Pour le lancer : npm install puis npm start dans le dossier angular-front, et ouvrir http://localhost:4200. J'ai aussi autorisé le CORS dans la gateway pour que l'application Angular puisse l'appeler
40. page Comptes : la capture montre la liste des comptes, récupérée dans ebank-service à travers la gateway
![img_25.png](img_25.png)
41. formulaire d'ajout d'un compte avec Signal Forms (nouveauté d'Angular 21). La capture montre la validation : le solde de 500 est refusé car le minimum est 1000, et le bouton Enregistrer est désactivé
![img_26.png](img_26.png)
42. page Clients : la capture montre la liste des clients, récupérée dans customer-service à travers la gateway
![img_27.png](img_27.png)
43. page Chatbot : la réponse arrive en streaming (nouvel endpoint /chatStream dans ebank-bot) et le markdown est mis en forme avec ngx-markdown. La capture montre les comptes du client 1 sous forme de tableau
![img_28.png](img_28.png)
44. ajout d'un compte depuis la page Chatbot. La capture montre le compte CURRENT_ACCOUNT de 3400 créé pour le client 1
![img_29.png](img_29.png)
