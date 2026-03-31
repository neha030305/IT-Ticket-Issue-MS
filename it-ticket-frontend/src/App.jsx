import { BrowserRouter, Routes, Route } from "react-router-dom";
import CreateTicket from "./pages/CreateTicket";
import './App.css'
import Login from './pages/Login';
import Register from './pages/Register';
import MyTickets from './pages/MyTickets';
import AdminPanel from './pages/AdminPanel';
import ProtectedRoute from './components/ProtectedRoute';

function App() {

  return (
     <BrowserRouter>
      <Routes>

        <Route path="/login" element={<Login />} />
        <Route path="/register" element={<Register />} />

        <Route path="/" element={
          <ProtectedRoute role="USER">
            <CreateTicket />
          </ProtectedRoute>
        } />

        <Route path="/tickets" element={
          <ProtectedRoute role="USER">
            <MyTickets />
          </ProtectedRoute>
        } />

        <Route path="/admin" element={
          <ProtectedRoute role="ADMIN">
            <AdminPanel />
          </ProtectedRoute>
        } />

      </Routes>
    </BrowserRouter>
  )
}

export default App;
