

# JWT Authentication System
![Java](https://img.shields.io/badge/Java-17-orange) 
![Spring Boot](https://img.shields.io/badge/SpringBoot-3.0-brightgreen)
![MongoDB](https://img.shields.io/badge/MongoDB-%234ea94b.svg?style=for-the-badge&logo=mongodb&logoColor=white)
![JWT](https://img.shields.io/badge/JWT-black?style=for-the-badge&logo=JSON%20web%20tokens)

Un sistema de autenticación usando **JWT (JSON Web Tokens)** implementado con Spring Boot. Permite registro de usuarios, login, renovación de token (refresh), y listado negro de tokens para invalidar sesiones.  

---

## 📦 Características

- Registro de usuario (signup)  
- Autenticación / login  
- Renovación de token (token refresh)  
- Invalidación de tokens (blacklist)  
- Buenas prácticas de seguridad  
- Tests automatizados (unitarios / integración)  

---

## 🧰 Tecnologías utilizadas

- Java 17 
- Spring Boot  
- Spring Security  
- JWT  
- Spring Data MongoDB
- MongoDB  
- JUnit  
- Maven  

---

## 🛠 Requisitos / Prerrequisitos

- Java 17
- Maven  
- MongoDB

---

## 🚀 Instalación y ejecución

1. Clonar el repositorio  
   ```bash
   git clone https://github.com/armandorgr/JWT-authentication-system.git
   cd JWT-authentication-system
   ```
2. Editar application.properties
    ```bash
    spring.data.mongodb.uri="URL DE TU BASE DE DATOS"
    jwt.secret-key="TU LLAVE SECRETA"
3. Construir el proyecto con Maven
    ```bash
    mvn clean install
4. Correr la aplicación
    ```bash
    mvn spring-boot:run









## Ejemplo de peticiones

### Registro de usuario
**REQUEST**
```bash
POST /api/auth/register
Content-Type: application/json
```
**REQUEST BODY**
```json
{
  "username": "user",
  "password": "1234"
}
```
**RESPONSE**
```json
{
  "status": "Success",
  "message": "Usuario registrado correctamente",
  "data": null,
  "metadata": null
}
```
### Login de usuario
**REQUEST**
```bash
POST /api/auth/login
Content-Type: application/json
```
**REQUEST BODY**
```json
{
  "username": "user",
  "password": "1234"
}
```
**RESPONSE**
```json
{
  "status": "Success",
  "message": "Inicio de sesión correcto",
  "data": {
    "accessToken": "eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJ1c2VyIiwiaXNzIjoibXktYXBwIiwiaWF0IjoxNzU4ODE0Nzg4LCJleHAiOjE3NTg4NzQ3ODh9.wAC6NwmDPNAtyyydumow-1SCBCPJms7h6wMS2w_6Q8SSBP4Km14KY1LgHneJvWinzwhWlOuDfTLPQZ4HB_Vqsw",
    "refreshToken": "b15705fd-bae5-40ce-be9b-f7610a4f4d94"
  },
  "metadata": null
}
```
### Uso de endpoints protegidos
**REQUEST**
```bash
GET /api/protected/hello
Content-Type: application/json
Authorization: Bearer ACCESS_TOKEN 
```
**RESPONSE**
```json
Hola user, tienes acceso a este recurso protegido!
```

### Se puede ver la especificación de OpenApi [Aquí](open-api.json)

## 🧪 Tests
Ejecuta los tests con:
```bash
mvn test
