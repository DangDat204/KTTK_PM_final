import React, { useState, useEffect } from 'react';
import axios from 'axios';
import { useParams, useNavigate } from 'react-router-dom';
import './TrainingHistory.css';

export default function TrainingHistory() {
  const { modelId } = useParams();
  const navigate = useNavigate();
  const [model, setModel] = useState(null);
  const [trainingHistory, setTrainingHistory] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const API_URL = process.env.REACT_APP_API_URL || 'http://localhost:8080/api';

  useEffect(() => {
    fetchData();
  }, [modelId]);

  const fetchData = async () => {
    try {
      setLoading(true);
      // Fetch model info
      const modelRes = await axios.get(`${API_URL}/models/${modelId}`);
      setModel(modelRes.data);

      // Fetch training history
      const historyRes = await axios.get(`${API_URL}/training/history-detailed/${modelId}`);
      setTrainingHistory(Array.isArray(historyRes.data) ? historyRes.data : []);
      setError('');
    } catch (err) {
      console.error('Error fetching data:', err);
      setError('Không thể tải dữ liệu');
    } finally {
      setLoading(false);
    }
  };

  const handleBackToModels = () => {
    navigate('/');
  };

  if (loading) {
    return <div className="loading">⏳ Đang tải...</div>;
  }

  return (
    <div className="training-history-page">
      <div className="history-header">
        <div className="header-content">
          <h1>📋 Lịch sử huấn luyện</h1>
          {model && (
            <p className="model-info">
              Mô hình: <strong>{model.tenMoHinh}</strong> ({model.kienTruc}) - v{model.phienBan}
            </p>
          )}
        </div>
        <button className="btn-back" onClick={handleBackToModels}>
          ← Quay lại
        </button>
      </div>

      {error && <div className="error-message">{error}</div>}

      <div className="history-content">
        {trainingHistory.length > 0 ? (
          <div className="table-wrapper">
            <table className="history-table">
              <thead>
                <tr>
                  <th>STT</th>
                  <th>Trạng thái</th>
                  <th>Batch Size</th>
                  <th>Epochs</th>
                  <th>Số mẫu</th>
                  <th>Accuracy</th>
                  <th>Precision</th>
                  <th>Loss (Start → End)</th>
                  <th>Thời gian</th>
                </tr>
              </thead>
              <tbody>
                {trainingHistory.map((config, idx) => (
                  <tr key={config.id}>
                    <td>{idx + 1}</td>
                    <td>
                      <span className="badge badge-done">
                        ✅ Hoàn thành
                      </span>
                    </td>
                    <td>{config.batchSize}</td>
                    <td>{config.epochs}</td>
                    <td>{config.soLuongMau}</td>
                    <td className="metric-value">{config.accuracy ? config.accuracy.toFixed(2) + '%' : '-'}</td>
                    <td className="metric-value">{config.precision ? config.precision.toFixed(2) + '%' : '-'}</td>
                    <td className="metric-value">
                      {config.lossStart && config.lossEnd 
                        ? config.lossStart.toFixed(3) + ' → ' + config.lossEnd.toFixed(3)
                        : '-'
                      }
                    </td>
                    <td>{config.trainingTime ? new Date(config.trainingTime).toLocaleString('vi-VN') : '-'}</td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        ) : (
          <div className="empty-state">
            <p>📭 Chưa có lịch sử huấn luyện cho mô hình này</p>
          </div>
        )}
      </div>
    </div>
  );
}
