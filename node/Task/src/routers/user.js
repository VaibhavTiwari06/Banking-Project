const express = require('express');
const bcrypt = require('bcryptjs');
const User = require('../models/user');
const auth = require('../middleware/auth');

const router = express.Router();


// ========================================
// SIGNUP
// POST /users
// ========================================

router.post('/users', async (req, res) => {

    try {

        const user = new User({
            name: req.body.name,
            email: req.body.email,
            password: req.body.password
        });

        await user.save();

        const token = await user.generateAuthToken();

        res.status(201).send({
            user: user,
            token: token
        });

    } catch (error) {

        res.status(400).send({
            error: error.message
        });

    }
});


// ========================================
// LOGIN
// POST /users/login
// ========================================

router.post('/users/login', async (req, res) => {

    try {

        const email = req.body.email;
        const password = req.body.password;

        const user = await User.findOne({
            email: email
        });

        if (!user) {
            return res.status(400).send({
                error: 'Unable to login'
            });
        }

        const isMatch = await bcrypt.compare(
            password,
            user.password
        );

        if (!isMatch) {
            return res.status(400).send({
                error: 'Unable to login'
            });
        }

        const token = await user.generateAuthToken();

        res.send({
            user: user,
            token: token
        });

    } catch (error) {

        res.status(500).send({
            error: error.message
        });

    }
});


// ========================================
// GET PROFILE
// GET /users/me
// ========================================

router.get('/users/me', auth, async (req, res) => {

    res.send(req.user);

});


module.exports = router;