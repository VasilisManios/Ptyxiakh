const sqlite3 = require('sqlite3').verbose();
const path = require('path');


const dbPath = path.join(__dirname, 'Testdb1.db');


const db = new sqlite3.Database(dbPath, (err) => {
    if (err) {
        console.error('Error opening database ' + err.message);
    } else {
        console.log('Connected to the SQLite database.');
    }
});


db.serialize(() => {
   
    db.run(`CREATE TABLE IF NOT EXISTS Users (
        user_id INTEGER PRIMARY KEY AUTOINCREMENT,
        full_name TEXT NOT NULL,
        password TEXT NOT NULL,
        email TEXT NOT NULL UNIQUE
    )`, (err) => {
        if (err) {
            console.error('Error creating Users table: ' + err.message);
        }
    });

 
    db.run(`CREATE TABLE IF NOT EXISTS Routes (
        route_id INTEGER PRIMARY KEY AUTOINCREMENT,
        user_id INTEGER NOT NULL,
        route_description TEXT NOT NULL,
        is_active INTEGER DEFAULT 1,
        FOREIGN KEY(user_id) REFERENCES Users(user_id)
    )`, (err) => {
        if (err) {
            console.error('Error creating Routes table: ' + err.message);
        }
    });

   
    db.run(`CREATE TABLE IF NOT EXISTS Checkpoints (
        checkpoint_id INTEGER PRIMARY KEY AUTOINCREMENT,
        route_id INTEGER NOT NULL,
        description TEXT,
        checkpoint_order INTEGER NOT NULL,
        is_done INTEGER DEFAULT 0,
        time_completed	TEXT,
        "user_notes"	TEXT,
        "Location"	REAL,
        "Lat"	REAL,
	    "Lng"	REAL,
        FOREIGN KEY(route_id) REFERENCES Routes(route_id)
    )`, (err) => {
        if (err) {
            console.error('Error creating Checkpoints table: ' + err.message);
        }
    });

    
});


module.exports = db;