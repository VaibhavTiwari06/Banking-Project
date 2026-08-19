const express = require('express');
const bodyParser = require('body-parser');
const mongoose = require('mongoose');
require('dotenv').config();

const Note = require('./models/Note');

const app = express();


// ==========================================
// MONGODB ATLAS CONNECTION
// ==========================================

mongoose.connect(process.env.MONGODB_URI)
    .then(() => {
        console.log("Connected to MongoDB Atlas");
    })
    .catch((error) => {
        console.log("MongoDB connection error:", error);
    });


// ==========================================
// EXPRESS CONFIGURATION
// ==========================================

app.set('view engine', 'ejs');

app.use(bodyParser.json());

app.use(bodyParser.urlencoded({
    extended: true
}));


// ==========================================
// HOME - GET ALL NOTES
// ==========================================

app.get("/", async (req, res) => {

    try {

        const notes = await Note.find();

        res.render("home", {
            data: notes
        });

    } catch (error) {

        console.log("Error getting notes:", error);

        res.status(500).send("Error getting notes");
    }
});


// ==========================================
// ADD NOTE
// ==========================================

app.post("/", async (req, res) => {

    try {

        const noteContent = req.body.noteContent;

        await Note.create({
            noteContent: noteContent
        });

        const notes = await Note.find();

        res.render("home", {
            data: notes
        });

    } catch (error) {

        console.log("Error adding note:", error);

        res.status(500).send("Error adding note");
    }
});


// ==========================================
// UPDATE NOTE
// ==========================================

app.post('/update', async (req, res) => {

    try {

        const noteId = req.body.noteId;
        const noteContent = req.body.noteContent;

        await Note.findByIdAndUpdate(
            noteId,
            {
                noteContent: noteContent
            }
        );

        const notes = await Note.find();

        res.render("home", {
            data: notes
        });

    } catch (error) {

        console.log("Error updating note:", error);

        res.status(500).send("Error updating note");
    }
});


// ==========================================
// DELETE NOTE
// ==========================================

app.post('/delete', async (req, res) => {

    try {

        const noteId = req.body.noteId;

        await Note.findByIdAndDelete(noteId);

        const notes = await Note.find();

        res.render("home", {
            data: notes
        });

    } catch (error) {

        console.log("Error deleting note:", error);

        res.status(500).send("Error deleting note");
    }
});


// ==========================================
// WEATHER FUNCTION
// ==========================================

async function getWeather(city) {

    try {

        const response = await fetch(
            `https://api.openweathermap.org/data/2.5/weather?q=${city}&appid=${process.env.WEATHER_KEY}&units=metric`
        );

        if (!response.ok) {
            throw new Error(`Weather API Error: ${response.status}`);
        }

        const data = await response.json();

        return {
            city: data.name,
            forecast: data.weather[0].description,
            temperature: data.main.temp,
            feelsLike: data.main.feels_like,
            humidity: data.main.humidity,
            windSpeed: data.wind.speed
        };

    } catch (error) {

        console.log("Error fetching weather:", error.message);

        return {
            error: "Unable to fetch weather information"
        };
    }
}


// ==========================================
// WEATHER ROUTE
// ==========================================

app.get('/weather', async (req, res) => {

    try {

        const city = req.query.city || "Bengaluru";

        const weatherData = await getWeather(city);

        res.json(weatherData);

    } catch (error) {

        res.status(500).json({
            error: "Something went wrong"
        });
    }
});


// ==========================================
// START SERVER
// ==========================================

app.listen(3000, () => {

    console.log("App is running on port 3000");

});