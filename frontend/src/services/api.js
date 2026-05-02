const API_BASE_URL = process.env.REACT_APP_API_URL || 'http://localhost:8080/api';

// Model APIs
export const getModels = () => {
  return fetch(`${API_BASE_URL}/models`).then(res => res.json());
};

export const createModel = (model) => {
  return fetch(`${API_BASE_URL}/models`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(model)
  }).then(res => res.json());
};

export const updateModel = (id, model) => {
  return fetch(`${API_BASE_URL}/models/${id}`, {
    method: 'PUT',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(model)
  }).then(res => res.json());
};

export const deleteModel = (id) => {
  return fetch(`${API_BASE_URL}/models/${id}`, {
    method: 'DELETE'
  }).then(res => res.status === 204 ? { success: true } : res.json());
};

// Dataset APIs
export const getDatasets = () => {
  return fetch(`${API_BASE_URL}/datasets`).then(res => res.json());
};

// Training APIs
export const startTraining = (trainingData) => {
  return fetch(`${API_BASE_URL}/training/start`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(trainingData)
  }).then(res => res.json());
};

export const getTrainingHistory = (modelId) => {
  return fetch(`${API_BASE_URL}/training/history/${modelId}`).then(res => res.json());
};

export const saveModelVersion = (trainingResultId) => {
  return fetch(`${API_BASE_URL}/training/save/${trainingResultId}`, {
    method: 'POST'
  }).then(res => res.json());
};
