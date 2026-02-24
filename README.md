# AI Art Generator & Gallery

A full-stack web application that allows users to generate AI artwork using Azure OpenAI DALL-E 3 and showcase them in a community gallery.

## Features

- 🎨 **AI Art Generation**: Generate stunning artwork using text prompts via Pollination AI
- 🖼️ **Community Gallery**: Browse and explore all generated artwork with modern glassmorphic design
- 🔍 **Image Enlargement**: Click to view full-size images in enhanced modal
- ⬇️ **Download Images**: Save artwork to your device with one-click download
- 📱 **Responsive Design**: Works seamlessly on desktop and mobile devices
- ✨ **Modern Animations**: Smooth transitions, gradient effects, and interactive elements
- 🎭 **Tabbed Interface**: Clean navigation between art generation and gallery sections

## Tech Stack

### Backend
- **Spring Boot 3.5.6** - Java framework
- **Spring WebFlux** - HTTP client for Pollination AI integration
- **Spring Data JPA** - Database operations
- **MySQL** - Database storage
- **Maven** - Dependency management

### Frontend
- **Angular 18** - Frontend framework with standalone components
- **TypeScript** - Programming language
- **SCSS** - Advanced styling with animations and glassmorphic effects
- **Modern UI/UX** - Gradient backgrounds, smooth transitions, and interactive elements

## Prerequisites

- Java 17 or higher
- Node.js 18 or higher
- MySQL 8.0 or higher
- Pollination AI account (free to use)

## Setup Instructions

### 1. Clone the Repository
```bash
git clone <repository-url>
cd ArtGallery
```

### 2. Backend Setup

#### Configure Database
1. Install and start MySQL
2. Create database: `CREATE DATABASE art_gallery;`

#### Configure Pollination AI
Pollination AI is free to use and doesn't require API keys for basic usage.

#### Update Configuration
Edit `backend/src/main/resources/application.properties`:
```properties
# Server Configuration
server.port=8080

# Pollination AI Configuration
pollination.ai.api-key=not-required-for-basic-usage
pollination.ai.endpoint=https://api.pollinations.ai/prompt

# MySQL Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/art_gallery?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=your-password-here
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect

# File Storage
file.upload-dir=./uploads/images
```

#### Run Backend
```bash
cd backend
mvn spring-boot:run
```
Backend runs on: http://localhost:8080

### 3. Frontend Setup

#### Install Dependencies
```bash
cd frontend
npm install
```

#### Run Frontend
```bash
ng serve
```
Frontend runs on: http://localhost:4200

## Usage

1. **Generate Art**: 
   - Navigate to "Generate Art" tab
   - Enter a creative title and descriptive prompt
   - Click "Generate Artwork" and wait for AI magic
   - View your generated art with download option
   - Click "Done" to add artwork to community gallery

2. **Browse Gallery**:
   - Switch to "Gallery" tab to view all community artwork
   - Hover over images for action buttons (enlarge/download)
   - Click images to view full-size in enhanced modal
   - Scroll through the responsive grid layout

3. **Download Images**:
   - Use download icon on artwork cards
   - Download from the generation result
   - Or download from the enlarged modal view

## API Endpoints

- `POST /api/art/generate` - Generate new artwork using AI
- `GET /api/art` - Get all artwork (sorted by creation date)
- `GET /api/art/{id}` - Get specific artwork by ID
- `GET /api/art/image/{fileName}` - Serve artwork images

## Project Structure

```
ArtGallery/
├── backend/                   # Spring Boot Backend
│   ├── src/main/java/
│   │   └── com/art/gallery/
│   │       ├── controller/     # REST controllers
│   │       ├── service/        # Business logic
│   │       ├── entity/         # JPA entities
│   │       ├── repository/     # Data repositories
│   │       └── dto/           # Data transfer objects
│   └── src/main/resources/
│       └── application.properties
├── frontend/                  # Angular Frontend
│   └── src/app/
│       ├── components/        # Angular components
│       ├── services/          # HTTP services
│       └── styles/           # Global styles
└── README.md
```

## Environment Variables

Create these environment variables or update application.properties:

- `DB_USERNAME` - MySQL username
- `DB_PASSWORD` - MySQL password

Note: Pollination AI doesn't require API keys for basic usage.

## Troubleshooting

### Common Issues

1. **Pollination AI Generation Error**:
   - Check internet connection
   - Verify the Pollination AI endpoint is accessible
   - Try simpler prompts if generation fails

2. **Image Generation Issues**:
   - Pollination AI is free but may have rate limits
   - Try more descriptive, artistic prompts
   - Avoid overly complex or inappropriate content

3. **Database Connection Error**:
   - Ensure MySQL is running on port 3306
   - Verify credentials in application.properties
   - Database will be created automatically if it doesn't exist

4. **Port Configuration**:
   - Backend runs on port 8080 (configurable in application.properties)
   - Frontend runs on port 4200
   - CORS is configured for localhost:4200

### Logs
- Backend logs: Check Spring Boot console
- Frontend logs: Check browser developer console

## Contributing

1. Fork the repository
2. Create feature branch: `git checkout -b feature-name`
3. Commit changes: `git commit -m 'Add feature'`
4. Push to branch: `git push origin feature-name`
5. Submit pull request

## License

This project is licensed under the MIT License.

## Support

For issues and questions:
- Check troubleshooting section
- Review Pollination AI documentation
- Create GitHub issue with error details