import { BrowserRouter, Routes, Route } from "react-router-dom";

import Login from "./pages/Login";
import Register from "./pages/Register";
import Dashboard from "./pages/Dashboard";
import OrderHistory from "./pages/Orders";
import Cart from "./pages/Cart";
import Orders from "./pages/Orders";

function App() {
  return (
      <Routes>

        {/* login page */}
        <Route path="/" element={<Login />} />

        {/* register page */}
        <Route path="/register" element={<Register />} />

        {/* dashboard */}
        <Route path="/dashboard" element={<Dashboard />} />

        {/* order history */}
        <Route path="/orders" element={<OrderHistory />} />

        <Route path="/cart" element={<Cart />} />

        <Route path="/orders" element={<Orders />} />



      </Routes>
  );
}

export default App;