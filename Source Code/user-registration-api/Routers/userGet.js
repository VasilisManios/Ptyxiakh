const express = require('express');
const db = require('../db'); 

const router = express.Router();


router.get('/', (req, res) => {
    const sql = 'SELECT * FROM Users'; 
    console.log("Get all users request received ");

    db.all(sql, [], (err, rows) => {
        if (err) {
            return res.status(500).json({ message: 'Database error', error: err.message });
        }
        res.json(rows); 
    });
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