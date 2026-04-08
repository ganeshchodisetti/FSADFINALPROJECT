import React, { useState } from "react";

function Login() {
  const [formData, setFormData] = useState({
    id: "",
    password: "",
    rememberMe: false,
  });
  const [showPassword, setShowPassword] = useState(false);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");
  const [success, setSuccess] = useState("");
  const [loginMode, setLoginMode] = useState("simple"); // simple or advanced

  const handleInputChange = (e) => {
    const { name, value, type, checked } = e.target;
    setFormData({
      ...formData,
      [name]: type === "checkbox" ? checked : value,
    });
    setError(""); // Clear error on input change
  };

  const handleSimpleLogin = async (role) => {
    if (!formData.id || !formData.password) {
      setError("Please enter both ID and Password");
      return;
    }

    setLoading(true);
    setError("");
    setSuccess("");

    try {
      const response = await fetch("http://localhost:9090/api/users/login", {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify({
          id: formData.id,
          password: formData.password,
          rememberMe: formData.rememberMe,
        }),
      });

      const data = await response.json();

      if (data.success) {
        setSuccess("Login successful! Redirecting...");
        // Store token and user info in localStorage
        localStorage.setItem("authToken", data.data.token);
        localStorage.setItem("userId", data.data.userId);
        localStorage.setItem("userRole", data.data.role);
        localStorage.setItem("userName", data.data.name);

        // Redirect based on role
        setTimeout(() => {
          if (data.data.role === "FARMER") {
            window.location.href = "/farmer";
          } else if (data.data.role === "EXPERT") {
            window.location.href = "/expert";
          } else if (data.data.role === "PUBLIC") {
            window.location.href = "/public";
          } else if (data.data.role === "ADMIN") {
            window.location.href = "/admin";
          }
        }, 1000);
      } else {
        setError(data.message || "Login failed");
      }
    } catch (err) {
      setError("Connection error. Please try again.");
      console.error("Login error:", err);
    } finally {
      setLoading(false);
    }
  };

  const handleAdvancedLogin = async () => {
    if (!formData.id || !formData.password) {
      setError("Please enter both ID and Password");
      return;
    }

    setLoading(true);
    setError("");
    setSuccess("");

    try {
      const response = await fetch("http://localhost:9090/api/users/advanced-login", {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify({
          id: formData.id,
          password: formData.password,
          rememberMe: formData.rememberMe,
        }),
      });

      const data = await response.json();

      if (data.success) {
        setSuccess("Advanced login successful!");
        // Store comprehensive user data
        localStorage.setItem("authToken", data.data.token);
        localStorage.setItem("tokenExpiry", data.data.expiresIn);
        localStorage.setItem("userId", data.data.userId);
        localStorage.setItem("userRole", data.data.role);
        localStorage.setItem("userName", data.data.name);
        localStorage.setItem("userEmail", data.data.email);
        localStorage.setItem("userPhone", data.data.phone);
        localStorage.setItem("userAddress", data.data.address);
        localStorage.setItem("userProfile", data.data.profileImage);

        // Redirect based on role
        setTimeout(() => {
          if (data.data.role === "FARMER") {
            window.location.href = "/farmer";
          } else if (data.data.role === "EXPERT") {
            window.location.href = "/expert";
          } else if (data.data.role === "PUBLIC") {
            window.location.href = "/public";
          } else if (data.data.role === "ADMIN") {
            window.location.href = "/admin";
          }
        }, 1000);
      } else {
        setError(data.message || "Login failed");
      }
    } catch (err) {
      setError("Connection error. Please try again.");
      console.error("Advanced login error:", err);
    } finally {
      setLoading(false);
    }
  };

  const styles = {
    container: {
      maxWidth: "500px",
      margin: "60px auto",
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
    modeToggle: {
      textAlign: "center",
      marginBottom: "20px",
    },
    modeButton: {
      background: "none",
      border: "none",
      color: "#007bff",
      cursor: "pointer",
      fontSize: "14px",
      textDecoration: "underline",
      marginLeft: "5px",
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
    passwordContainer: {
      position: "relative",
    },
    togglePassword: {
      position: "absolute",
      right: "10px",
      top: "35px",
      cursor: "pointer",
      color: "#666",
      fontSize: "18px",
    },
    checkbox: {
      marginRight: "8px",
      cursor: "pointer",
    },
    checkboxLabel: {
      fontSize: "14px",
      cursor: "pointer",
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
    buttonGroup: {
      display: "flex",
      gap: "10px",
      marginBottom: "15px",
    },
    button: {
      flex: 1,
      padding: "10px",
      border: "none",
      borderRadius: "4px",
      fontSize: "14px",
      cursor: "pointer",
      fontWeight: "bold",
    },
    loginButton: {
      backgroundColor: "#007bff",
      color: "white",
      padding: "12px",
      width: "100%",
      marginTop: "10px",
    },
    loginButtonHover: {
      backgroundColor: "#0056b3",
    },
    forgotPassword: {
      textAlign: "center",
      marginTop: "15px",
    },
    link: {
      color: "#007bff",
      textDecoration: "none",
      cursor: "pointer",
      fontSize: "14px",
    },
  };

  return (
    <div style={styles.container}>
      <h1 style={styles.heading}>AgriConnect</h1>
      <p style={styles.subtitle}>
        {loginMode === "simple" ? "Quick Login" : "Advanced Login"}
      </p>

      {loginMode === "simple" && (
        <div>
          <p style={styles.subtitle}>
            Try Advanced Login?{" "}
            <button
              style={styles.modeButton}
              onClick={() => setLoginMode("advanced")}
            >
              Click here
            </button>
          </p>
        </div>
      )}

      {loginMode === "advanced" && (
        <div>
          <p style={styles.subtitle}>
            Use Simple Login?{" "}
            <button
              style={styles.modeButton}
              onClick={() => setLoginMode("simple")}
            >
              Click here
            </button>
          </p>
        </div>
      )}

      {error && <div style={styles.error}>❌ {error}</div>}
      {success && <div style={styles.success}>✅ {success}</div>}

      <div style={styles.formGroup}>
        <label style={styles.label}>User ID / Email</label>
        <input
          type="text"
          name="id"
          value={formData.id}
          onChange={handleInputChange}
          placeholder="Enter your email or ID"
          style={styles.input}
          disabled={loading}
        />
      </div>

      <div style={styles.formGroup}>
        <label style={styles.label}>Password</label>
        <div style={styles.passwordContainer}>
          <input
            type={showPassword ? "text" : "password"}
            name="password"
            value={formData.password}
            onChange={handleInputChange}
            placeholder="Enter your password"
            style={styles.input}
            disabled={loading}
          />
          <span
            style={styles.togglePassword}
            onClick={() => setShowPassword(!showPassword)}
            title={showPassword ? "Hide password" : "Show password"}
          >
            {showPassword ? "👁️" : "👁️‍🗨️"}
          </span>
        </div>
      </div>

      <div style={styles.formGroup}>
        <label>
          <input
            type="checkbox"
            name="rememberMe"
            checked={formData.rememberMe}
            onChange={handleInputChange}
            style={styles.checkbox}
            disabled={loading}
          />
          <span style={styles.checkboxLabel}>Remember me</span>
        </label>
      </div>

      {loginMode === "simple" ? (
        <div>
          <button
            style={{ ...styles.loginButton, opacity: loading ? 0.6 : 1 }}
            onClick={handleSimpleLogin}
            disabled={loading}
          >
            {loading ? "Logging in..." : "Login"}
          </button>
        </div>
      ) : (
        <div>
          <button
            style={{ ...styles.loginButton, opacity: loading ? 0.6 : 1 }}
            onClick={handleAdvancedLogin}
            disabled={loading}
          >
            {loading ? "Logging in..." : "Advanced Login"}
          </button>
        </div>
      )}

      <div style={styles.forgotPassword}>
        <a style={styles.link} href="/register">
          Create Account
        </a>
        <span> | </span>
        <a style={styles.link} href="/reset-password">
          Forgot Password?
        </a>
      </div>
    </div>
  );
}

export default Login;
