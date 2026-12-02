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