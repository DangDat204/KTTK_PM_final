import React, { useState, useEffect } from 'react';
import axios from 'axios';
import { useLocation, useNavigate } from 'react-router-dom';
import './TrainingManagement.css';

export default function TrainingManagement() {
  const location = useLocation();
  const navigate = useNavigate();
  const [models, setModels] = useState([]);
  const [datasets, setDatasets] = useState([]);
  const [trainingHistory, setTrainingHistory] = useState([]);
  const [loading, setLoading] = useState(true);
  const [selectedModelId, setSelectedModelId] = useState('');
  const [selectedDatasets, setSelectedDatasets] = useState([]);
  const [batchSize, setBatchSize] = useState(32);
  const [epochs, setEpochs] = useState(50);
  const [training, setTraining] = useState(false);
  const [lastResult, setLastResult] = useState(null);
  const [error, setError] = useState('');
  const API_URL = process.env.REACT_APP_API_URL || 'http://localhost:8080/api';

  useEffect(() => {
    fetchData();
    // If passed from Home with selectedModel
    if (location.state?.selectedModel) {
      setSelectedModelId(location.state.selectedModel.id);
    }
  }, []);

  useEffect(() => {
    if (selectedModelId) {
      fetchTrainingHistory(selectedModelId);
    }
  }, [selectedModelId]);

  const fetchData = async () => {
    try {
      setLoading(true);
      const [modelsRes, datasetsRes] = await Promise.all([
        axios.get(`${API_URL}/models`),
        axios.get(`${API_URL}/datasets`)
      ]);
      setModels(Array.isArray(modelsRes.data) ? modelsRes.data : []);
      setDatasets(Array.isArray(datasetsRes.data) ? datasetsRes.data : []);
    } catch (error) {
      console.error('Error fetching data:', error);
      setError('Không thể tải dữ liệu');
    } finally {
      setLoading(false);
    }
  };

  const fetchTrainingHistory = async (modelId) => {
    try {
      const response = await axios.get(`${API_URL}/training/history/${modelId}`);
      setTrainingHistory(Array.isArray(response.data) ? response.data : []);
    } catch (error) {
      console.error('Error fetching training history:', error);
    }
  };

  const handleDatasetToggle = (datasetId) => {
    if (selectedDatasets.includes(datasetId)) {
      setSelectedDatasets(selectedDatasets.filter(id => id !== datasetId));
    } else {
      setSelectedDatasets([...selectedDatasets, datasetId]);
    }
  };

  const handleStartTraining = async () => {
    if (!selectedModelId) {
      setError('Vui lòng chọn một mô hình');
      return;
    }
    if (selectedDatasets.length === 0) {
      setError('Vui lòng chọn ít nhất một dataset');
      return;
    }

    try {
      setTraining(true);
      setError('');
      const response = await axios.post(`${API_URL}/training/start`, {
        modelId: parseInt(selectedModelId),
        datasetIds: selectedDatasets,
        batchSize: parseInt(batchSize),
        epochs: parseInt(epochs)
      });
      setLastResult(response.data);
      fetchTrainingHistory(selectedModelId);
      fetchData();
    } catch (error) {
      console.error('Error starting training:', error);
      setError('Lỗi khi bắt đầu huấn luyện');
    } finally {
      setTraining(false);
    }
  };

  const handleSaveVersion = async () => {
    if (!lastResult || !lastResult.id) {
      setError('Không có kết quả để lưu');
      return;
    }

    try {
      setLoading(true);
      const response = await axios.post(`${API_URL}/training/save/${lastResult.id}`);
      setError('');
      alert('✅ Kết quả đã lưu thành công!');
      fetchData();
      fetchTrainingHistory(selectedModelId);
      setLastResult(null);
    } catch (error) {
      console.error('Error saving model version:', error);
      setError('Lỗi khi lưu kết quả');
    } finally {
      setLoading(false);
    }
  };

  const handleBackToModels = () => {
    navigate('/');
  };

  if (loading) return <div className="loading">⏳ Đang tải...</div>;

  return (
    <div className="training-management">
      <div className="training-header">
        <h1>🚀 Huấn luyện mô hình</h1>
        <button className="btn-back" onClick={handleBackToModels}>
          ← Quay lại
        </button>
      </div>

      {error && <div className="error-message">{error}</div>}

      <div className="training-container">
        {/* Training Form */}
        <div className="training-form">
          <h3>⚙️ Cấu hình huấn luyện</h3>
          
          <div className="form-group">
            <label>Chọn mô hình:</label>
            <select value={selectedModelId} onChange={(e) => setSelectedModelId(e.target.value)}>
              <option value="">-- Chọn mô hình --</option>
              {models.map(model => (
                <option key={model.id} value={model.id}>
                  {model.tenMoHinh} ({model.kienTruc}) v{model.phienBan}
                </option>
              ))}
            </select>
          </div>

          <div className="form-group">
            <label>Chọn Dataset ({selectedDatasets.length} được chọn):</label>
            <div className="datasets-checklist">
              {datasets.length === 0 ? (
                <p style={{ color: '#999' }}>Không có dataset nào</p>
              ) : (
                datasets.map(dataset => (
                  <label key={dataset.id} className="checkbox-item">
                    <input
                      type="checkbox"
                      checked={selectedDatasets.includes(dataset.id)}
                      onChange={() => handleDatasetToggle(dataset.id)}
                    />
                    <span className="checkbox-label">
                      {dataset.bienSo} - {dataset.moTa}
                    </span>
                  </label>
                ))
              )}
            </div>
          </div>

          <div className="form-row">
            <div className="form-group">
              <label>Batch Size:</label>
              <input
                type="number"
                value={batchSize}
                onChange={(e) => setBatchSize(e.target.value)}
                min="1"
                max="256"
              />
            </div>

            <div className="form-group">
              <label>Epochs:</label>
              <input
                type="number"
                value={epochs}
                onChange={(e) => setEpochs(e.target.value)}
                min="1"
                max="1000"
              />
            </div>
          </div>

          <button 
            className="btn-train-start" 
            onClick={handleStartTraining}
            disabled={training}
          >
            {training ? '⏳ Đang huấn luyện...' : '▶️ Bắt đầu huấn luyện'}
          </button>
        </div>

        {/* Training Results */}
        {lastResult && (
          <div className="training-results">
            <h3>📊 Kết quả huấn luyện</h3>
            <div className="results-grid">
              <div className="result-item">
                <label>Accuracy</label>
                <div className="result-value">{lastResult.accuracy?.toFixed(2)}%</div>
              </div>
              <div className="result-item">
                <label>Loss</label>
                <div className="result-value">
                  {lastResult.lossStart?.toFixed(2)} → {lastResult.lossEnd?.toFixed(2)}
                </div>
              </div>
              <div className="result-item">
                <label>Precision</label>
                <div className="result-value">{lastResult.precision?.toFixed(2)}%</div>
              </div>
            </div>
            <div className="results-actions">
              <button className="btn-save" onClick={handleSaveVersion}>
                💾 Lưu kết quả
              </button>
              <button className="btn-train-again" onClick={() => setLastResult(null)}>
                🔄 Train lại
              </button>
            </div>
          </div>
        )}
      </div>

      {/* Training History */}
      {trainingHistory.length > 0 && (
        <div className="training-history">
          <h3>📋 Lịch sử huấn luyện</h3>
          <table>
            <thead>
              <tr>
                <th>STT</th>
                <th>Tên mô hình</th>
                <th>Trạng thái</th>
                <th>Batch Size</th>
                <th>Epochs</th>
                <th>Accuracy</th>
                <th>Precision</th>
              </tr>
            </thead>
            <tbody>
              {trainingHistory.map((config, idx) => (
                <tr key={config.id}>
                  <td>{idx + 1}</td>
                  <td>{config.moHinh?.tenMoHinh || 'N/A'}</td>
                  <td>
                    <span className={`badge badge-${config.trangThai.toLowerCase()}`}>
                      {config.trangThai}
                    </span>
                  </td>
                  <td>{config.batchSize}</td>
                  <td>{config.epochs}</td>
                  <td>{config.trainingResult?.accuracy?.toFixed(2)}% || '-'</td>
                  <td>{config.trainingResult?.precision?.toFixed(2)}% || '-'</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}
    </div>
  );
}
