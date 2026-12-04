# TP 01

## 2. Les dépendances dans le pom.xml

| artifactId | scope |
| ------ | ------ |
| spring-boot-starter-actuator |         |
| spring-boot-starter-webmvc | runtime |
 | spring-boot-starter-actuator-test| test |
| spring-boot-starter-webmvc-test| test |
| spring-boot-maven-plugin|         |

2 dépendance ont une balise version. Les dépendances qui n'ont pas de balises versions s'appuie sur celle du parent.

## 4. Test de base
Le test générer automatiquement permet de tester si l'application se build correctement.

[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 4.838 s -- in org.sebsy.bestioles.BestiolesApplicationTests
[INFO]
[INFO] Results:
[INFO]
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0
[INFO]
[INFO]
[INFO] --- jar:3.5.1:jar (default-jar) @ bestioles ---

[INFO] Replacing main artifact C:\$Bureau\Sup de Vinci\D41 - JAVA\bestioles\target\bestioles-0.0.1-SNAPSHOT.jar with repackaged archive, adding nested dependencies in BOOT-INF/.
[INFO] The original artifact has been renamed to C:\$Bureau\Sup de Vinci\D41 - JAVA\bestioles\target\bestioles-0.0.1-SNAPSHOT.jar.original
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  15.495 s
[INFO] Finished at: 2026-12-02T11:39:14+01:00
[INFO] ------------------------------------------------------------------------

## 5. Lancement de l'application

Started BestiolesApplication in 2.597 seconds (process running for 3.106)

## 6. sonde de santé
{"groups":["liveness","readiness"],"status":"UP"}

## 7. HelloController
@RestController
class HelloController {
@GetMapping("/hello")
String hello(@RequestParam(defaultValue = "monde") String name) {
return "Bonjour, " + name + " !";
}
}

## 8.Les trois appels
curl.exe "localhost:8080/hello?name=Lea"
Bonjour, Lea !

curl.exe localhost:8080/hello
Bonjour, monde !

curl.exe "localhost:8080/hello?name="
Bonjour, monde !

## 9. Remplacez Bonjour par Salut
Started BestiolesApplication in 0.391 seconds (process running for 155.98)

Seul les classes modifiés ont été recompiler à chaud.

## 10. Prédiction

HTTP/1.1 200
Content-Type: text/plain;charset=UTF-8
Content-Length: 14
Date: Wed, 02 Dec 2026 11:03:19 GMT

Salut, monde !

------------Après redémarrage-----------------

curl.exe -i localhost:8080/hello
HTTP/1.1 404
Content-Type: application/json
Transfer-Encoding: chunked
Date: Wed, 02 Dec 2026 11:08:43 GMT

{"timestamp":"2026-12-02T11:08:43.823Z","status":404,"error":"Not Found","trace":"org.springframework.web.servlet.resource.NoResourceFoundException: No static resource hello for request '/hello'.\r\n\tat org.springframework.web.servlet.resource.ResourceHttpRequestHandler.handleRequest(ResourceHttpRequestHandler.java:527)\r\n\tat org.springframework.web.servlet.mvc.HttpRequestHandlerAdapter.handle(HttpRequestHandlerAdapter.java:50)\r\n\tat org.springframework.web.servlet.DispatcherServlet.doDispatch(DispatcherServlet.java:963)\r\n\tat org.springframework.web.servlet.DispatcherServlet.doService(DispatcherServlet.java:866)\r\n\tat org.springframework.web.servlet.FrameworkServlet.processRequest(FrameworkServlet.java:1000)\r\n\tat org.springframework.web.servlet.FrameworkServlet.doGet(FrameworkServlet.java:892)\r\n\tat jakarta.servlet.http.HttpServlet.service(HttpServlet.java:622)\r\n\tat org.springframework.web.servlet.FrameworkServlet.service(FrameworkServlet.java:874)\r\n\tat jakarta.servlet.http.HttpServlet.service(HttpServlet.java:710)\r\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:132)\r\n\tat org.apache.tomcat.websocket.server.WsFilter.doFilter(WsFilter.java:59)\r\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:111)\r\n\tat org.springframework.web.filter.RequestContextFilter.doFilterInternal(RequestContextFilter.java:100)\r\n\tat org.springframework.web.filter.OncePerRequestFilter.doFilter(OncePerRequestFilter.java:116)\r\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:111)\r\n\tat org.springframework.web.filter.FormContentFilter.doFilterInternal(FormContentFilter.java:93)\r\n\tat org.springframework.web.filter.OncePerRequestFilter.doFilter(OncePerRequestFilter.java:116)\r\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:111)\r\n\tat org.springframework.web.filter.ServerHttpObservationFilter.doFilterInternal(ServerHttpObservationFilter.java:110)\r\n\tat org.springframework.web.filter.OncePerRequestFilter.doFilter(OncePerRequestFilter.java:116)\r\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:111)\r\n\tat org.springframework.web.filter.CharacterEncodingFilter.doFilterInternal(CharacterEncodingFilter.java:199)\r\n\tat org.springframework.web.filter.OncePerRequestFilter.doFilter(OncePerRequestFilter.java:116)\r\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:111)\r\n\tat org.apache.catalina.core.StandardWrapperValve.invoke(StandardWrapperValve.java:164)\r\n\tat org.apache.catalina.core.StandardContextValve.invoke(StandardContextValve.java:77)\r\n\tat org.apache.catalina.authenticator.AuthenticatorBase.invoke(AuthenticatorBase.java:540)\r\n\tat org.apache.catalina.core.StandardHostValve.invoke(StandardHostValve.java:115)\r\n\tat org.apache.catalina.valves.ErrorReportValve.invoke(ErrorReportValve.java:86)\r\n\tat org.apache.catalina.core.StandardEngineValve.invoke(StandardEngineValve.java:71)\r\n\tat org.apache.catalina.connector.CoyoteAdapter.service(CoyoteAdapter.java:347)\r\n\tat org.apache.coyote.http11.Http11Processor.service(Http11Processor.java:411)\r\n\tat org.apache.coyote.AbstractProcessorLight.process(AbstractProcessorLight.java:71)\r\n\tat org.apache.coyote.AbstractProtocol$ConnectionHandler.process(AbstractProtocol.java:1308)\r\n\tat org.apache.tomcat.util.net.NioEndpoint$SocketProcessor.doRun(NioEndpoint.java:2202)\r\n\tat org.apache.tomcat.util.net.SocketProcessorBase.run(SocketProcessorBase.java:74)\r\n\tat org.apache.tomcat.util.threads.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:947)\r\n\tat org.apache.tomcat.util.threads.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:481)\r\n\tat org.apache.tomcat.util.threads.TaskThread$WrappingRunnable.run(TaskThread.java:74)\r\n\tat java.base/java.lang.Thread.run(Thread.java:1474)\r\n","message":"No static resource hello.","path":"/hello"}

L'application ne marche plus car il ne trouve plus BestiolesApplication.

## 11. Lire le rapport debug
### 1. 
   DispatcherServletAutoConfiguration matched:
      - @ConditionalOnClass found required class 'org.springframework.web.servlet.DispatcherServlet' (OnClassCondition)
      - found 'session' scope (OnWebApplicationCondition)
### 2.
   tools.jackson.databind.json.JsonMapper

### 3.
DataSourceAutoConfiguration n'est pas présent dans le rapport car il n'est pas déclaré dans AutoConfiguration.imports

## 12. Jar qui contient son serveur
Pour moi, spring-boot-devtools n'est pas embarqué dans le .jar. 
Taille du jar : 21 Mo
~40 jars rangés sous BOOT-INF/lib/

## 13. Manifeste
Main-Class: org.springframework.boot.loader.launch.JarLauncher
Start-Class: org.sebsy.bestioles.BestiolesApplication

Main-Class indique à Java de démarrer le lanceur de Spring Boot pour charger les dépendances rangées dans le jar, et Start-Class indique aux lanceur quelle classe exécuter ensuite.

## 14.
2026-12-02T15:19:14.490+01:00  INFO 30424 --- [bestioles] [           main] o.sebsy.bestioles.BestiolesApplication   : Started BestiolesApplication in 2.49 seconds (process running for 3.0)

Avec DevTools, l'application démarre dans restartedMain au lieu de main, ce qui montre que DevTools la relance dans un thread à part pour permettre le redémarrage à chaud, et qu'il n'est plus actif dans le jar.


# TP 2

## 3. 
Il n'y a aucune erreur au démarrage.

## 5. /actuator/beans

adoptionService :
- "dependencies": ["emailNotifier", "clock"]
- "type": "org.sebsy.bestioles.service.AdoptionService"

clock :
- "dependencies": ["horlogeConfig"]
- "type": "java.time.Clock$SystemClock"

clock dépend de horlogeConfig car c'est une méthode @Bean de la classe @Configuration HorlogeConfig .

## 7. 
***************************
APPLICATION FAILED TO START
***************************

Description:

Parameter 0 of constructor in org.sebsy.bestioles.service.AdoptionService required a single bean, but 2 were found:
        - emailNotifier: defined in file [C:\Bureau\Sup de Vinci\D41 - JAVA\bestioles\target\classes\org\sebsy\bestioles\notif\EmailNotifier.class]
        - smsNotifier: defined in file [C:\Bureau\Sup de Vinci\D41 - JAVA\bestioles\target\classes\org\sebsy\bestioles\notif\SmsNotifier.class]

This may be due to missing parameter name information
Action:

Consider marking one of the beans as @Primary, updating the consumer to accept multiple beans, or using @Qualifier to identify the bean that should be consumed

Ensure that your compiler is configured to use the '-parameters' flag.
You may need to update both your build tool settings as well as your IDE.
(See https://github.com/spring-projects/spring-framework/wiki/Spring-Framework-6.1-Release-Notes#parameter-name-retention)

Le constructeur demande un `Notifier` et deux beans (emailNotifier, smsNotifier) correspondent, sans aucun critère pour les départager. Plutôt que de choisir au hasard, Spring refuse de démarrer.

Notre bloc ajoute : le chemin réel de chaque .class candidat, la ligne « This may be due to missing parameter name information » et, dans Action, le conseil de compiler avec `-parameters` (lien vers les notes de version Spring 6.1).


## 8. Lever le conflit
J'ai ajouté @Primary à EmailNotifier pour qu'il puisse être utilisé par défaut.

2026-12-02T17:10:01.331+01:00  INFO 29988 --- [bestioles] [  restartedMain] o.sebsy.bestioles.BestiolesApplication   : Started BestiolesApplication in 7.615 seconds (process running for 9.096)

## 9
Prédiction : dependencies d'adoptionService : ["emailNotifier", "clock"]
EmailNotifier est @Primary, donc c'est lui qui est injecté pour le paramètre 

### Liste réelle
"adoptionService": {"dependencies": ["emailNotifier", "clock"], "type": "org.sebsy.bestioles.service.AdoptionService"}

## Approfondissement

## 5. ServiceTest
Je pense qu'il va donner la date  01/01/2027 car il sera 00h30 à Paris.
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 3.878 s -- in org.sebsy.bestioles.BestiolesApplicationTests
[INFO] Running org.sebsy.bestioles.service.AdoptionServiceTest
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.009 s -- in org.sebsy.bestioles.service.AdoptionServiceTest
[INFO]
[INFO] Results:
[INFO]
[INFO] Tests run: 2, Failures: 0, Errors: 0, Skipped: 0

## 8.
Prédiction : Aucun .jar ne seras produit car le projet ne va plus compiler.
[ERROR] Errors:
[ERROR]   BestiolesApplicationTests.contextLoads » IllegalState Failed to load ApplicationContext for [WebMergedContextConfiguration@22da2fe6 testClass = org.sebsy.bestioles.BestiolesApplicationTests, locations = [], classes = [org.sebsy.bestioles.BestiolesApplication], contextInitializerClasses = [], activeProfiles = [], propertySourceDescriptors = [], propertySourceProperties = ["org.springframework.boot.test.context.SpringBootTestContextBootstrapper=true"], contextCustomizers = [org.springframework.boot.test.context.PropertyMappingContextCustomizer@0, org.springframework.boot.test.context.filter.ExcludeFilterContextCustomizer@6d304f9d, org.springframework.boot.test.json.DuplicateJsonObjectContextCustomizerFactory$DuplicateJsonObjectContextCustomizer@192d74fb, org.springframework.boot.test.autoconfigure.OnFailureConditionReportContextCustomizerFactory$OnFailureConditionReportContextCustomizer@27953a83, org.springframework.test.context.support.DynamicPropertiesContextCustomizer@0, org.springframework.boot.micrometer.metrics.test.autoconfigure.MetricsContextCustomizerFactory$DisableMetricsExportContextCustomizer@1f, org.springframework.boot.webmvc.test.autoconfigure.WebDriverContextCustomizer@239b0f9d, org.springframework.boot.web.server.context.SpringBootTestRandomPortContextCustomizer@1eb6749b, org.springframework.boot.test.context.SpringBootTestAnnotation@e8323ef0], resourceBasePath = "src/main/webapp", contextLoader = org.springframework.boot.test.context.SpringBootContextLoader, parent = null]

## 9. 
    MethodParameters:
      Name                           Flags
      notifier
      clock

Non, -parameters n'explique pas l'erreur. La section MethodParameters est bien présente dans la classe, donc Spring connaît le nom du paramètre notifier. Mais ce nom ne correspond à aucun des 2 beans, donc le repli ne peut rien départager.

## 12.
Prédiction : 
dependencies de SMSService : ["smsNotifier"]
dependencies de AlerteService : ["emailNotifier","smsNotifier"]

"alerteService":{"aliases":[],"dependencies":["emailNotifier","smsNotifier"]
"rappelService":{"aliases":[],"dependencies":["smsNotifier"]


## 14. 
Description:

The dependencies of some of the beans in the application context form a cycle:

┌─────┐
|  chenil defined in file [C:\Bureau\Sup de Vinci\D41 - JAVA\bestioles\target\classes\org\sebsy\bestioles\cycle\Chenil.class]
?     ?
|  soigneur defined in file [C:\Bureau\Sup de Vinci\D41 - JAVA\bestioles\target\classes\org\sebsy\bestioles\cycle\Soigneur.class]
└─────┘

## 15.
Prédiction:
L'application ne va pas start car les deux beans s'injectent par constructeur, donc aucun objet n'existe à donner en avance à l'autre, et la propriété ne casse pas le cycle.

Action:

Despite circular references being allowed, the dependency cycle between beans could not be broken. Update your application to remove the dependency cycle.
## 13.
Prédiction : le démarrage échoue, chenil a besoin de soigneur qui a besoin de chenil (cycle par constructeur).

```
***************************
APPLICATION FAILED TO START
***************************

Description:

The dependencies of some of the beans in the application context form a cycle:

┌─────┐
|  chenil defined in file [...\cycle\Chenil.class]
↑     ↓
|  soigneur defined in file [...\cycle\Soigneur.class]
└─────┘

Action:

Relying upon circular references is discouraged and they are prohibited by default. Update your application to remove the dependency cycle between beans. As a last resort, it may be possible to break the cycle automatically by setting spring.main.allow-circular-references to true.
```

## 14.
Prédiction : toujours un échec. Les deux beans s'injectent par constructeur, donc aucun objet n'existe à donner en avance à l'autre : la propriété ne casse pas le cycle.

## 15.
```
Action:

Despite circular references being allowed, the dependency cycle between beans could not be broken. Update your application to remove the dependency cycle.
```
Spring crée chenil, doit appeler son constructeur, qui demande soigneur, dont le constructeur demande chenil. La référence anticipée n'est enregistrée qu'après le new, or le new Chenil(...) n'a jamais eu lieu : rien à fournir. Ça ne marcherait qu'avec une injection par setter ou par champ.

## 16.
Le besoin commun (la liste des pensionnaires) part dans un bean Registre. Soigneur -> Registre, Chenil -> Registre + Soigneur.

"registre": {"dependencies":[]}
"soigneur": {"dependencies":["registre"]}
"chenil":   {"dependencies":["registre","soigneur"]}



## 18.
Prédiction : échec au démarrage. Aucun bean ne s'appelle "SmsNotifier" (le bean s'appelle smsNotifier), donc aucun Notifier ne correspond au qualifier.

```
***************************
APPLICATION FAILED TO START
***************************

Description:

Parameter 0 of constructor in org.sebsy.bestioles.service.RappelService required a bean of type 'org.sebsy.bestioles.notif.Notifier' that could not be found.

The injection point has the following annotations:
	- @org.springframework.beans.factory.annotation.Qualifier("SmsNotifier")

The following candidates were found but could not be injected:
	- User-defined bean
	- User-defined bean


Action:

Consider revisiting the entries above or defining a bean of type 'org.sebsy.bestioles.notif.Notifier' in your configuration.
```
Les 2 Notifier existent mais aucun ne porte le nom "SmsNotifier".


# TP 3 

## 1. 
```<dependencies>
    <dependency>
      <groupId>org.springframework.boot</groupId>
      <artifactId>spring-boot-starter-validation</artifactId>
    </dependency>

    <dependency>
      <groupId>org.springframework.boot</groupId>
      <artifactId>spring-boot-starter-validation-test</artifactId>
      <scope>test</scope>
    </dependency>
  </dependencies>
```
En copiant,IntelliJ m'indique qu'il manque 2 dépendances ('org.springframework.boot:spring-boot-starter-validation:4.1.3' et 'org.springframework.boot:spring-boot-starter-validation-test:4.1.3').
validation-test à pour scope : test.

## 4. AffichageRefuge
```
>>> Refuge des Bestioles : 30 places
```

## 5.
Prédiction : Je pense que l'application va planter car le maximum doit être de minimum 1.

***************************
APPLICATION FAILED TO START
***************************

Description:

Binding to target org.sebsy.bestioles.config.RefugeProperties failed:

    Property: bestioles.refuge.capaciteMax
    Value: "0"
    Origin: class path resource [application.yaml] - 13:19
    Reason: doit être supérieur ou égal à 1

la position ligne:colonne (13:19), corresponds à la position de capaciteMax et du nombre qu'on doit lui donner.


## 6. Profil dev
`/actuator/beans` n'est exposé qu'en dev car il révèle toute les classes, dépendances, configuration, des information utile pour attaquant.


## 12.
| #| Lancement | Prédiction | Obtenu |
| ------ | ------ | ------ | ------- |
| 1| java -jar target/bestioles-0.0.1-SNAPSHOT.jar|Ne prends pas le profil Dev et affiche le message de base | Refuge des Bestioles : 30 places| 
| 2 |idem, --spring.profiles.active=dev |Prends le profil dev et affichera Refuge (dev) et 5 places| Refuge (dev) : 5 places| 
| 3| idem 2, avec la variable BESTIOLES_REFUGE_CAPACITEMAX=12|La capacité max va passé de 5 à 12| Refuge (dev) : 12 places|
| 4| idem 2, --bestioles.refuge.capacite-max=7 en plus|La capacité max va passé de 5 à 7|Refuge (dev) : 7 places|
| 5| idem 2, avec la variable à 12 et l'argument à 7|Vu que la variable est déjà modifié et que l'on vient la remofier après, la capacité max seras à 7|Refuge (dev) : 7 places|


## 13. Ordre de priorité (de la plus forte à la plus faible)
1. `--bestioles.refuge.capacite-max=7` : écrase la variable (5).
2. `BESTIOLES_REFUGE_CAPACITEMAX=12`: écrase le profil (3).
3. `application-dev.yaml`: écrase le fichier de base (2).
4. `application.yaml` : utilisé quand rien d'autre ne le redéfinit (1).

## Approfondissement 

## 6. 
Prédiction : Capacité max vas retourner une erreur car c'es un int.

***************************
APPLICATION FAILED TO START
***************************

Description:

Failed to bind properties under 'bestioles.refuge.capacite-max' to int:

    Property: bestioles.refuge.capacite-max
    Value: "trente"
    Origin: class path resource [application.yaml] - 8:19
    Reason: failed to convert java.lang.String to @jakarta.validation.constraints.Min @jakarta.validation.constraints.Max int (caused by java.lang.NumberFormatException: For input string: "trente")

Ici, la ligne property renvoie : bestioles.refuge.capacite-max alors que dans le bloc précédent, il renvoyait bestioles.refuge.capacite-Max. 
Max ne possède plus de majuscule.

## 7.
Le 6ème lancement seras au dessus du 1er et du 2ème car on déclare déjà le profil dev.

>>>Refuge (dev) : 5 places


## 8. ConsoleNotifier
Prédiction : 
adoptionService : consoleNotifier, emailNotifier, clock
rappelService : consoleNotifier, smsService
alerteService : consoleNotifier, emailNotifier, smsNotifier

"adoptionService":{"aliases":[],"dependencies":["emailNotifier","clock"],
"rappelService":{"aliases":[],"dependencies":["smsNotifier"],
"alerteService":{"aliases":[],"dependencies":["consoleNotifier","emailNotifier","smsNotifier"],

## 9.
On ajoute @Profile("!dev") pour éviter que des email soient envoyé lorsqu'on est sur le profil de dev.

Dépendance en dev :
"alerteService":{"aliases":[],"dependencies":["consoleNotifier","smsNotifier"]
"rappelService":{"aliases":[],"dependencies":["smsNotifier"]
"adoptionService":{"aliases":[],"dependencies":["consoleNotifier","clock"]

Dépendance normal :
"alerteService":{"aliases":[],"dependencies":["emailNotifier","smsNotifier"]
"rappelService":{"aliases":[],"dependencies":["smsNotifier"]
"adoptionService":{"aliases":[],"dependencies":["emailNotifier","clock"]


## 10. EmailNotifier signé
EmailNotifier reçoit RefugeProperties par constructeur.

"emailNotifier":{"aliases":[],"dependencies":["bestioles.refuge-org.sebsy.bestioles.config.RefugeProperties"]

## 11.
application-prod.yaml : `bestioles.refuge.email-contact: ${BESTIOLES_CONTACT_EMAIL}`.

Prédiction : L'application ne vas pas vouloir build en prod si la variable n'est pas définie.

***************************
APPLICATION FAILED TO START
***************************

Description:

Binding to target org.sebsy.bestioles.config.RefugeProperties failed:

    Property: bestioles.refuge.emailContact
    Value: "${BESTIOLES_CONTACT_EMAIL}"
    Origin: class path resource [application-prod.yaml] from bestioles-0.0.1-SNAPSHOT.jar - 3:20
    Reason: doit être une adresse électronique syntaxiquement correcte


Action:

Update your application's configuration

>>> Refuge des Bestioles : 30 places

/actuator/beans renvoie bien une erreur 404.


# TP 4
## 1.

7 dépendances ajoutées au pom.xml :

| Dépendance | Scope | Case cochée |
|---|---|---|
| spring-boot-starter-data-jpa | compile | Spring Data JPA |
| spring-boot-starter-data-jpa-test | test | Spring Data JPA |
| spring-boot-starter-flyway | compile | Flyway Migration |
| spring-boot-starter-flyway-test | test | Flyway Migration |
| flyway-mysql | compile | Flyway Migration (ajoutée car combinée à MariaDB Driver) |
| mariadb-java-client | runtime | MariaDB Driver |
| spring-boot-docker-compose | runtime (optional) | Docker Compose Support |


## 3. application.yaml
```
spring:
  jpa:
    hibernate:
      ddl-auto: validate
    open-in-view: false
    show-sql: true
```

## 4. Lecture de V1
Colonnes qui acceptent NULL :
- `animal.color`
- `person.age`

Les deux tables qui n'auront pas d'entité : `person_animals` et `person_role`.

## 5. Premier démarrage
Prédiction : Oui l'application va démarrer car validate compare seulement les entités avec la base, et il n'y en a aucune donc rien à comparer.

```
2026-12-03T23:01:01.112+01:00  INFO 14812 --- [bestioles] [utReader-stderr] o.s.boot.docker.compose.core.DockerCli   :  Container bestioles-mariadb-1 Starting 
2026-12-03T23:01:01.723+01:00  INFO 14812 --- [bestioles] [utReader-stderr] o.s.boot.docker.compose.core.DockerCli   :  Container bestioles-mariadb-1 Started 
2026-12-03T23:01:01.742+01:00  INFO 14812 --- [bestioles] [utReader-stderr] o.s.boot.docker.compose.core.DockerCli   :  Container bestioles-mariadb-1 Waiting 
2026-12-03T23:01:02.263+01:00  INFO 14812 --- [bestioles] [utReader-stderr] o.s.boot.docker.compose.core.DockerCli   :  Container bestioles-mariadb-1 Healthy 
2026-12-03T23:01:07.570+01:00  INFO 14812 --- [bestioles] [  restartedMain] org.flywaydb.core.FlywayExecutor         : Database: jdbc:mariadb://127.0.0.1:51222/bestioles?user=bestioles&password=******** (MariaDB 12.3)
2026-12-03T23:01:07.638+01:00  WARN 14812 --- [bestioles] [  restartedMain] o.f.c.internal.database.base.Database    : Using MariaDB 12.3 which is newer than the version Flyway has been verified with. The latest verified version of MariaDB is 11.7.
2026-12-03T23:01:07.672+01:00  INFO 14812 --- [bestioles] [  restartedMain] o.f.c.i.s.JdbcTableSchemaHistory         : Schema history table `bestioles`.`flyway_schema_history` does not exist yet
2026-12-03T23:01:07.678+01:00  INFO 14812 --- [bestioles] [  restartedMain] o.f.core.internal.command.DbValidate     : Successfully validated 2 migrations (execution time 00:00.024s)
2026-12-03T23:01:07.697+01:00  INFO 14812 --- [bestioles] [  restartedMain] o.f.c.i.s.JdbcTableSchemaHistory         : Creating Schema History table `bestioles`.`flyway_schema_history` ...
2026-12-03T23:01:08.277+01:00  INFO 14812 --- [bestioles] [  restartedMain] o.f.core.internal.command.DbMigrate      : Current version of schema `bestioles`: << Empty Schema >>
2026-12-03T23:01:08.332+01:00  INFO 14812 --- [bestioles] [  restartedMain] o.f.core.internal.command.DbMigrate      : Migrating schema `bestioles` to version "1 - schema"
2026-12-03T23:01:09.115+01:00  INFO 14812 --- [bestioles] [  restartedMain] o.f.core.internal.command.DbMigrate      : Migrating schema `bestioles` to version "2 - donnees"
2026-12-03T23:01:09.168+01:00  INFO 14812 --- [bestioles] [  restartedMain] o.f.core.internal.command.DbMigrate      : Successfully applied 2 migrations to schema `bestioles`, now at version v2 (execution time 00:00.791s)
2026-12-03T23:01:12.053+01:00  INFO 14812 --- [bestioles] [  restartedMain] o.sebsy.bestioles.BestiolesApplication   : Started BestiolesApplication in 15.04 seconds (process running for 15.752)
```

## 6. Les entités
Species : acceptée du premier coup.

Animal (+ Sex) : acceptée du premier coup. `@Enumerated(EnumType.STRING)` pour que M/F soit stocké en lettre et pas en numéro.

Person : 2 refus. J'avais mis les noms Java (firstName, lastName, password) et Hibernate cherche first_name, last_name, password :
```
Schema validation: missing column [first_name] in table [person]
```
Corrigé avec `@Column(name = "firstname")` et `@Column(name = "lastname")`. Validate s'arrête à la première erreur, donc la suivante n'apparait qu'au démarrage d'après :
```
Schema validation: missing column [password] in table [person]
```
Corrigé avec `@Column(name = "mdp")`.

Role : acceptée du premier coup.
```
2026-12-03T23:04:41.059+01:00  INFO 23832 --- [bestioles] [  restartedMain] o.f.core.internal.command.DbMigrate      : Schema `bestioles` is up to date. No migration necessary.
2026-12-03T23:04:44.300+01:00  INFO 23832 --- [bestioles] [  restartedMain] o.sebsy.bestioles.BestiolesApplication   : Started BestiolesApplication in 9.952 seconds (process running for 10.644)
```

## 7. mvnw verify
1er essai :
```
[ERROR] Tests run: 2, Failures: 0, Errors: 1, Skipped: 0
[ERROR] BUILD FAILURE
```
```
Failed to configure a DataSource: 'url' attribute is not specified and no embedded datasource could be configured.
```
Cause : pendant les tests, Docker Compose Support ne démarre pas la base par défaut (`spring.docker.compose.skip.in-tests=true`), donc contextLoads n'a aucune DataSource.

Corrigé sur le test (sans le supprimer) : `@SpringBootTest(properties = "spring.docker.compose.skip.in-tests=false")`.
```
[INFO] Tests run: 2, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

## 8. Faire refuser validate
Prédiction : L'application ne va pas démarrer car la colonne couleur n'existe pas dans la table animal.
```
Schema validation: missing column [couleur] in table [animal]
```

## Approfondissement

## 9. Où est la base ?
1er lancement :
```
org.flywaydb.core.FlywayExecutor         : Database: jdbc:mariadb://127.0.0.1:64323/bestioles?user=bestioles&password=******** (MariaDB 12.3)
```
```
docker compose port mariadb 3306
0.0.0.0:64323
```
Après arrêt (appli + conteneur stoppé) et relance :
```
org.flywaydb.core.FlywayExecutor         : Database: jdbc:mariadb://127.0.0.1:64354/bestioles?user=bestioles&password=******** (MariaDB 12.3)
```
```
docker compose port mariadb 3306
0.0.0.0:64354
```
Le port change à chaque redémarrage du conteneur. Donc ça sert à rien de l'écrire dans application.yaml, il serait faux au prochain lancement.

## 10. flyway_schema_history
```
version	description	checksum	installed_on	success
1	schema	798508587	2026-12-03 22:01:09	1
2	donnees	1985602614	2026-12-03 22:01:09	1
```
Premier démarrage sur ma machine : 23:01:09 (heure de Paris, +01:00). installed_on affiche 22:01:09, soit 1h d'écart.
Le conteneur MariaDB tourne en UTC, et installed_on est rempli par la base avec son heure à elle, pas celle de Java.

## 11. ddl-auto=update
```
Hibernate: alter table if exists animal add column couleur varchar(50)
```
```
Field	Type	Null	Key	Default	Extra
id	int(11)	NO	PRI	NULL	auto_increment
name	varchar(50)	NO		NULL	
sex	varchar(1)	NO		NULL	
color	varchar(50)	YES		NULL	
species_id	int(11)	NO	MUL	NULL	
couleur	varchar(50)	YES		NULL	
id	name	color	couleur
1	Rex	Fauve	NULL
2	Mia	Noir	NULL
3	Caramel	Roux	NULL
```
En prod, update n'aurait pas renommé la colonne : il en a ajouté une nouvelle `couleur` vide, et l'application lit maintenant `couleur` donc tous les animaux auraient une couleur NULL. La base garde quand même l'ancienne colonne `color` avec les vraies données que plus personne ne lit, sans aucune erreur au démarrage.

## 12. Second refus
```
Schema validation: wrong column type encountered in column [age] in table [person]; found [int (Types#INTEGER)], but expecting [varchar(255) (Types#VARCHAR)]
```
Ici la colonne existe bien, validate a comparé le type : le type SQL que Hibernate attend pour un String (varchar) avec celui de la colonne en base (int).

## 13. Retour à une base vide
```
o.f.core.internal.command.DbMigrate      : Current version of schema `bestioles`: << Empty Schema >>
o.f.core.internal.command.DbMigrate      : Migrating schema `bestioles` to version "1 - schema"
o.f.core.internal.command.DbMigrate      : Migrating schema `bestioles` to version "2 - donnees"
o.f.core.internal.command.DbMigrate      : Successfully applied 2 migrations to schema `bestioles`, now at version v2 (execution time 00:01.062s)
o.sebsy.bestioles.BestiolesApplication   : Started BestiolesApplication in 30.291 seconds (process running for 31.021)
```
```
[INFO] Tests run: 2, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```


# TP 5

## 1.Création des Repository
Exemple de AnimalRepository : 
```
package org.sebsy.bestioles.repository;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AnimalRepository extends JpaRepository {
}
```

## 2. DemoRequetes
```
Hibernate: select s1_0.id,s1_0.common_name,s1_0.latin_name from species s1_0 where s1_0.common_name=? limit ?
>>> findFirstByCommonName(Chien) = Optional[Species{id=2, commonName='Chien'}]
```

## 3. 
| Repository | La question | Arguments | Ligne d'appel | Résultat | 
|------------|-------------|-----------|---------------| -------------- |
| Species | la première espèce dont le nom commun vaut… | Chat | speciesRepository.findFirstByCommonName("Chat")|findFirstByCommonName(Chat) = Optional[Species{id=1, commonName='Chat'}]|
| Species | les espèces dont le nom latin contient…, sans tenir compte de la casse | LUPUS | speciesRepository.findByLatinNameContainingIgnoreCase("LUPUS") |findByLatinNameContainingIgnoreCase(LUPUS) = [Species{id=2, commonName='Chien'}]|
| Person | les personnes dont le nom vaut… ou dont le prénom vaut… | Martin, Karim | personRepository.findByLastNameOrFirstName("Martin", "Karim") |findByLastNameOrFirstName(Martin, Karim) = [Person{id=2, firstName='Lea', lastName='Martin'}, Person{id=3, firstName='Karim', lastName='Benali'}]|
| Person | les personnes d'au moins … ans | 30 | personRepository. findByAgeGreaterThanEqual(30));|findByAgeGreaterThanEqual(30) = [Person{id=1, firstName='Henri', lastName='Lamarque'}, Person{id=3, firstName='Karim', lastName='Benali'}]|
| Person | les personnes actives | | personRepository.findByActive(true))|findByActive(true) = [Person{id=1, firstName='Henri', lastName='Lamarque'}, Person{id=2, firstName='Lea', lastName='Martin'}, Person{id=3, firstName='Karim', lastName='Benali'}, Person{id=4, firstName='Sofia', lastName='Rossi'}]|
| Animal | les animaux d'une espèce, passée en objet | l'espèce Chat lue en base |  animalRepository.findAnimalsBySpecies(espece))|findAnimalsBySpecies(Chat) = [Animal{id=2, name='Mia'}, Animal{id=4, name='Nala'}, Animal{id=7, name='Tigrou'}]|
| Animal | les animaux dont l'espèce a pour nom commun… | Lapin | animalRepository.findBySpeciesCommonName("Lapin") |findBySpeciesCommonName(Lapin) = [Animal{id=3, name='Caramel'}, Animal{id=6, name='Pomme'}]|
| Animal | les animaux dont la couleur est dans une liste | Roux, Gris | animalRepository.findByColorIn(List.of("Roux", "Gris")) |findByColorIn(Roux, Gris) = [Animal{id=3, name='Caramel'}, Animal{id=6, name='Pomme'}]|
| Animal | le nombre d'animaux d'un sexe | F | animalRepository.countBySex(Sex.F) |countBySex(F) = 3|


## 4.
Prédiction: Je pense qu'il y auras une jointure et qu'il affichera bien l'espèce

```
>>> findBySpeciesCommonName(Lapin) = [Animal{id=3, name='Caramel'}, Animal{id=6, name='Pomme'}]
>>>  findAnimalsBySpecies(Chat) = [Animal{id=2, name='Mia'}, Animal{id=4, name='Nala'}, Animal{id=7, name='Tigrou'}]
```

## 5.

| Repository | La question | JPQL | Ligne d'appel | Résultat |
|------------|-------------|------|---------------|----------|
| Species | toutes les espèces triées par nom commun | `SELECT s FROM Species s ORDER BY s.commonName` | speciesRepository.findAllOrderByCommonName() | [Species{id=1, commonName='Chat'}, Species{id=2, commonName='Chien'}, Species{id=3, commonName='Lapin'}] |
| Species | nom commun LIKE motif | `SELECT s FROM Species s WHERE s.commonName LIKE :motif` | speciesRepository.findByCommonNameLike("C%") | [Species{id=1, commonName='Chat'}, Species{id=2, commonName='Chien'}] |
| Person | âge entre deux bornes, trié par âge | `SELECT p FROM Person p WHERE p.age BETWEEN :min AND :max ORDER BY p.age` | personRepository.findByAgeEntre(25, 40) | [Person{id=4, firstName='Sofia', lastName='Rossi'}, Person{id=3, firstName='Karim', lastName='Benali'}] |

## 6. 

afficher("findByNameStartingWithNative(Ca)", animalRepository.findByNameStartingWithNative("Ca"));
>>> findByNameStartingWithNative(Ca) = [Animal{id=3, name='Caramel'}

## 7.
Prédiction : l'application va démarrer mais la ligne comportant une erreur ne vas pas s'afficher ou vas retourner une erreur
Vérification : l'application build bien mais ne démarre pas.
Ligne qui nomme la faute (JPQL `s.commonNome`) :
```
Caused by: org.hibernate.query.sqm.UnknownPathException: Could not resolve attribute 'commonNome' of 'org.sebsy.bestioles.model.Species' [SELECT s FROM Species s WHERE s.commonNome LIKE :motif]
```

Faute dans la requête native (`nom` au lieu de `name`) : l'application démarre (`Started BestiolesApplication`), les 3 premières requêtes s'affichent, et l'erreur n'arrive qu'à l'exécution de `findByNameStartingWithNative` :
```
2026-12-04T14:40:24.700+01:00  WARN 21112 --- [bestioles] [  restartedMain] org.hibernate.orm.jdbc.error             : (conn=16) Unknown column 'nom' in 'WHERE'
```

## Approfondissement

## 9.
Prédiction : Spring Data trouvera le champ, car l'entité `Person` a bien un attribut Java `lastName` (colonne `lastname`).
Vérification : `findByLastName("Martin")` démarre et répond :
```
Hibernate: select ... from person p1_0 where p1_0.lastname=?
>>> findByLastName(Martin) = [Person{id=2, firstName='Lea', lastName='Martin'}]
```
Pour voir l'échec, test avec un nom faux `findByNom(String nom)`. Caused by le plus profond :
```
Caused by: org.springframework.data.core.PropertyReferenceException: No property 'nom' found for type 'Person'
```
Méthode retirée ensuite.
Explication : Spring Data lit le nom de l'**attribut Java** (`lastName`), pas celui de la colonne SQL (`lastname`) ; ici les deux correspondent, donc ça marche, alors qu'un nom qui n'est pas un attribut (`nom`) fait échouer le démarrage.

## 10.
Requête dérivée :
```java
List<Animal> findBySexAndSpeciesCommonNameAndColorIsNotNull(Sex sex, String commonName);
```
@Query :
```java
@Query("SELECT a FROM Animal a WHERE a.sex = :sex AND a.species.commonName = :espece AND a.color IS NOT NULL")
List<Animal> findMalesColores(@Param("sex") Sex sex, @Param("espece") String espece);
```
Appels avec `Sex.M`, `"Chien"` :
```
Hibernate: select a1_0.id,a1_0.color,a1_0.name,a1_0.sex,a1_0.species_id from animal a1_0 join species s1_0 on s1_0.id=a1_0.species_id where a1_0.sex=? and s1_0.common_name=? and a1_0.color is not null
>>> findBySexAndSpeciesCommonNameAndColorIsNotNull(M, Chien) = [Animal{id=1, name='Rex'}]
Hibernate: select a1_0.id,a1_0.color,a1_0.name,a1_0.sex,a1_0.species_id from animal a1_0 join species s1_0 on s1_0.id=a1_0.species_id where a1_0.sex=? and s1_0.common_name=? and a1_0.color is not null
>>> findMalesColores(M, Chien) = [Animal{id=1, name='Rex'}]
```
Différence : aucune, les deux SQL sont identiques (même jointure, mêmes 3 conditions).
Choix : je garderais la `@Query`, car à trois critères le nom dérivé devient trop long à lire, alors que la JPQL reste claire et me laisse donner un nom métier à la méthode.

## 11.
```java
@Query("SELECT p FROM Person p WHERE :animal MEMBER OF p.animals")
List<Person> findProprietaires(@Param("animal") Animal animal);
```
Appel : `personRepository.findProprietaires(animalRepository.findById(2).orElseThrow())` (Mia)
```
>>> findProprietaires(Mia) = [Person{id=2, firstName='Lea', lastName='Martin'}, Person{id=3, firstName='Karim', lastName='Benali'}]
```

## 12.
Prédiction : 1 animal sans propriétaire : Caramel (aucune ligne avec animals_id=3 dans person_animals).
```java
@Query("SELECT a FROM Animal a WHERE NOT EXISTS (SELECT p FROM Person p WHERE a MEMBER OF p.animals)")
List<Animal> findSansProprietaire();

@Query("SELECT CASE WHEN COUNT(p) > 0 THEN true ELSE false END FROM Person p WHERE :animal MEMBER OF p.animals")
boolean aUnProprietaire(@Param("animal") Animal animal);
```
```
>>> findSansProprietaire() = [Animal{id=3, name='Caramel'}]
>>> aUnProprietaire(Mia) = true
>>> aUnProprietaire(Caramel) = false
```
Prédiction vérifiée.

## 13.
`member of` (étape 11) traduit en `exists` sur la table de jointure :
```
select p1_0.id,... from person p1_0 where exists(select 1 from person_animals a1_0 where p1_0.id=a1_0.person_id and a1_0.animals_id=?)
```
Animaux sans propriétaire (étape 12) :
```
select a1_0.id,a1_0.color,a1_0.name,a1_0.sex,a1_0.species_id from animal a1_0 where not exists(select p1_0.id from person p1_0 where exists(select 1 from person_animals a2_0 where p1_0.id=a2_0.person_id and a2_0.animals_id=a1_0.id))
```
- 2 sous-requêtes, imbriquées l'une dans l'autre : `not exists (… person … exists (… person_animals …))`.
- La 1re (`not exists`) lit `person`, la 2e (`exists`, issue du `member of`) lit `person_animals`.
- `person` apparaît parce que l'association n'est portée que par `Person.animals` : `Animal` ne connaît pas ses propriétaires, donc la JPQL doit partir de `Person` pour atteindre la table de jointure `person_animals`.
