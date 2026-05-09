const express = require('express');
const router = express.Router();
// inside routes/authRoutes.js
const { loginUser, registerUser, getMe } = require('./authController');
const { protect } = require('../middleware/authMiddleware');

router.post('/register', registerUser);
router.post('/login', loginUser);
router.get('/me', protect, getMe);

module.exports = router;