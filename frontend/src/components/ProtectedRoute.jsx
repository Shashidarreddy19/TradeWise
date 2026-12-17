import { Navigate, useLocation } from 'react-router-dom';
import { isAuthenticated, getUser } from '../services';

/**
 * M-15: Protected Route Component
 * Ensures user is authenticated before accessing protected routes
 * Redirects to login with return URL for post-login navigation
 */
export default function ProtectedRoute({ children, requiredRole }) {
  const location = useLocation();
  const authenticated = isAuthenticated();
  const user = getUser();

  // Not authenticated → redirect to login with return URL
  if (!authenticated) {
    return <Navigate to="/login" state={{ from: location.pathname }} replace />;
  }

  // Authenticated but wrong role → redirect to correct dashboard
  if (requiredRole && user?.role !== requiredRole) {
    const correctPath = user?.role === 'LOGISTICS' ? '/logistics' : '/exporter';
    return <Navigate to={correctPath} replace />;
  }

  // Authenticated and correct role → render children
  return children;
}
