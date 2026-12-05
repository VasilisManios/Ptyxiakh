// Routers/userLogin.js
const express = require('express');
const sqlite3 = require('sqlite3').verbose();
const bcrypt = require('bcryptjs');
const db = require('../db');

const router = express.Router();


router.post('/login', async (req, res) => {
    const { full_name, password } = req.body;

    if (!full_name || !password) {
        return res.status(400).json({ message: 'Full name and password are required' });
    }

    try {
        const sql = 'SELECT * FROM Users WHERE full_name = ?';
        db.get(sql, [full_name], async (err, user) => {
            if (err) {
                console.error("Database error:", err.message);
                return res.status(500).json({ message: 'Database error', error: err.message });
            }

            if (!user) {
                return res.status(401).json({ message: 'Invalid credentials' });
            }

            const isPasswordValid = await bcrypt.compare(password, user.password);
            if (!isPasswordValid) {
                return res.status(401).json({ message: 'Invalid credentials' });
            }

            
            res.status(200).json({ message: 'Login successful', user_id: user.user_id, full_name: user.full_name,email: user.email });
        });
    } catch (err) {
        console.error("Server error:", err.message);
        res.status(500).json({ message: 'Server error', error: err.message });
    }
});

process.on('SIGINT', () => {
    db.close(err => {
        if (err) {
            console.error("Error closing the database connection:", err.message);
        }
        process.exit(0);
    });
});

module.exports = router;