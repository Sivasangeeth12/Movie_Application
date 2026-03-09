import React, { useState, useEffect } from "react";
import { Routes, Route } from "react-router-dom";
import Box from "@mui/material/Box";
import Card from "@mui/material/Card";
import CardActions from "@mui/material/CardActions";
import CardContent from "@mui/material/CardContent";
import Button from "@mui/material/Button";
import Typography from "@mui/material/Typography";
import TextField from "@mui/material/TextField";
import axios from "axios";
import { useNavigate } from "react-router-dom";

const Login = () => {
  const [userData, setUserData] = useState([]);
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const navigate = useNavigate()
  useEffect(() => {
    axios
      .get("http://localhost:8080/userDetails")
      .then((res) => setUserData(res.data));
  }, []);

  const handleSubmit = () => {
    const matchedUser = userData.find(
      (user) => user.email === email && user.password === password,
    );
    // console.log(matchedUser)
    if (matchedUser) {
      console.log("Login success");
      navigate("/movieDetails")
    } else {
      console.log("Login failed");
    }
  };

  return (
    <div>
      <Card sx={{ minWidth: 300, minHeight: 300 }}>
        <CardContent>
          <Typography gutterBottom sx={{ fontSize: 30 }}>
            Login
          </Typography>
          <TextField
            id="outlined"
            label="Email"
            defaultValue="Enter your email"
            onChange={(e) => setEmail(e.target.value)}
          />
        </CardContent>
        <TextField
          id="outlined-password-input"
          label="Password"
          type="password"
          autoComplete="current-password"
          onChange={(e) => setPassword(e.target.value)}
        />
        <CardActions>
          <Button size="large" onClick={handleSubmit}>
            Submit
          </Button>
        </CardActions>
      </Card>
      {/* {userData.map(user =>(
            <div> {user.email}</div>
          ))} */}
    </div>
  );
};

export default Login;
