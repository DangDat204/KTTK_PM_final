# License Plate Recognition System - Frontend

React-based frontend for the License Plate Recognition Model Management System.

## Features

- **Model Management**: Create, view, update, and delete AI models
- **Dataset Management**: Manage license plate datasets
- **Training**: Configure and run model training with custom parameters
- **Recognition**: Perform license plate recognition and view results
- **Violations**: Manage traffic violation types and penalties
- **Dashboard**: View system statistics and quick access to features

## Architecture

```
frontend/
├── public/
│   └── index.html
├── src/
│   ├── components/
│   │   ├── Home.js
│   │   ├── ModelManagement.js
│   │   ├── DatasetManagement.js
│   │   ├── TrainingManagement.js
│   │   ├── RecognitionManagement.js
│   │   ├── ViolationManagement.js
│   │   └── *.css (component styles)
│   ├── services/
│   │   └── api.js (centralized API client)
│   ├── App.js (main app with routing)
│   ├── App.css (main styles)
│   ├── index.js (entry point)
│   └── index.css (global styles)
├── package.json
├── .env.example
└── .gitignore
```

## Setup Instructions

### Prerequisites

- Node.js 16+ and npm
- Backend API running on `http://localhost:8080/api`

### Installation

1. Clone or navigate to the frontend directory:
```bash
cd frontend
```

2. Install dependencies:
```bash
npm install
```

3. Create `.env.local` from `.env.example`:
```bash
cp .env.example .env.local
```

4. Update `.env.local` if backend is running on a different URL:
```
REACT_APP_API_URL=http://your-backend-url/api
```

### Running the Application

**Development Mode:**
```bash
npm start
```
The application will run on `http://localhost:3000`

**Production Build:**
```bash
npm run build
```

### API Endpoints

The frontend connects to the following backend API endpoints:

#### Models
- `GET /models` - Get all models
- `GET /models/{id}` - Get model by ID
- `POST /models` - Create new model
- `PUT /models/{id}` - Update model
- `DELETE /models/{id}` - Delete model

#### Datasets
- `GET /datasets` - Get all datasets
- `GET /datasets/{id}` - Get dataset by ID
- `POST /datasets` - Create new dataset
- `PUT /datasets/{id}` - Update dataset
- `DELETE /datasets/{id}` - Delete dataset

#### Violations
- `GET /violations` - Get all violation types
- `POST /violations` - Create violation type
- `DELETE /violations/{id}` - Delete violation type

#### Training
- `POST /training/start` - Start training
- `GET /training/history/{modelId}` - Get training history
- `POST /training/save-version` - Save model version

#### Recognition
- `POST /recognition/perform` - Perform recognition
- `GET /recognition/results/{modelId}` - Get recognition results

## Components

### Home
Dashboard showing system statistics:
- Total models (trained/not trained)
- Total datasets
- Total recognitions
- Total violation types
- Feature overview
- Backend connection status

### Model Management
- Grid view of all models
- Create new models with architecture and version info
- Edit model details
- Delete models
- Display model status (TRAINED/NOT_TRAINED)
- Show accuracy and version information

### Dataset Management
- Table view of all datasets
- View license plates, descriptions, and image files
- Create new datasets
- Edit dataset information
- Delete datasets

### Training Management
- Select target model
- Multi-select datasets for training
- Configure training parameters (batch size, epochs)
- Start training simulation
- View training results (accuracy, loss, precision)
- Training history table
- Save model version

### Recognition Management
- Select trained model
- Trigger recognition simulation
- View recognition results with violation classification
- Display license plate, verification status
- Show violation type and penalty amount
- Recognition history grid

### Violation Management
- View all violation types as cards
- Show violation name, penalty amount, description
- Create new violation types
- Delete violation types

## Styling

The application uses a modern purple/blue gradient theme:
- Primary color: #667eea (Purple Blue)
- Secondary color: #764ba2 (Deep Purple)
- Accent colors:
  - Success/Trained: #28a745 (Green)
  - Danger/Unverified: #dc3545 (Red)
  - Info/Status: #17a2b8 (Cyan)

### Responsive Design

All components are fully responsive and work on:
- Desktop (1200px+)
- Tablet (768px - 1199px)
- Mobile (< 768px)

## Dependencies

### Core
- `react` (18.2.0) - UI library
- `react-dom` (18.2.0) - React DOM rendering
- `react-router-dom` (6.20.0) - Routing library
- `axios` (1.6.0) - HTTP client

### Development
- `react-scripts` (5.0.1) - Build scripts
- `web-vitals` (2.1.4) - Performance metrics

## Error Handling

The application includes comprehensive error handling:
- API error alerts
- Loading states for all async operations
- Graceful fallbacks for missing data
- User-friendly error messages

## Browser Support

- Chrome (latest)
- Firefox (latest)
- Safari (latest)
- Edge (latest)

## Troubleshooting

### Backend Connection Failed
- Ensure backend is running on `http://localhost:8080`
- Check `.env.local` for correct API URL
- Verify CORS configuration on backend

### Port 3000 Already in Use
```bash
npm start -- --port 3001
```

### Module Not Found Errors
```bash
rm -rf node_modules package-lock.json
npm install
```

## Development Tips

1. **Component Structure**: Each component has its own CSS file for modular styling
2. **API Service**: Use `src/services/api.js` for all backend calls
3. **State Management**: Uses React Hooks (useState, useEffect)
4. **Error Handling**: Always wrap API calls in try-catch blocks

## Deployment

### Using create-react-app

1. Build production files:
```bash
npm run build
```

2. Deploy the `build/` folder to your hosting service

### Environment Variables for Production
Create `.env.production.local`:
```
REACT_APP_API_URL=https://your-production-api-url/api
```

## License

This project is part of the License Plate Recognition Model Management System.

---

**API Base URL**: http://localhost:8080/api  
**Default Port**: 3000  
**Node Version**: 16+
