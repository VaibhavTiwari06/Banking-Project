import express from 'express';
import cors from 'cors';
import accountRoutes from './routes/accountRoutes.js';

const app = express();
const PORT = 3000;

app.use(cors());
app.use(express.json());

app.use('/api/accounts', accountRoutes);

app.get('/', (req, res) => {
  res.send('🏦 Banking API is running! Access endpoints at /api/accounts');
});

app.listen(PORT, () => {
  console.log(`🚀 Backend running at http://localhost:${PORT}`);
});