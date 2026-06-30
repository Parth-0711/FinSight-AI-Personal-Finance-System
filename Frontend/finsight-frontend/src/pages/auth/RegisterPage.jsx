import { useState } from "react";
import { registerUser } from "../../services/authService";
import { Link } from "react-router-dom";

function RegisterPage() {

  const [formData, setFormData] = useState({
    name: "",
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
        await registerUser(formData);

      alert(response);

    } catch (error) {

      alert("Registration Failed");

      console.log(error);
    }
  };

  return (
    <div className="container mt-5">

      <h2>Register</h2>

      <form onSubmit={handleSubmit}>

        <input
          className="form-control mb-3"
          placeholder="Name"
          name="name"
          onChange={handleChange}
        />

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
          Register
        </button>

        <p className="mt-3 text-center">
  Already have an account?{" "}
  <Link to="/">
    Login here
  </Link>
</p>

      </form>
    </div>
  );
}

export default RegisterPage;