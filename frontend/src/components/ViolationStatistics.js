import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import ViolationDetailsModal from './ViolationDetailsModal';
import './ViolationStatistics.css';

const API_URL = process.env.REACT_APP_API_URL || 'http://localhost:8080/api';

function ViolationStatistics() {
  const navigate = useNavigate();
  const [startDate, setStartDate] = useState(new Date(2025, 4, 13).toISOString().split('T')[0]); // 13/05/2025
  const [endDate, setEndDate] = useState(new Date(2025, 5, 13).toISOString().split('T')[0]); // 13/06/2025
  const [statistics, setStatistics] = useState(null);
  const [vehicles, setVehicles] = useState([]);
  const [selectedVehicle, setSelectedVehicle] = useState(null);
  const [showModal, setShowModal] = useState(false);
  const [loading, setLoading] = useState(false);

  useEffect(() => {
    // Tự động load dữ liệu khi component mount
    handleSearch();
  }, []);

  const handleSearch = async () => {
    setLoading(true);
    try {
      // Fetch statistics
      const statsResponse = await fetch(
        `${API_URL}/violations/statistics?startDate=${startDate}&endDate=${endDate}`
      );
      const statsData = await statsResponse.json();
      setStatistics(statsData);

      // Fetch violating vehicles
      const vehiclesResponse = await fetch(
        `${API_URL}/violations/vehicles?startDate=${startDate}&endDate=${endDate}`
      );
      const vehiclesData = await vehiclesResponse.json();
      setVehicles(vehiclesData);
    } catch (error) {
      console.error('Error fetching data:', error);
      alert('Lỗi khi tải dữ liệu!');
    } finally {
      setLoading(false);
    }
  };

  const handleViewDetails = async (vehicle) => {
    try {
      const response = await fetch(
        `${API_URL}/violations/vehicle-details?licensePlate=${vehicle.licensePlate}&startDate=${startDate}&endDate=${endDate}`
      );
      const detailsData = await response.json();
      setSelectedVehicle(detailsData);
      setShowModal(true);
    } catch (error) {
      console.error('Error fetching details:', error);
      alert('Lỗi khi tải chi tiết vi phạm!');
    }
  };

  return (
    <div className="violation-statistics-container">
      <h1 className="page-title">📊 Thống kê mẫu vi phạm</h1>

      {/* Filter Section */}
      <div className="filter-section">
        <div className="date-inputs">
          <div className="date-group">
            <label>Ngày bắt đầu</label>
            <input
              type="date"
              value={startDate}
              onChange={(e) => setStartDate(e.target.value)}
            />
          </div>
          <div className="date-group">
            <label>Ngày kết thúc</label>
            <input
              type="date"
              value={endDate}
              onChange={(e) => setEndDate(e.target.value)}
            />
          </div>
          <button className="btn-search" onClick={handleSearch} disabled={loading}>
            {loading ? '⏳ Đang tìm...' : '🔍 Tìm'}
          </button>
        </div>
      </div>

      {/* Statistics Section */}
      {statistics && (
        <div className="statistics-section">
          <div className="stat-box total">
            <p className="stat-label">Tổng số lỗi phát hiện được là:</p>
            <p className="stat-value">{statistics.totalViolations}</p>
          </div>
          <div className="stat-box verified">
            <p className="stat-label">Số lỗi đã xác thực:</p>
            <p className="stat-value">{statistics.verifiedViolations}</p>
          </div>
          <div className="stat-box unverified">
            <p className="stat-label">Số lỗi chưa xác thực:</p>
            <p className="stat-value">{statistics.unverifiedViolations}</p>
          </div>
        </div>
      )}

      {/* Violations Table */}
      <div className="table-section">
        <h2>Danh sách xe có vi phạm</h2>
        <table className="violations-table">
          <thead>
            <tr>
              <th>Stt</th>
              <th>Biển số xe</th>
              <th>Số lần vi phạm</th>
              <th>Hành động</th>
            </tr>
          </thead>
          <tbody>
            {vehicles.length > 0 ? (
              vehicles.map((vehicle) => (
                <tr key={vehicle.licensePlate}>
                  <td>{vehicle.stt}</td>
                  <td>{vehicle.licensePlate}</td>
                  <td>{vehicle.violationCount}</td>
                  <td>
                    <button
                      className="btn-details"
                      onClick={() => handleViewDetails(vehicle)}
                    >
                      Xem chi tiết
                    </button>
                  </td>
                </tr>
              ))
            ) : (
              <tr>
                <td colSpan="4" className="no-data">
                  Không có dữ liệu vi phạm trong khoảng thời gian này
                </td>
              </tr>
            )}
          </tbody>
        </table>
      </div>

      {/* Back Button */}
      <div className="action-buttons">
        <button className="btn-back" onClick={() => navigate('/')}>
          ← Quay lại
        </button>
      </div>

      {/* Details Modal */}
      {showModal && selectedVehicle && (
        <ViolationDetailsModal
          violationDetails={selectedVehicle}
          onClose={() => setShowModal(false)}
          startDate={startDate}
          endDate={endDate}
        />
      )}
    </div>
  );
}

export default ViolationStatistics;
