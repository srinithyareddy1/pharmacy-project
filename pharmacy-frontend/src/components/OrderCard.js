function OrderCard({ order, index, handleReorder }) {
  return (
    <div
      style={{
        border: "1px solid gray",
        padding: "20px",
        marginBottom: "20px",
        borderRadius: "10px"
      }}
    >
      <h2>Order #{index + 1}</h2>

      <p>
        <strong>Date:</strong>{" "}
        {order.orderDate
          ? new Date(order.orderDate).toLocaleString()
          : "N/A"}
      </p>

      <p>
        <strong>Medicine:</strong>{" "}
        {order.medicine ? order.medicine.name : "N/A"}

      </p>
      <p>
  <strong>Packaging:</strong>{" "}
  {order.medicine ? order.medicine.packaging : "N/A"}
</p>

      <p>
        <strong>Price:</strong> ₹
        {order.medicine ? order.medicine.price : 0}
      </p>

      <p>
        <strong>Quantity:</strong> {order.quantity}
      </p>

      <button onClick={() => handleReorder(order.id)}>
        Reorder 🔄
      </button>
    </div>
  );
}

export default OrderCard;