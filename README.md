# TestBonBonite

Proyecto de automatizacion funcional web del sitio Bon-Bonite usando Serenity BDD, Cucumber y JUnit 5.

## Objetivo
Automatizar flujos criticos de negocio para validar estabilidad funcional en:
- Registro de usuarios.
- Inicio de sesion.
- Navegacion por modulos principales.
- Edicion de datos de cuenta.

## Stack tecnologico
- Java (tests automatizados).
- Serenity BDD.
- Cucumber (BDD en Gherkin).
- JUnit 5 Platform.
- Screenplay Pattern (Tasks, Interactions, Questions).
- WebDriver con Chrome (configurado en `src/test/resources/serenity.conf`).

## Cobertura actual
- Registro exitoso (`@registro_exitoso`).
- Validacion de campos obligatorios en registro (`@campos_obligatorios`).
- Validacion de correo duplicado (`@correo_duplicado`).
- Inicio de sesion con credenciales validas (`@inicio_sesion`).
- Edicion de datos en Mi cuenta (`@edicion_datos`).
- Verificacion de modulos principales en menu (`@modulos_principales`).

## Estructura relevante
- Features: `src/test/resources/features/`
- Step definitions: `src/test/java/co/com/test/bonbonite/stepdefinitions/`
- Runners: `src/test/java/co/com/test/bonbonite/runners/`
- Entregable QA: `docs/qa/entregable-qa-bonbonite.md`

## Prerequisitos
- JDK instalado (la version no esta fijada explicitamente en `build.gradle`).
- Google Chrome instalado.
- Acceso a internet para descarga de dependencias y WebDriver.

## Ejecucion
Ejecucion completa:
```powershell
.\gradlew.bat clean test
```

Ejecucion por tags:
```powershell
.\gradlew.bat test '-Dcucumber.filter.tags=@auto'
.\gradlew.bat test '-Dcucumber.filter.tags=@registro_exitoso'
.\gradlew.bat test '-Dcucumber.filter.tags=@inicio_sesion'
.\gradlew.bat test '-Dcucumber.filter.tags=@modulos_principales'
```

Si PowerShell interpreta mal el argumento `-D`, use la variante literal:
```powershell
.\gradlew.bat --% test -Dcucumber.filter.tags=@inicio_sesion
```

## Reportes
Despues de la ejecucion, revisar:
- `target/site/serenity/index.html`

## Nota
Este proyecto esta orientado a pruebas funcionales E2E web y a la socializacion tecnica del enfoque Screenplay aplicado a QA.
