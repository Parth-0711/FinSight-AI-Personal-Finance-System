import { Link } from "react-router-dom";

function Sidebar() {
  return (
    <div
      className="bg-dark text-white p-3"
      style={{
        width: "250px",
        minHeight: "100vh"
      }}
    >
      <h4>FinSight</h4>

      <hr />

      <Link
        to="/dashboard"
        className="d-block text-white mb-2 text-decoration-none"
      >
        Dashboard
      </Link>

      <Link
        to="/expenses"
        className="d-block text-white mb-2 text-decoration-none"
      >
        Expenses
      </Link>

      <Link
  to="/income"
  className="d-block text-white mb-2 text-decoration-none"
>
  Income
</Link>

      <Link
  to="/budgets"
  className="d-block text-white mb-2 text-decoration-none"
>
  Budgets
</Link>

      <Link
  to="/profile"
  className="d-block text-white mb-2 text-decoration-none"
>
  Profile
</Link>

    </div>
  );
}

export default Sidebar;