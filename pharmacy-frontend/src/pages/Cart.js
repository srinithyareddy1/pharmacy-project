// src/pages/Cart.js

import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import "../styles/Cart.css";
import { placeOrder } from "../api/api";

export default function Cart() {
  const [cart, setCart] = useState([]);
  const [address, setAddress] = useState("");
  const [phone, setPhone] = useState("");
  const [placingOrder, setPlacingOrder] = useState(false);

  const navigate = useNavigate();

  useEffect(() => {
    const storedCart = JSON.parse(localStorage.getItem("cart")) || [];
    setCart(storedCart);
  }, []);

  const removeItem = (index) => {
    const updatedCart = [...cart];
    updatedCart.splice(index, 1);

    localStorage.setItem("cart", JSON.stringify(updatedCart));
    setCart(updatedCart);
  };

  const totalPrice = cart.reduce(
    (total, item) => total + item.price * item.quantity,
    0
  );

  const handlePlaceOrder = async () => {
    if (!address || !phone) {
      alert("Enter phone number and address");
      return;
    }

    try {
      setPlacingOrder(true);

      const user = JSON.parse(localStorage.getItem("user"));

      for (let item of cart) {
        const formData = new FormData();

        formData.append("userId", user.id);
        formData.append("medicineId", item.id);
        formData.append("quantity", item.quantity);
        formData.append("phone", phone);
        formData.append("address", address);

        await placeOrder(formData);
      }

      alert(
        "Order placed successfully ✅\nConfirmation email sent to your inbox."
      );

      localStorage.removeItem("cart");
      setCart([]);
      setAddress("");
      setPhone("");

      navigate("/orders");
    } catch (error) {
      console.log(error);
      alert("Order failed");
    } finally {
      setPlacingOrder(false);
    }
  };

  return (
    <div className="cart-container">
      <h2>My Cart 🛒</h2>

      {cart.length === 0 ? (
        <h3>Your cart is empty</h3>
      ) : (
        <>
          {cart.map((item, index) => (
            <div
              key={index}
              style={{
                border: "1px solid gray",
                padding: "15px",
                marginBottom: "10px"
              }}
            >
              <h3>{item.name}</h3>
              <p>Price: ₹{item.price}</p>
              <p>Quantity: {item.quantity}</p>

              <button onClick={() => removeItem(index)}>
                Remove ❌
              </button>
            </div>
          ))}

          <h3>Total: ₹{totalPrice}</h3>

          <input
            type="text"
            placeholder="Enter phone number"
            value={phone}
            onChange={(e) => setPhone(e.target.value)}
          />

          <br /><br />

          <textarea
            placeholder="Enter delivery address"
            rows="4"
            cols="50"
            value={address}
            onChange={(e) => setAddress(e.target.value)}
          />

          <br /><br />

          <button
            className="place-order-btn"
            onClick={handlePlaceOrder}
            disabled={placingOrder}
          >
            {placingOrder ? "Placing Order... ⏳" : "Place Order ✅"}
          </button>
        </>
      )}
    </div>
  );
}