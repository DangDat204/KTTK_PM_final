import React, { useState, useEffect } from 'react';
import axios from 'axios';
import { useNavigate } from 'react-router-dom';
import './Home.css';

export default function Home() {
  const [models, setModels] = useState([]);
  const [showCreateModal, setShowCreateModal] = useState(false);
  const [newModel, setNewModel] = useState({
    tenMoHinh: '',
    kienTruc: '',
    phienBan: 'V1.0'
  });
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const navigate = useNavigate();
  const API_URL = process.env.REACT_APP_API_URL || 'http://localhost:8080/api';

  useEffect(() => {
    fetchModels();
  }, []);

  const fetchModels = async () => {
    try {
      setLoading(true);
      const response = await axios.get(`${API_URL}/models`);
      setModels(response.data);
      setError('');
    } catch (err) {
      console.error('Error fetching models:', err);
      setError('Không thể tải danh sách mô hình');
    } finally {
      setLoading(false);
    }
  };

  const handleCreateModel = async () => {
    if (!newModel.tenMoHinh || !newModel.kienTruc) {
      setError('Vui lòng nhập tên mô hình và kiến trúc');
      return;
    }

    try {
      setLoading(true);
      await axios.post(`${API_URL}/models`, {
        tenMoHinh: newModel.tenMoHinh,
        kienTruc: newModel.kienTruc,
        phienBan: newModel.phienBan,
        trangThai: 'NOT_TRAINED',
        doChinhXac: 0
      });
      
      setNewModel({ tenMoHinh: '', kienTruc: '', phienBan: 'V1.0' });
      setShowCreateModal(false);
      setError('');
      fetchModels();
    } catch (err) {
      console.error('Error creating model:', err);
      setError('Không thể tạo mô hình');
    } finally {
      setLoading(false);
    }
  };

  const handleDeleteModel = async (id) => {
    if (!window.confirm('Bạn có chắc muốn xóa mô hình này?')) return;

    try {
      setLoading(true);
      await axios.delete(`${API_URL}/models/${id}`);
      fetchModels();
    } catch (err) {
      console.error('Error deleting model:', err);
      setError('Không thể xóa mô hình');
    } finally {
      setLoading(false);
    }
  };

  const handleTrainModel = (model) => {
    navigate('/training', { state: { selectedModel: model } });
  };

  const handleViewHistory = (model) => {
    navigate(`/training-history/${model.id}`);
  };

  const handleViewViolationStatistics = () => {
    navigate('/violation-statistics');
  };

  if (loading) {
    return <div className="loading">⏳ Đang tải...</div>;
  }

  return (
    <div className="home-container">
      <div className="home-header">
        <h1>📊 Danh sách Mô hình</h1>
        <div className="header-buttons">
          <button 
            className="btn-create"
            onClick={() => setShowCreateModal(true)}
          >
            ➕ Tạo mô hình mới
          </button>
          <button 
            className="btn-statistics"
            onClick={handleViewViolationStatistics}
          >
            📈 Thống kê mẫu vi phạm
          </button>
        </div>
      </div>

      {error && <div className="error-message">{error}</div>}

      <div className="models-table">
        <table>
          <thead>
            <tr>
              <th>STT</th>
              <th>Tên mô hình</th>
              <th>Kiến trúc</th>
              <th>Phiên bản</th>
              <th>Độ chính xác</th>
              <th>Trạng thái</th>
              <th>Tùy chọn</th>
            </tr>
          </thead>
          <tbody>
            {models.length === 0 ? (
              <tr>
                <td colSpan="7" style={{ textAlign: 'center', padding: '20px' }}>
                  Chưa có mô hình nào
                </td>
              </tr>
            ) : (
              models.map((model, idx) => (
                <tr key={model.id}>
                  <td>{idx + 1}</td>
                  <td>{model.tenMoHinh}</td>
                  <td>{model.kienTruc}</td>
                  <td>
                    <span className="badge badge-version">{model.phienBan}</span>
                  </td>
                  <td>{model.doChinhXac}%</td>
                  <td>
                    <span className={`badge badge-${model.trangThai.toLowerCase()}`}>
                      {model.trangThai === 'TRAINED' ? '✅ Đã train' : '⏳ Chưa train'}
                    </span>
                  </td>
                  <td>
                    <button 
                      className="btn-train"
                      onClick={() => handleTrainModel(model)}
                    >
                      🚀 Train
                    </button>
                    <button 
                      className="btn-history"
                      onClick={() => handleViewHistory(model)}
                    >
                      📋 Lịch sử
                    </button>
                    <button 
                      className="btn-delete"
                      onClick={() => handleDeleteModel(model.id)}
                    >
                      🗑️
                    </button>
                  </td>
                </tr>
              ))
            )}
          </tbody>
        </table>
      </div>

      {/* Create Model Modal */}
      {showCreateModal && (
        <div className="modal-overlay" onClick={() => setShowCreateModal(false)}>
          <div className="modal-content" onClick={(e) => e.stopPropagation()}>
            <div className="modal-header">
              <h2>Tạo mô hình mới</h2>
              <button 
                className="close-btn"
                onClick={() => setShowCreateModal(false)}
              >
                ✕
              </button>
            </div>
            <div className="modal-body">
              <div className="form-group">
                <label>Tên mô hình:</label>
                <input 
                  type="text"
                  placeholder="Nhập tên mô hình"
                  value={newModel.tenMoHinh}
                  onChange={(e) => setNewModel({...newModel, tenMoHinh: e.target.value})}
                />
              </div>
              <div className="form-group">
                <label>Kiến trúc:</label>
                <input 
                  type="text"
                  placeholder="VD: CNN, ResNet50, YOLOv8"
                  value={newModel.kienTruc}
                  onChange={(e) => setNewModel({...newModel, kienTruc: e.target.value})}
                />
              </div>
              <div className="form-group">
                <label>Phiên bản:</label>
                <input 
                  type="text"
                  placeholder="VD: V1.0"
                  value={newModel.phienBan}
                  onChange={(e) => setNewModel({...newModel, phienBan: e.target.value})}
                />
              </div>
            </div>
            <div className="modal-footer">
              <button 
                className="btn-cancel"
                onClick={() => setShowCreateModal(false)}
              >
                Hủy
              </button>
              <button 
                className="btn-submit"
                onClick={handleCreateModel}
                disabled={loading}
              >
                {loading ? '⏳ Tạo...' : '✅ Tạo mô hình'}
              </button>
            </div>
          </div>
        </div>
      )}
    </div>
  );
}
