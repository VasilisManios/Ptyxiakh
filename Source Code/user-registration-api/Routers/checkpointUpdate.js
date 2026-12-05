
const express = require('express');
const db = require('../db'); 
const router = express.Router();


router.post('/', async (req, res) => {
    const { checkpoint_id, user_notes } = req.body;

    if (!checkpoint_id) {
        return res.status(400).json({ message: 'checkpoint_id is required' });
    }

    const time_completed = new Date().toISOString().slice(0, 19).replace('T', ' '); 


    const query = `
        UPDATE Checkpoints
        SET 
            is_done = CASE WHEN is_done = 0 THEN 1 ELSE is_done END,
            time_completed = ?,
            user_notes = ?
        WHERE checkpoint_id = ?
    `;

    try {
        const result = await new Promise((resolve, reject) => {
            const cleanNotes = user_notes === "null" ? "" : user_notes;

            db.run(query, [time_completed, cleanNotes, checkpoint_id], function(err) {
                
            
            
                if (err) {
                    console.error("Database update error:", err.message);
                    return reject(err);
                }
                resolve(this.changes); 
            });
        });

        if (result === 0) {
            return res.status(404).json({ message: 'Checkpoint not found or already up to date' });
        }

        res.status(200).json({ message: 'Checkpoint updated successfully', changes: result });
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
