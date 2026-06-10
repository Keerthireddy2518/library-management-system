import React, { useEffect, useState } from "react";
import { getDashboard } from "../services/api";

function Dashboard() {
  const [data, setData] = useState({
    totalBooks: 0,
    totalMembers: 0,
    issuedBooks: 0,
    totalFine: 0
  });

  useEffect(() => {
    loadDashboard();
  }, []);

  const loadDashboard = async () => {
    try {
      const res = await getDashboard();
      setData(res.data);
    } catch (error) {
      console.error("Dashboard API error:", error);
    }
  };

  return (
    <div>
      <h1>📚 LibraFlow Dashboard</h1>

      <div>Total Books: {data.totalBooks}</div>
      <div>Total Members: {data.totalMembers}</div>
      <div>Issued Books: {data.issuedBooks}</div>
      <div>Total Fine: ₹{data.totalFine}</div>
    </div>
  );
}

export default Dashboard;