import React, { useState } from "react";

function ResetPassword() {
  const [step, setStep] = useState(1); // 1: Email, 2: Reset
  const [email, setEmail] = useState("");
  const [newPassword, setNewPassword] = useState("");
  const [confirmPassword, setConfirmPassword] = useState("");
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");
  const [success, setSuccess] = useState("");
  const [showPassword, setShowPassword] = useState(false);

  const handleEmailSubmit = () => {
    if (!email) {
      setError("Please enter your email");
      return;
    }
    setError("");
    setSuccess("Verification link sent to your email. (Demo: Proceed to reset)");
    setStep(2);
  };

  const handlePasswordReset = async () => {
    if (!newPassword || !confirmPassword) {
      setError("Please enter both passwords");
      return;
    }
    if (newPassword !== confirmPassword) {
      setError("Passwords do not match");
      return;
    }
    if (newPassword.length < 4) {
      setError("Password must be at least 4 characters");
      return;
    }

    setLoading(true);
    setError("");

    // Simulate API call
    setTimeout(() => {
      setSuccess("Password reset successful! Redirecting to login...");
      setTimeout(() => {
        window.location.href = "/login";
      }, 2000);
    }, 1000);
  };

  const styles = {
    container: {
      maxWidth: "400px",
      margin: "80px auto",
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
      fontSize: "24px",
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
      backgroundColor: "#007bff",
      color: "white",
      border: "none",
      borderRadius: "4px",
      fontSize: "16px",
      cursor: "pointer",
      fontWeight: "bold",
      marginTop: "10px",
    },
    backLink: {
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
      <h1 style={styles.heading}>Reset Password</h1>
      <p style={styles.subtitle}>
        {step === 1
          ? "Enter your email to reset password"
          : "Create your new password"}
      </p>

      {error && <div style={styles.error}>❌ {error}</div>}
      {success && <div style={styles.success}>✅ {success}</div>}

      {step === 1 ? (
        <div>
          <div style={styles.formGroup}>
            <label style={styles.label}>Email Address</label>
            <input
              type="email"
              value={email}
              onChange={(e) => {
                setEmail(e.target.value);
                setError("");
              }}
              placeholder="Enter your email"
              style={styles.input}
              disabled={loading}
            />
          </div>
          <button
            style={{ ...styles.button, opacity: loading ? 0.6 : 1 }}
            onClick={handleEmailSubmit}
            disabled={loading}
          >
            {loading ? "Sending..." : "Send Reset Link"}
          </button>
        </div>
      ) : (
        <div>
          <div style={styles.formGroup}>
            <label style={styles.label}>New Password</label>
            <input
              type={showPassword ? "text" : "password"}
              value={newPassword}
              onChange={(e) => setNewPassword(e.target.value)}
              placeholder="Enter new password"
              style={styles.input}
              disabled={loading}
            />
          </div>

          <div style={styles.formGroup}>
            <label style={styles.label}>Confirm Password</label>
            <input
              type={showPassword ? "text" : "password"}
              value={confirmPassword}
              onChange={(e) => setConfirmPassword(e.target.value)}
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

          <button
            style={{ ...styles.button, opacity: loading ? 0.6 : 1 }}
            onClick={handlePasswordReset}
            disabled={loading}
          >
            {loading ? "Resetting..." : "Reset Password"}
          </button>
        </div>
      )}

      <div style={styles.backLink}>
        <a style={styles.link} href="/login">
          Back to Login
        </a>
      </div>
    </div>
  );
}

export default ResetPassword;
