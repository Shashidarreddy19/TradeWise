import React from 'react';
import { BrowserRouter, Routes, Route, Navigate } from 'react-router-dom';
import Navbar from './components/Navbar';
import Hero from './components/Hero';
import ProblemStatement from './components/ProblemStatement';
import HowItWorks from './components/HowItWorks';
import CoreFeatures from './components/CoreFeatures';
import Footer from './components/Footer';
import ProtectedRoute from './components/ProtectedRoute';
import { isAuthenticated, getUser, clearAuth } from './services';

// Pages
import Login from './pages/Login';
import Register from './pages/Register';
import Exporter from './pages/Exporter';
import Logistics from './pages/Logistics';
import MlExportRanking from './components/MlExportRanking';
import MlModelTest from './components/MlModelTest';

// M-14, M-15, M-16: React Router implementation with protected routes and logout
function App() {
  // M-16: Logout handler
  const handleLogout = () => {
    clearAuth();
    sessionStorage.removeItem('trade_token');
    sessionStorage.removeItem('trade_user');
    window.location.href = '/';
  };

  // Helper: get dashboard path based on user role
  const getDashboardPath = () => {
    const user = getUser();
    if (!user) return '/login';
    return user.role === 'LOGISTICS' ? '/logistics' : '/exporter';
  };

  return (
    <BrowserRouter>
      <Routes>
        {/* Public Routes */}
        <Route path="/" element={<LandingPage onLogout={handleLogout} getDashboardPath={getDashboardPath} />} />
        <Route path="/login" element={<Login />} />
        <Route path="/register" element={<Register />} />

        {/* Protected Routes - Exporter */}
        <Route
          path="/exporter"
          element={
            <ProtectedRoute requiredRole="EXPORTER">
              <Exporter onLogout={handleLogout} />
            </ProtectedRoute>
          }
        />
        <Route
          path="/ml-ranking"
          element={
            <ProtectedRoute>
              <MlRankingPage />
            </ProtectedRoute>
          }
        />
        <Route
          path="/ml-test"
          element={
            <ProtectedRoute>
              <MlTestPage />
            </ProtectedRoute>
          }
        />

        {/* Protected Routes - Logistics */}
        <Route
          path="/logistics"
          element={
            <ProtectedRoute requiredRole="LOGISTICS">
              <Logistics onLogout={handleLogout} />
            </ProtectedRoute>
          }
        />

        {/* Catch all - redirect to home */}
        <Route path="*" element={<Navigate to="/" replace />} />
      </Routes>
    </BrowserRouter>
  );
}

// Landing Page Component
function LandingPage({ onLogout, getDashboardPath }) {
  const authenticated = isAuthenticated();
  const user = getUser();

  return (
    <div className="min-h-screen bg-background text-foreground flex flex-col antialiased font-sans relative overflow-x-hidden">
      {/* Decorative Subtle Warm Glow */}
      <div className="absolute top-0 left-1/2 -translate-x-1/2 w-full max-w-7xl h-[500px] bg-gradient-to-b from-primary/5 via-primary/2 to-transparent rounded-full pointer-events-none z-0"></div>

      {/* Navigation Header — auth-aware with M-16 logout */}
      <Navbar
        authenticated={authenticated}
        user={user}
        onLogout={onLogout}
        getDashboardPath={getDashboardPath}
      />

      {/* Main Sections */}
      <main className="flex-grow z-10">
        <Hero authenticated={authenticated} getDashboardPath={getDashboardPath} />
        <ProblemStatement />
        <HowItWorks />
        <CoreFeatures />
      </main>

      {/* Site Footer */}
      <Footer />
    </div>
  );
}

// ML Ranking Page Wrapper
function MlRankingPage() {
  return (
    <div className="min-h-screen bg-background text-foreground py-10 px-4">
      <div className="max-w-4xl mx-auto">
        <MlExportRanking />
      </div>
    </div>
  );
}

// ML Test Page Wrapper
function MlTestPage() {
  return (
    <div className="min-h-screen bg-background text-foreground py-10 px-4">
      <div className="max-w-5xl mx-auto">
        <MlModelTest />
      </div>
    </div>
  );
}

export default App;
