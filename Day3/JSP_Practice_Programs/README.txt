JSP_Practice_Programs – Maven project for Apache Tomcat 10

Requirements:
- JDK 17 or newer
- Apache Maven
- Apache Tomcat 10.1
- VS Code (or another IDE)

Run:
1. Extract the ZIP.
2. Open the JSP_Practice_Programs folder in VS Code.
3. Open a terminal in that folder.
4. Run: mvn clean package
5. Find target/JSP_Practice_Programs.war.
6. Copy that WAR file into Tomcat's webapps folder.
7. Start Tomcat using bin/startup.bat (Windows).
8. Open: http://localhost:8080/JSP_Practice_Programs/

Notes:
- Tomcat 10 uses Jakarta packages and JSTL 3 tag URI jakarta.tags.core.
- The project includes 8 practice exercises.
- For JSP life cycle, refresh lifecycle.jsp and inspect the Tomcat console.
- jspDestroy() appears when the application is stopped/redeployed or Tomcat shuts down.
- The custom tag is a JSP tag file at WEB-INF/tags/college.tag.
