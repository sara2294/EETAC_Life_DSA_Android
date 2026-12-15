# Segon Mínim - EETAC Life

**Alumne:** Miguel Ángel Martínez

## Funcionalitats implementades

- **T1:** Nova Activity accessible des de la pantalla principal. Mostra els esdeveniments amb la seva imatge, nom, descripció, data d'inici, data de finalització i un botó d'inscripció.
- **T2:** Creació d'una ruta GET per obtenir el llistat d'esdeveniments.
- **T3:** Creació d'una ruta POST per inscriure un usuari a un esdeveniment.

## Endpoints

| Mètode | Ruta | Funció |
|---|---|---|
| GET | /api/eventos | Obtenir els esdeveniments |
| POST | /api/eventos/{id}/inscripciones | Inscriure un usuari |

## Implementació

Per a la part Android s'ha utilitzat RecyclerView, Adapter, Retrofit i Glide.

Al backend s'ha seguit l'estructura del projecte amb una interfície Manager, la seva implementació amb el patró Singleton i un servei REST.

## Funcionament

S'ha comprovat correctament la càrrega dels esdeveniments, les imatges i les inscripcions. També es controla que un usuari no es pugui inscriure dues vegades al mateix esdeveniment.

## Execució

Executar la classe Main.java del backend amb les següents opcions de VM:

`-Ddsa.baseUri=http://localhost:8080/dsaApp/ -Ddsa.swaggerHost=localhost:8080`

Executar l'aplicació des d'Android Studio amb l'emulador.

El login utilitza el servidor de la UPC. Els endpoints d'esdeveniments s'executen al servidor local mitjançant `10.0.2.2:8080`. Per provar aquesta funcionalitat no és necessari tenir MariaDB en local.

## Pendent

Els esdeveniments i les inscripcions es guarden en memòria. Queda pendent la persistència a MariaDB, la validació del token al servei d'inscripcions i el desplegament al servidor de la UPC.

## Evidències

Les captures del funcionament de l'aplicació i de les proves del backend es troben a la carpeta `evidencias`.