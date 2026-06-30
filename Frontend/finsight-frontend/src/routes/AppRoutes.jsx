import { BrowserRouter, Routes, Route } from "react-router-dom";

import LoginPage from "../pages/auth/LoginPage";
import RegisterPage from "../pages/auth/RegisterPage";
import DashboardPage from "../pages/dashboard/DashboardPage";
import ProtectedRoute from "./ProtectedRoute";
import ExpensePage from "../pages/expense/ExpensePage";
import IncomePage from "../pages/income/IncomePage";
import BudgetPage from "../pages/budget/BudgetPage";
import ProfilePage from "../pages/profile/ProfilePage";

function AppRoutes() {
  return (
    <BrowserRouter>
      <Routes>
        <Route path="/" element={<LoginPage />} />
        <Route path="/register" element={<RegisterPage />} />
        <Route
  path="/dashboard"
  element={
    <ProtectedRoute>
      <DashboardPage />
    </ProtectedRoute>
  }
/>
<Route
  path="/expenses"
  element={
    <ProtectedRoute>
      <ExpensePage />
    </ProtectedRoute>
  }
/>
<Route
  path="/income"
  element={
    <ProtectedRoute>
      <IncomePage />
    </ProtectedRoute>
  }
/>
<Route
  path="/budgets"
  element={
    <ProtectedRoute>
      <BudgetPage />
    </ProtectedRoute>
  }
/>
<Route
  path="/profile"
  element={
    <ProtectedRoute>
      <ProfilePage />
    </ProtectedRoute>
  }
/>
      </Routes>
    </BrowserRouter>
  );
}

export default AppRoutes;