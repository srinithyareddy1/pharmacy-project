import { useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import { loginUser } from "../api/api";
import "../App.css";
import "../styles/Auth.css";

export default function Login() {
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");

  const navigate = useNavigate();

  const handleLogin = async () => {
    try {
      const res = await loginUser({
        email,
        password,
      });
      localStorage.setItem("user", JSON.stringify(res.data));

alert("Login successful");
navigate("/dashboard");

      alert("Login Successful");

      localStorage.setItem("email", email);

      navigate("/dashboard");
    } catch (error) {
      alert("Login failed");
    }
  };

  return (
    <div className="auth-container">
      <div className="card auth-card">
        <h2>Pharmacy Login</h2>

        <input
          type="email"
          placeholder="Enter Email"
          value={email}
          onChange={(e) => setEmail(e.target.value)}
        />

        <input
          type="password"
          placeholder="Enter Password"
          value={password}
          onChange={(e) => setPassword(e.target.value)}
        />

        <button onClick={handleLogin}>Login</button>

        <p>
          Don’t have an account?{" "}
          <Link to="/register" className="link-btn">
            Register
          </Link>
        </p>
      </div>
    </div>
  );
}