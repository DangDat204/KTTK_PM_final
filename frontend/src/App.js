import React, { useState } from 'react';
import { BrowserRouter as Router, Routes, Route, Link } from 'react-router-dom';
import TrainingManagement from './components/TrainingManagement';
import TrainingHistory from './components/TrainingHistory';
import ViolationStatistics from './components/ViolationStatistics';
import Home from './components/Home';
import './App.css';

function App() {
  const [activeRoute, setActiveRoute] = useState('home');

  return (
    <Router>
      <div className="app">
        <header className="app-header">
          <div className="header-container">
            <h1 className="app-title">🚗 License Plate Recognition - Model Training</h1>
            <nav className="navbar">
              <Link
                to="/"
                className={`nav-link ${activeRoute === 'home' ? 'active' : ''}`}
                onClick={() => setActiveRoute('home')}
              >
                📊 Danh sách mô hình
              </Link>
              <Link
                to="/training"
                className={`nav-link ${activeRoute === 'training' ? 'active' : ''}`}
                onClick={() => setActiveRoute('training')}
              >
                🚀 Huấn luyện
              </Link>
            </nav>
          </div>
        </header>

        <main className="app-main">
          <Routes>
            <Route path="/" element={<Home />} />
            <Route path="/training" element={<TrainingManagement />} />
            <Route path="/training-history/:modelId" element={<TrainingHistory />} />
            <Route path="/violation-statistics" element={<ViolationStatistics />} />
          </Routes>
        </main>

        <footer className="app-footer">
          <p>&copy; 2026 License Plate Recognition Model Management System. All rights reserved.</p>
        </footer>
      </div>
    </Router>
  );
}

export default App;
