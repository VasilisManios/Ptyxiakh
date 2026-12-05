// app.js
const express = require('express');
const bodyParser = require('body-parser');
const cors = require('cors');
const userReg = require('./Routers/userReg');
const userGet = require('./Routers/userGet');
const userLogin = require('./Routers/userLogin');
const userRoutesGet = require('./Routers/userRoutesGet');
const checkpointUpdate = require('./Routers/checkpointUpdate');

const app = express();
const PORT = process.env.PORT || 3000;

app.use(cors());
app.use(bodyParser.json());


app.use('/api/UserReg', userReg);
app.use('/api/userGet', userGet);
app.use('/api/userLogin', userLogin);
app.use('/api/userRoutesGet', userRoutesGet);
app.use('/api/checkpointUpdate', checkpointUpdate);

app.listen(PORT, '0.0.0.0', () => {
    console.log(`Server is running on http://0.0.0.0:${PORT}`);
});