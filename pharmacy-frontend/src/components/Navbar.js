function Navbar({ cartCount, navigate }) {
  return (
    <div className="dashboard-navbar"
      style={{
        display: "flex",
        justifyContent: "space-between",
        alignItems: "center",
        padding: "15px",
        backgroundColor: "#007bff",
        color: "white"
      }}
    >
      <h2>Pharmacy 💊</h2>

      <div>
        <button
          onClick={() => navigate("/cart")}
          style={{ marginRight: "10px" }}
        >
          Cart 🛒 ({cartCount})
        </button>

        <button
          onClick={() => navigate("/orders")}
          style={{ marginRight: "10px" }}
        >
          Orders 📦
        </button>

        <button
          onClick={() => {
            localStorage.removeItem("email");
            navigate("/");
          }}
        >
          Logout
        </button>
      </div>
    </div>
  );
}
export default  Navbar;