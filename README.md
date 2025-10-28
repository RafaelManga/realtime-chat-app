# Real-Time Chat Application

A Spring Boot-based real-time chat application using WebSocket technology that enables multiple users to join a chat room and exchange messages instantly.

## Overview

This application provides a backend WebSocket server for real-time messaging. It supports multiple concurrent users, broadcasts messages to all connected clients, and maintains chat history and active user tracking.

## Features

- Real-time bidirectional communication using WebSocket
- Multiple users can join and participate in a chat room simultaneously
- Message broadcasting to all connected clients
- User join and leave notifications
- Active user tracking
- Chat history maintenance (last 100 messages)
- REST API endpoints for retrieving active users and chat history
- Comprehensive unit and integration tests

## Technology Stack

- Java 17
- Spring Boot 3.1.5
- Spring WebSocket
- STOMP protocol
- Maven
- JUnit 5
- Mockito

## Project Structure

```
realtime-chat-app/
├── src/
│   ├── main/
│   │   ├── java/com/example/realtimechat/
│   │   │   ├── RealtimeChatApplication.java
│   │   │   ├── config/
│   │   │   │   └── WebSocketConfig.java
│   │   │   ├── controller/
│   │   │   │   ├── ChatController.java
│   │   │   │   └── ChatRestController.java
│   │   │   ├── listener/
│   │   │   │   └── WebSocketEventListener.java
│   │   │   ├── model/
│   │   │   │   ├── ChatMessage.java
│   │   │   │   └── User.java
│   │   │   └── service/
│   │   │       └── ChatService.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/com/example/realtimechat/
│           ├── controller/
│           ├── integration/
│           ├── model/
│           └── service/
├── pom.xml
└── README.md
```

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

## How to Build

Navigate to the project directory and run:

```bash
mvn clean install
```

This command compiles the code, runs all tests, and packages the application into a JAR file.

## How to Run

### Option 1: Using Maven

```bash
mvn spring-boot:run
```

### Option 2: Using JAR file

```bash
java -jar target/realtime-chat-app-1.0.0.jar
```

The application will start on port 8080 by default.

## WebSocket Endpoints

### Connect to WebSocket

**Endpoint:** `/ws-chat`

**Protocol:** STOMP over WebSocket with SockJS fallback

### Subscribe to Messages

**Topic:** `/topic/public`

All broadcast messages are sent to this topic.

### Send Messages

**Destination:** `/app/chat.sendMessage`

**Payload:**
```json
{
  "type": "CHAT",
  "content": "Hello, World!",
  "sender": "username"
}
```

### Add User (Join Chat)

**Destination:** `/app/chat.addUser`

**Payload:**
```json
{
  "type": "JOIN",
  "content": "",
  "sender": "username"
}
```

## REST API Endpoints

### Get Active Users

```
GET /api/users
```

Returns a list of currently active users in the chat room.

**Response:**
```json
[
  {
    "username": "user1",
    "joinedAt": "2025-10-28T10:30:00"
  },
  {
    "username": "user2",
    "joinedAt": "2025-10-28T10:35:00"
  }
]
```

### Get Chat History

```
GET /api/history
```

Returns the last 100 chat messages.

**Response:**
```json
[
  {
    "type": "CHAT",
    "content": "Hello!",
    "sender": "user1",
    "timestamp": "2025-10-28T10:30:00"
  }
]
```

### Get Active User Count

```
GET /api/users/count
```

Returns the number of currently active users.

**Response:**
```json
5
```

## Message Types

- **CHAT**: Regular chat message
- **JOIN**: User joined the chat room
- **LEAVE**: User left the chat room

## How to Test

### Run All Tests

```bash
mvn test
```

### Run Specific Test Class

```bash
mvn test -Dtest=ChatServiceTest
```

### Test Categories

**Unit Tests:**
- `ChatServiceTest`: Tests for chat service business logic
- `ChatControllerTest`: Tests for WebSocket controller
- `ChatRestControllerTest`: Tests for REST API endpoints
- `ChatMessageTest`: Tests for ChatMessage model
- `UserTest`: Tests for User model

**Integration Tests:**
- `ChatIntegrationTest`: End-to-end tests for REST endpoints
- `WebSocketIntegrationTest`: WebSocket connection and messaging tests
- `RealtimeChatApplicationTest`: Spring context loading test

### Test Coverage

The project includes comprehensive tests covering:
- Service layer business logic
- Controller layer message handling
- REST API endpoints
- WebSocket connections and message broadcasting
- Model validation
- Integration scenarios

## Configuration

The application can be configured via `application.properties`:

```properties
server.port=8080
spring.application.name=realtime-chat-app
logging.level.org.springframework.web.socket=DEBUG
logging.level.org.springframework.messaging=DEBUG
```

## Usage Example with JavaScript Client

```javascript
const socket = new SockJS('http://localhost:8080/ws-chat');
const stompClient = Stomp.over(socket);

stompClient.connect({}, function(frame) {
    console.log('Connected: ' + frame);
    
    stompClient.subscribe('/topic/public', function(message) {
        const chatMessage = JSON.parse(message.body);
        console.log('Received:', chatMessage);
    });
    
    stompClient.send("/app/chat.addUser", {}, JSON.stringify({
        type: 'JOIN',
        sender: 'username'
    }));
    
    stompClient.send("/app/chat.sendMessage", {}, JSON.stringify({
        type: 'CHAT',
        content: 'Hello everyone!',
        sender: 'username'
    }));
});
```

## Troubleshooting

### Port Already in Use

If port 8080 is already in use, change it in `application.properties`:
```properties
server.port=8081
```

### WebSocket Connection Failed

Ensure that:
- The application is running
- Firewall allows WebSocket connections
- CORS settings permit your origin

## License

This project is provided as-is for educational and demonstration purposes.

