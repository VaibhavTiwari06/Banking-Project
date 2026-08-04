import { Router } from 'express';
import { getAccounts, getAccountById } from '../controllers/accountController.js';

const router = Router();

router.get('/', getAccounts);
router.get('/:id', getAccountById);

export default router;