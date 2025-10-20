# Vaadin Build Lab

This project demonstrates how to properly configure a Vaadin application with Spring Boot, focusing on Maven dependency management, the Vaadin Maven plugin, and build optimization strategies.

Available Examples:

- [main branch](https://github.com/SebastianKuehnau/vaadin-build-lab): Spring Boot project (you are here)
- [cdi branch](https://github.com/SebastianKuehnau/vaadin-build-lab/tree/cdi): CDI/Jakarta EE project
- [plain branch](https://github.com/SebastianKuehnau/vaadin-build-lab/tree/plain): Plain Servlet project

Switch branches to explore different deployment scenarios with the same build configuration principles.

## What This Project Demonstrates

- **Vaadin Core Package**: Uses only non-commercial, open-source Vaadin components
- **Production Build Optimization**: Excludes `vaadin-dev` dependencies in production for smaller bundle size and faster startup
- **Reproducible Builds**: Vaadin Maven plugin configured to ensure fresh, reproducible production builds
- **Hot Deployment**: Includes a client-side component (React Slider) to demonstrate frontend development workflow
- **Build Process Visibility**: Helps you understand when and how files are generated during the Vaadin build process

![Browser Debug](browser-debug.png)

## Running the application

Open the project in an IDE. You can download the [IntelliJ community edition](https://www.jetbrains.com/idea/download) if you do not have a suitable IDE already.
Once opened in the IDE, locate the `Application` class and run the main method using "Debug".

For more information on installing in various IDEs, see [how to import Vaadin projects to different IDEs](https://vaadin.com/docs/latest/getting-started/import).

If you install the Vaadin plugin for IntelliJ, you should instead launch the `Application` class using "Debug using HotswapAgent" to see updates in the Java code immediately reflected in the browser.

### Enabling Hot Deployment

To start the frontend development server with live reload:

1. Open `src/main/resources/application.properties`
2. Set `vaadin.frontend.hotdeploy=true`
3. Restart the application

Changes to frontend code will now be reflected immediately without a full rebuild. Test this with the included React Slider component in the HelloVaadinView.java.

Furthermore, this setting makes the client-side sources from the frontend directory visible in the browser's Developer Tools, and current values can be retrieved for debugging purposes.

![Browser Sources](browser-sources.png)

## Deploying to Production

The project is a standard Maven project. To create a production build, call

```
./mvnw clean package -Pproduction
```

If you have Maven globally installed, you can replace `./mvnw` with `mvn`.

This will build a JAR file with all the dependencies and front-end resources, ready to be run. The file can be found in the `target` folder after the build completes.

Note: The production profile excludes `vaadin-dev` dependencies, resulting in a leaner application bundle.

You then launch the application using
```
java -jar target/build-lab-1.0-SNAPSHOT.jar
```

## Project structure

- `MainLayout.java` in `src/main/java` contains the navigation setup (i.e., the
  side/top bar and the main menu). This setup uses
  [App Layout](https://vaadin.com/docs/components/app-layout).
- `views` package in `src/main/java` contains the server-side Java views of your application.
- `views` folder in `src/main/frontend` contains the client-side JavaScript views of your application.
- `themes` folder in `src/main/frontend` contains the custom CSS styles.
- `pom.xml` contains the Vaadin dependency configuration and Maven plugin settings - study this to understand build optimization strategies.

## Experimenting with the Build Process

Try different configurations to observe the build behavior:
- Run with and without the production profile
- Toggle hot deployment on/off
- Inspect generated files in `target/frontend` and `target/classes`
- Compare startup times between development and production modes

## Useful links

- [Vaadin Plugin Properties](https://vaadin.com/docs/latest/flow/configuration/properties#vaadin-plugin-properties)
- [Production Mode Configuration](https://vaadin.com/docs/latest/flow/production)
- [Development Mode](https://vaadin.com/docs/latest/flow/configuration/development-mode)
- [Live Reload](https://vaadin.com/docs/latest/flow/configuration/live-reload)