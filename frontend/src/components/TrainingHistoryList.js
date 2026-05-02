import React, { useState, useEffect } from 'react';
import axios from 'axios';
import { useNavigate } from 'react-router-dom';
import './TrainingHistoryList.css';

export default function TrainingHistoryList() {
  const navigate = useNavigate();
  const [models, setModels] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const API_URL = process.env.REACT_APP_API_URL || 'http://localhost:8080/api';

  useEffect(() => {
    fetchModels();
  }, []);

  const fetchModels = async () => {
    try {
      setLoading(true);
      const response = await axios.get(`${API_URL}/models`);
      setModels(Array.isArray(response.data) ? response.data : []);
      setError('');
    } catch (err) {
      console.error('Error fetching models:', err);
      setError('Không thể tải danh sách mô hình');
    } finally {
      setLoading(false);
    }
  };

  const handleViewHistory = (modelId) => {
    navigate(`/training-history/${modelId}`);
  };

  if (loading) {
    return <div className="loading">⏳ Đang tải...</div>;
  }

  return (
    <div className="training-history-list">
      <div className="list-header">
        <h1>📋 Xem lịch sử huấn luyện</h1>
        <p>Chọn một mô hình để xem lịch sử huấn luyện</p>
      </div>

      {error && <div className="error-message">{error}</div>}

      <div className="models-selection">
        {models.length === 0 ? (
          <div className="empty-state">
            <p>📭 Không có mô hình nào</p>
          </div>
        ) : (
          <div className="models-grid">
            {models.map((model) => (
              <div key={model.id} className="model-card">
                <div className="model-info">
                  <h3>{model.tenMoHinh}</h3>
                  <p className="architecture">{model.kienTruc}</p>
                  <div className="model-meta">
                    <span className="badge-version">v{model.phienBan}</span>
                    <span className={`badge-status badge-${model.trangThai.toLowerCase()}`}>
                      {model.trangThai === 'TRAINED' ? '✅ Đã train' : '⏳ Chưa train'}
                    </span>
                  </div>
                  <div className="accuracy-info">
                    <p>Độ chính xác: <strong>{model.doChinhXac}%</strong></p>
                  </div>
                </div>
                <button 
                  className="btn-view-history"
                  onClick={() => handleViewHistory(model.id)}
                >
                  📊 Xem lịch sử
                </button>
              </div>
            ))}
          </div>
        )}
      </div>
    </div>
  );
}
