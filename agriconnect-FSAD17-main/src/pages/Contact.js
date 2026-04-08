 import React, { useState } from "react";

function Contact() {

  const [formData, setFormData] = useState({
    name: "",
    email: "",
    message: ""
  });

  const [errors, setErrors] = useState({});
  const [success, setSuccess] = useState(false);

  const validate = () => {
    let newErrors = {};

    if (!formData.name.trim()) {
      newErrors.name = "Name is required";
    }

    if (!formData.email.includes("@")) {
      newErrors.email = "Valid email is required";
    }

    if (formData.message.length < 10) {
      newErrors.message = "Message must be at least 10 characters";
    }

    return newErrors;
  };

  const handleSubmit = (e) => {
    e.preventDefault();

    const validationErrors = validate();
    if (Object.keys(validationErrors).length > 0) {
      setErrors(validationErrors);
      setSuccess(false);
    } else {
      setErrors({});
      setSuccess(true);

      // Clear form
      setFormData({
        name: "",
        email: "",
        message: ""
      });
    }
  };

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value
    });
  };

  return (
    <div style={styles.container}>
      <h2>📞 Contact Us</h2>

      <div style={styles.card}>

        <form onSubmit={handleSubmit}>

          <input
            type="text"
            name="name"
            placeholder="Your Name"
            value={formData.name}
            onChange={handleChange}
            style={styles.input}
          />
          {errors.name && <p style={styles.error}>{errors.name}</p>}

          <input
            type="email"
            name="email"
            placeholder="Your Email"
            value={formData.email}
            onChange={handleChange}
            style={styles.input}
          />
          {errors.email && <p style={styles.error}>{errors.email}</p>}

          <textarea
            name="message"
            placeholder="Your Message"
            value={formData.message}
            onChange={handleChange}
            style={styles.textarea}
          />
          {errors.message && <p style={styles.error}>{errors.message}</p>}

          <button type="submit" style={styles.button}>
            Send Message
          </button>

          {success && (
            <p style={styles.success}>
              ✅ Message sent successfully!
            </p>
          )}

        </form>

      </div>

      {/* Contact Information Section */}
      <div style={styles.infoSection}>
        <h3>📍 Our Office</h3>
        <p>AgriConnect Headquarters</p>
        <p>Hyderabad, India</p>
        <p>Email: support@agriconnect.com</p>
        <p>Phone: +91 9876543210</p>
      </div>

    </div>
  );
}

const styles = {
  container: {
    padding: "40px",
    textAlign: "center"
  },
  card: {
    maxWidth: "400px",
    margin: "auto",
    padding: "20px",
    background: "#f4fff4",
    borderRadius: "10px",
    boxShadow: "0 4px 10px rgba(0,0,0,0.1)"
  },
  input: {
    width: "100%",
    padding: "10px",
    marginBottom: "10px",
    borderRadius: "5px",
    border: "1px solid #ccc"
  },
  textarea: {
    width: "100%",
    padding: "10px",
    height: "100px",
    marginBottom: "10px",
    borderRadius: "5px",
    border: "1px solid #ccc"
  },
  button: {
    width: "100%",
    padding: "10px",
    background: "green",
    color: "white",
    border: "none",
    borderRadius: "5px",
    cursor: "pointer"
  },
  error: {
    color: "red",
    fontSize: "12px",
    textAlign: "left"
  },
  success: {
    color: "green",
    marginTop: "10px"
  },
  infoSection: {
    marginTop: "40px"
  }
};

export default Contact;