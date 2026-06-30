import { useState } from "react";
import { loginUser } from "../../services/authService";
import { useNavigate } from "react-router-dom";
import { Link } from "react-router-dom";

function LoginPage() {

    const navigate = useNavigate();

  const [formData, setFormData] = useState({
    email: "",
    password: ""
  });

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    try {

      const response =
        await loginUser(formData);

      localStorage.setItem(
        "token",
        response.token
      );

      navigate("/dashboard");

      console.log(response);

    } catch (error) {

      alert("Invalid Credentials");

      console.log(error);
    }
  };

  return (
    <div className="container mt-5">

      <h2>Login</h2>

      <form onSubmit={handleSubmit}>

        <input
          className="form-control mb-3"
          placeholder="Email"
          name="email"
          onChange={handleChange}
        />

        <input
          type="password"
          className="form-control mb-3"
          placeholder="Password"
          name="password"
          onChange={handleChange}
        />

        <button
          className="btn btn-primary"
          type="submit"
        >
          Login
        </button>

        <p className="mt-3 text-center">
  Don't have an account?{" "}
  <Link to="/register">
    Register here
  </Link>
</p>

      </form>
    </div>
  );
}

export default LoginPage;