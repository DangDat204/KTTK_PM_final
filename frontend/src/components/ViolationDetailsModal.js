import React, { useState } from 'react';
import './ViolationDetailsModal.css';

const API_URL = process.env.REACT_APP_API_URL || 'http://localhost:8080/api';

function ViolationDetailsModal({ violationDetails, onClose, startDate, endDate }) {
  const [violations, setViolations] = useState(violationDetails.violations || []);

  const formatCurrency = (amount) => {
    if (!amount) return '0₫';
    return new Intl.NumberFormat('vi-VN', { style: 'currency', currency: 'VND' }).format(amount);
  };

  const formatDate = (dateString) => {
    if (!dateString) return '';
    const date = new Date(dateString);
    return date.toLocaleDateString('vi-VN');
  };

  const handleVerify = async (violationId, index) => {
    try {
      const response = await fetch(`${API_URL}/violations/verify/${violationId}`, {
        method: 'PUT',
      });

      if (response.ok) {
        // Update local state
        const updatedViolations = [...violations];
        updatedViolations[index].verificationStatus = 'verified';
        setViolations(updatedViolations);
        alert('Xác thực vi phạm thành công!');
      }
    } catch (error) {
      console.error('Error verifying violation:', error);
      alert('Lỗi khi xác thực vi phạm!');
    }
  };

  return (
    <div className="modal-overlay" onClick={onClose}>
      <div className="modal-content" onClick={(e) => e.stopPropagation()}>
        <div className="modal-header">
          <h2>Chi tiết lỗi</h2>
          <button className="btn-close" onClick={onClose}>✕</button>
        </div>

        <div className="modal-body">
          <div className="vehicle-info">
            <p><strong>Biển số vi phạm:</strong> <span className="license-plate">{violationDetails.licensePlate}</span></p>
          </div>

          <table className="violations-detail-table">
            <thead>
              <tr>
                <th>STT</th>
                <th>Loại vi phạm</th>
                <th>Mức phạt</th>
                <th>Ngày</th>
                <th>Trạng thái xác thực</th>
                <th>Hình ảnh</th>
                <th>Tùy chọn</th>
              </tr>
            </thead>
            <tbody>
              {violations.length > 0 ? (
                violations.map((violation, index) => (
                  <tr key={violation.id}>
                    <td>{violation.stt}</td>
                    <td>{violation.violationType}</td>
                    <td>{formatCurrency(violation.penaltyAmount)}</td>
                    <td>{formatDate(violation.detectionDate)}</td>
                    <td>
                      <span className={`status-badge ${violation.verificationStatus}`}>
                        {violation.verificationStatus === 'verified' ? '✅ Đã xác thực' : '⏳ Chưa xác thực'}
                      </span>
                    </td>
                    <td>
                      <button className="btn-image">•••••••••</button>
                    </td>
                    <td>
                      {violation.verificationStatus === 'unverified' ? (
                        <button
                          className="btn-action verify"
                          onClick={() => handleVerify(violation.id, index)}
                        >
                          Xác thực
                        </button>
                      ) : (
                        <span className="status-verified">✓</span>
                      )}
                    </td>
                  </tr>
                ))
              ) : (
                <tr>
                  <td colSpan="7" className="no-data">
                    Không có dữ liệu
                  </td>
                </tr>
              )}
            </tbody>
          </table>

          <div className="total-penalty">
            <p>Tổng mức phạt: <strong>{formatCurrency(violationDetails.totalPenalty)}</strong></p>
          </div>
        </div>

        <div className="modal-footer">
          <button className="btn-close-modal" onClick={onClose}>Xong</button>
        </div>
      </div>
    </div>
  );
}

export default ViolationDetailsModal;
