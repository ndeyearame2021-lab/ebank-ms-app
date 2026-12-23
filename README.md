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