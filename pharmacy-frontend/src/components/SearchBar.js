import { useState } from "react";
import { uploadPrescription } from "../api/api";

function SearchBar({
  search,
  setSearch,
  handleSearch,
  loadMedicines,
  setMedicines
}) {
  const [prescription, setPrescription] = useState(null);

  const handlePrescriptionUpload = async (file) => {
    if (!file) return;

    try {
      setPrescription(file);

      const res = await uploadPrescription(file);

      if (res.data && res.data.length > 0) {
        setMedicines(res.data);
        alert("Prescription matched medicines found ✅");
      } else {
        setMedicines([]);
        alert("No medicines found in prescription");
      }
    } catch (error) {
      console.log(error);
      alert("Prescription upload failed");
    }
  };

  return (
    <div className="search-section">
      <input
        type="text"
        placeholder="Search medicine..."
        value={search}
        onChange={(e) => setSearch(e.target.value)}
      />

      <button onClick={handleSearch}>Search</button>

      <button onClick={loadMedicines}>Reset</button>

      <div className="dashboard-upload-wrapper">
  <label htmlFor="dashboardFileUpload" className="upload-btn">
    {prescription ? "✅ Prescription Uploaded" : "📎 Upload Prescription"}
  </label>

  <input
    id="dashboardFileUpload"
    type="file"
    accept=".pdf,.jpg,.jpeg,.png"
    hidden
    onChange={(e) => {
      const file = e.target.files[0];
      if (file) {
        handlePrescriptionUpload(file);
      }
    }}
  />
</div>
    </div>
  );
}

export default SearchBar;