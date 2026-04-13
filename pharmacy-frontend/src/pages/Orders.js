import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import { getOrderHistory, reorderMedicine } from "../api/api";
import OrderCard from "../components/OrderCard";

export default function Orders() {
  const [orders, setOrders] = useState([]);
  const [loading, setLoading] = useState(true);

  const navigate = useNavigate();

  const user = JSON.parse(localStorage.getItem("user"));

  const loadOrders = async () => {
    try {
      setLoading(true);

      const res = await getOrderHistory(user.id);

      setOrders(res.data);
    } catch (error) {
      console.log(error);
      alert("Failed to load orders");
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    loadOrders();
  }, []);

  const handleReorder = async (orderId) => {
    try {
      await reorderMedicine(orderId);

      alert("Reordered successfully ✅");

      navigate("/cart");
    } catch (error) {
      console.log(error);
      alert("Reorder failed");
    }
  };

  if (loading) {
    return (
      <div className="orders-page">
        <h2>Loading orders... ⏳</h2>
      </div>
    );
  }

  return (
    <div className="orders-page">
      <h2>Order History 📦</h2>

      {orders.length === 0 ? (
        <h3>No orders yet</h3>
      ) : (
        orders.map((order, index) => (
          <OrderCard
            key={order.id}
            order={order}
            index={index}
            handleReorder={handleReorder}
          />
        ))
      )}
    </div>
  );
}