import { useEffect, useState } from "react";
import { getMedicines, searchMedicine } from "../api/api";
import { useNavigate } from "react-router-dom";
import MedicineCard from "../components/MedicineCard";
import SearchBar from "../components/SearchBar";
import "../styles/Dashboard.css";

function Dashboard() {
  const [medicines, setMedicines] = useState([]);
  const [search, setSearch] = useState("");
  const [cartCount, setCartCount] = useState(
    JSON.parse(localStorage.getItem("cart"))?.length || 0
  );

  const navigate = useNavigate();

  useEffect(() => {
    loadMedicines();
  }, []);

  const loadMedicines = async () => {
    try {
      const res = await getMedicines();
      setMedicines(res.data);
    } catch (error) {
      console.log(error);
    }
  };

  const handleSearch = async () => {
    try {
      const res = await searchMedicine(search);
      setMedicines(res.data);
    } catch (error) {
      console.log(error);
      alert("Search failed");
    }
  };

  const addToCart = (medicine) => {
    let cart = JSON.parse(localStorage.getItem("cart")) || [];

    cart.push({
      ...medicine,
      quantity: 1,
    });

    localStorage.setItem("cart", JSON.stringify(cart));
    setCartCount(cart.length);

    alert(`${medicine.name} added to cart 🛒`);
  };

  return (
    <div className="dashboard-container">
      {/* Header */}
      <div className="dashboard-header">
        <h2 className="dashboard-title">Pharmacy Dashboard 💊</h2>

        <div className="dashboard-actions">
          <button
            className="nav-btn"
            onClick={() => navigate("/cart")}
          >
            🛒 Cart ({cartCount})
          </button>

          <button
            className="nav-btn"
            onClick={() => navigate("/orders")}
          >
            📦 Orders
          </button>
        </div>
      </div>

      {/* Search + Upload */}
      <SearchBar
        search={search}
        setSearch={setSearch}
        handleSearch={handleSearch}
        loadMedicines={loadMedicines}
        setMedicines={setMedicines}
      />

      <hr />

      {/* Medicines */}
      <div className="medicine-grid">
        {medicines.map((medicine) => (
          <MedicineCard
            key={medicine.id}
            medicine={medicine}
            addToCart={addToCart}
          />
        ))}
      </div>
    </div>
  );
}

export default Dashboard;