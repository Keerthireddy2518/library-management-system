import axios from "axios";

const API_BASE = "http://localhost:8080/api";

export const getDashboard = async () => {
  return await axios.get(`${API_BASE}/dashboard`);
};

export const getBooks = async () => {
  return await axios.get(`${API_BASE}/books`);
};

export const getMembers = async () => {
  return await axios.get(`${API_BASE}/members`);
};

export const getIssues = async () => {
  return await axios.get(`${API_BASE}/issues`);
};