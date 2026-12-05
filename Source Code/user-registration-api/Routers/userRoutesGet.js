// userRoutesGet.js
const express = require('express');
const sqlite3 = require('sqlite3').verbose();
const db = require('../db');

const router = express.Router();

router.post('/active', async (req, res) => {
    const userId = req.body.userId;

    console.log("Received request for active routes:", req.body);

    if (!userId) {
        return res.status(400).json({ message: 'User ID is required' });
    }

    const query = `
        SELECT 
            r.route_id, 
            r.route_description, 
            c.checkpoint_id, 
            c.description, 
            c.checkpoint_order,
            c.is_done,
            c.time_completed,
            c.user_notes,
            c.Lat,
            c.Lng
        FROM Routes r
        LEFT JOIN Checkpoints c ON r.route_id = c.route_id
        WHERE r.user_id = ? AND r.is_active = 1
    `;

    try {
        const rows = await new Promise((resolve, reject) => {
            db.all(query, [userId], (err, rows) => {
                if (err) {
                    console.error("Database query error:", err.message);
                    return reject(err);
                }
                resolve(rows);
            });
        });

        const response = {
            route: null,
            checkpoints: []
        };

        if (rows.length > 0) {
            response.route = {
                id: rows[0].route_id,
                description: rows[0].route_description
            };
            response.checkpoints = rows.map(row => ({
                id: row.checkpoint_id,
                description: row.description,
                order: row.checkpoint_order,
                is_done: row.is_done,
                time_completed: row.time_completed,
                user_notes: row.user_notes,
                Lat: row.Lat,
                Lng: row.Lng
            }));
        }  else {

            response.route = {
                id: null,
                description: "No Current Routes"
            };
        }

        res.json(response);
    } catch (err) {
        console.error("Server error:", err.message);
        res.status(500).json({ message: 'Server error', error: err.message });
    }
});

router.post('/inactive', async (req, res) => {
    const userId = req.body.userId;

    console.log("Received request for inactive routes:", req.body);

    if (!userId) {
        return res.status(400).json({ message: 'User ID is required' });
    }

    const query = `
        SELECT 
            r.route_id, 
            r.route_description, 
            c.checkpoint_id, 
            c.description, 
            c.checkpoint_order,
            c.is_done,
            c.time_completed,
            c.user_notes,
            c.Lat,
            c.Lng
        FROM Routes r
        LEFT JOIN Checkpoints c ON r.route_id = c.route_id
        WHERE r.user_id = ? AND r.is_active = 0
    `;

    try {
        const rows = await new Promise((resolve, reject) => {
            db.all(query, [userId], (err, rows) => {
                if (err) {
                    console.error("Database query error:", err.message);
                    return reject(err);
                }
                resolve(rows);
            });
        });

        const response = {
            route: null,
            checkpoints: []
        };

        if (rows.length > 0) {
            response.route = {
                id: rows[0].route_id,
                description: rows[0].route_description
            };
            response.checkpoints = rows.map(row => ({
                id: row.checkpoint_id,
                description: row.description,
                order: row.checkpoint_order,
                is_done: row.is_done,
                time_completed: row.time_completed,
                user_notes: row.user_notes,
                Lat: row.Lat,
                Lng: row.Lng
            }));
        } else {
            return res.status(404).json({ message: 'No inactive route found for this user' });
        }

        res.json(response);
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
