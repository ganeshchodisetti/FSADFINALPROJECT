import React, { useState } from "react";

function Register() {
  const [formData, setFormData] = useState({
    name: "",
    email: "",
    password: "",
    confirmPassword: "",
    phone: "",
    address: "",
    role: "PUBLIC",
  });
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");
  const [success, setSuccess] = useState("");
  const [showPassword, setShowPassword] = useState(false);

  const handleInputChange = (e) => {
    const { name, value } = e.target;
    setFormData({
      ...formData,
      [name]: value,
    });
    setError("");
  };

  const validateForm = () => {
    if (!formData.name || !formData.email || !formData.password) {
      setError("Name, Email, and Password are required");
      return false;
    }
    if (formData.password !== formData.confirmPassword) {
      setError("Passwords do not match");
      return false;
    }
    if (formData.password.length < 4) {
      setError("Password must be at least 4 characters");
      return false;
    }
    return true;
  };

  const handleRegister = async () => {
    if (!validateForm()) return;

    setLoading(true);
    setError("");
    setSuccess("");

    try {
      const response = await fetch("http://localhost:9090/api/users/register", {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify({
          name: formData.name,
          email: formData.email,
          password: formData.password,
          phone: formData.phone,
          address: formData.address,
          role: formData.role,
        }),
      });

      const data = await response.json();

      if (data.success) {
        setSuccess("Registration successful! Redirecting to login...");
        setTimeout(() => {
          window.location.href = "/login";
        }, 2000);
      } else {
        setError(data.message || "Registration failed");
      }
    } catch (err) {
      setError("Connection error. Please try again.");
      console.error("Register error:", err);
    } finally {
      setLoading(false);
    }
  };

  const styles = {
    container: {
      maxWidth: "500px",
      margin: "40px auto",
      padding: "30px",
      border: "1px solid #ddd",
      borderRadius: "8px",
      boxShadow: "0 2px 10px rgba(0,0,0,0.1)",
      fontFamily: "Arial, sans-serif",
    },
    heading: {
      textAlign: "center",
      color: "#333",
      marginBottom: "10px",
      fontSize: "28px",
    },
    subtitle: {
      textAlign: "center",
      color: "#666",
      marginBottom: "25px",
      fontSize: "14px",
    },
    formGroup: {
      marginBottom: "15px",
    },
    label: {
      display: "block",
      marginBottom: "5px",
      fontWeight: "bold",
      color: "#333",
      fontSize: "14px",
    },
    input: {
      width: "100%",
      padding: "10px",
      border: "1px solid #ddd",
      borderRadius: "4px",
      fontSize: "14px",
      boxSizing: "border-box",
    },
    select: {
      width: "100%",
      padding: "10px",
      border: "1px solid #ddd",
      borderRadius: "4px",
      fontSize: "14px",
      boxSizing: "border-box",
    },
    error: {
      color: "#dc3545",
      backgroundColor: "#f8d7da",
      padding: "10px",
      borderRadius: "4px",
      marginBottom: "15px",
      fontSize: "14px",
    },
    success: {
      color: "#155724",
      backgroundColor: "#d4edda",
      padding: "10px",
      borderRadius: "4px",
      marginBottom: "15px",
      fontSize: "14px",
    },
    button: {
      width: "100%",
      padding: "12px",
      backgroundColor: "#28a745",
      color: "white",
      border: "none",
      borderRadius: "4px",
      fontSize: "16px",
      cursor: "pointer",
      fontWeight: "bold",
      marginTop: "10px",
    },
    link: {
      color: "#007bff",
      textDecoration: "none",
      cursor: "pointer",
      fontSize: "14px",
    },
    loginLink: {
      textAlign: "center",
      marginTop: "15px",
    },
  };

  return (
    <div style={styles.container}>
      <h1 style={styles.heading}>Create Account</h1>
      <p style={styles.subtitle}>Join AgriConnect Community</p>

      {error && <div style={styles.error}>❌ {error}</div>}
      {success && <div style={styles.success}>✅ {success}</div>}

      <div style={styles.formGroup}>
        <label style={styles.label}>Full Name *</label>
        <input
          type="text"
          name="name"
          value={formData.name}
          onChange={handleInputChange}
          placeholder="Enter your full name"
          style={styles.input}
          disabled={loading}
        />
      </div>

      <div style={styles.formGroup}>
        <label style={styles.label}>Email *</label>
        <input
          type="email"
          name="email"
          value={formData.email}
          onChange={handleInputChange}
          placeholder="Enter your email"
          style={styles.input}
          disabled={loading}
        />
      </div>

      <div style={styles.formGroup}>
        <label style={styles.label}>Password *</label>
        <input
          type={showPassword ? "text" : "password"}
          name="password"
          value={formData.password}
          onChange={handleInputChange}
          placeholder="Enter password (min 4 characters)"
          style={styles.input}
          disabled={loading}
        />
      </div>

      <div style={styles.formGroup}>
        <label style={styles.label}>Confirm Password *</label>
        <input
          type={showPassword ? "text" : "password"}
          name="confirmPassword"
          value={formData.confirmPassword}
          onChange={handleInputChange}
          placeholder="Confirm password"
          style={styles.input}
          disabled={loading}
        />
        <small>
          <input
            type="checkbox"
            checked={showPassword}
            onChange={() => setShowPassword(!showPassword)}
          />
          Show passwords
        </small>
      </div>

      <div style={styles.formGroup}>
        <label style={styles.label}>Role</label>
        <select
          name="role"
          value={formData.role}
          onChange={handleInputChange}
          style={styles.select}
          disabled={loading}
        >
          <option value="PUBLIC">Public User</option>
          <option value="FARMER">Farmer</option>
          <option value="EXPERT">Expert</option>
        </select>
      </div>

      <div style={styles.formGroup}>
        <label style={styles.label}>Phone (Optional)</label>
        <input
          type="tel"
          name="phone"
          value={formData.phone}
          onChange={handleInputChange}
          placeholder="Enter your phone number"
          style={styles.input}
          disabled={loading}
        />
      </div>

      <div style={styles.formGroup}>
        <label style={styles.label}>Address (Optional)</label>
        <input
          type="text"
          name="address"
          value={formData.address}
          onChange={handleInputChange}
          placeholder="Enter your address"
          style={styles.input}
          disabled={loading}
        />
      </div>

      <button
        style={{ ...styles.button, opacity: loading ? 0.6 : 1 }}
        onClick={handleRegister}
        disabled={loading}
      >
        {loading ? "Creating Account..." : "Create Account"}
      </button>

      <div style={styles.loginLink}>
        Already have an account?{" "}
        <a style={styles.link} href="/login">
          Login here
        </a>
      </div>
    </div>
  );
}

export default Register;
