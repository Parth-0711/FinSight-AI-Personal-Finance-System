import { useNavigate } from "react-router-dom";

function Navbar() {

  const navigate = useNavigate();

  const handleLogout = () => {

    localStorage.removeItem("token");

    navigate("/");
  };

  return (
    <div
      className="bg-light p-3 border-bottom d-flex justify-content-between"
    >
      <h5>FinSight Dashboard</h5>

      <button
        className="btn btn-danger"
        onClick={handleLogout}
      >
        Logout
      </button>
    </div>
  );
}

export default Navbar;