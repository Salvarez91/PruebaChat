# Demo PruebaChat

## Objetivo
Validar una arquitectura básica de chat con Android, Spring Boot y PostgreSQL.

## Componentes
- App Android en Kotlin + Jetpack Compose
- API REST en Spring Boot
- Base de datos PostgreSQL

## Flujo probado
1. La app Android consulta los mensajes con GET /messages
2. La app Android envía mensajes con POST /messages
3. La API guarda los mensajes en PostgreSQL
4. La app refresca y muestra la conversación

## Resultado
La comunicación entre cliente Android, backend y base de datos funciona correctamente en local.
