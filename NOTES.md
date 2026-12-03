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