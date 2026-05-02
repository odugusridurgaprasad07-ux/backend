const express = require("express");
const mysql = require("mysql2");
const cors = require("cors");

const app = express();

app.use(cors());
app.use(express.json());

const db = mysql.createConnection({
  host: "localhost",
  user: "root",
  password: "12345",
  database: "indian_heritage"
});

db.connect((err) => {
  if (err) {
    console.log("Database connection failed");
    console.log(err);
  } else {
    console.log("MySQL Connected");
  }
});

app.post("/signup", (req, res) => {
  console.log(req.body);

  const { name, email, password, role } = req.body;

  const sql =
    "INSERT INTO users (user_name, email, password, role) VALUES (?, ?, ?, ?)";

  db.query(sql, [name, email, password, role], (err, result) => {
    if (err) {
      console.log("SQL Error:", err);
      return res.status(500).json({
        message: "Server error",
        error: err.message
      });
    }

    res.json({
      success: true,
      message: "Signup successful"
    });
  });
});

app.post("/login", (req, res) => {
  const { username, password } = req.body;

  const sql =
    "SELECT * FROM users WHERE (user_name = ? OR email = ?) AND password = ?";

  db.query(sql, [username, username, password], (err, result) => {
    if (err) {
      console.log("SQL Error:", err);
      return res.status(500).json({
        message: "Server error"
      });
    }

    if (result.length > 0) {
      res.json({
        success: true,
        message: "Login successful",
        user: result[0]
      });
    } else {
      res.status(401).json({
        success: false,
        message: "Invalid username or password"
      });
    }
  });
});

app.listen(5000, () => {
  console.log("Server running on port 5000");
});