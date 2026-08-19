require('dotenv').config();

const express = require('express');
const connectDB = require('./db/mongoose');
const userRouter = require('./routers/user');
const taskRouter = require('./routers/task');

const app = express();

// Middleware
app.use(express.json());

// Database connection
if (process.env.NODE_ENV !== 'test') {
    connectDB();
}

// Routes
app.use(userRouter);
app.use(taskRouter);

if (require.main === module) {
    const PORT = process.env.PORT || 3000;

    app.listen(PORT, () => {
        console.log(`Server is running on port ${PORT}`);
    });
}

module.exports = app;