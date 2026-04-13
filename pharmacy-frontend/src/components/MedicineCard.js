
function MedicineCard({ medicine, addToCart }) {
  return (
    <div className="medicine-card"
      style={{
        border: "1px solid gray",
        margin: "10px",
        padding: "20px"
      }}
    >
      <h3>{medicine.name}</h3>
      <p>Category: {medicine.category}</p>
      <p>Price: ₹{medicine.price}</p>
      <p>Stock: {medicine.stock}</p>
      <p>Dosage: {medicine.dosage}</p>
      <p>Packaging: {medicine.packaging}</p>

      <button onClick={() => addToCart(medicine)}>
        Add to Cart 🛒
      </button>
    </div>
  );
}
export default MedicineCard;