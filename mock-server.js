const express = require('express');
const bodyParser = require('body-parser');
const cors = require('cors');

const app = express();
const port = 8081;

// Mock database
const users = [];

app.use(cors());
app.use(bodyParser.json());

// Mock login endpoint
app.post('/api/login', (req, res) => {
  const { username, password } = req.body;
  
  // Find user
  const user = users.find(u => u.username === username && u.password === password);
  
  if (user) {
    // Generate mock token
    const token = 'mock-jwt-token-' + Date.now();
    res.json({
      token: token,
      username: username,
      message: '登录成功',
      code: 200
    });
  } else {
    res.json({
      token: null,
      username: null,
      message: '用户名或密码错误',
      code: 401
    });
  }
});

// Mock register endpoint
app.post('/api/register', (req, res) => {
  const { username, password } = req.body;
  
  // Check if user already exists
  const existingUser = users.find(u => u.username === username);
  
  if (existingUser) {
    res.json({
      token: null,
      username: null,
      message: '用户名已存在',
      code: 400
    });
  } else {
    // Create new user
    const newUser = {
      username: username,
      password: password
    };
    users.push(newUser);
    
    res.json({
      token: null,
      username: username,
      message: '注册成功',
      code: 200
    });
  }
});

app.listen(port, () => {
  console.log(`Mock server running at http://localhost:${port}`);
});