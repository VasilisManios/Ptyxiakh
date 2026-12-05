// routes/auth.js
const express = require('express');
const sqlite3 = require('sqlite3').verbose();
const bcrypt = require('bcryptjs');
const db = require('../db');

const router = express.Router();


router.post('/register', async (req, res) => {
    const { full_name, password, email } = req.body;
    console.log("Received request:", req.body);

    if (!full_name || !password || !email) {
        return res.status(400).json({ message: 'All fields are required' });
    }

    try {
        const hashedPassword = await bcrypt.hash(password, 10);

        const sql = 'INSERT INTO Users (full_name, password, email) VALUES (?, ?, ?)';
        db.run(sql, [full_name, hashedPassword, email], function (err) {
            if (err) {
                console.error("Database error:", err.message); 
                if (err.code === 'SQLITE_CONSTRAINT') {
                    return res.status(409).json({ message: 'Email already exists' });
                }
                return res.status(500).json({ message: 'Database error', error: err.message });
            }
            res.status(201).json({ message: 'User registered successfully', user_id: this.lastID });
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