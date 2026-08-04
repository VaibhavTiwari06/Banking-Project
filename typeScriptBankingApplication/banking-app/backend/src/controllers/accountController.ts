import { Request, Response } from 'express';
import { AccountService } from '../services/accountService.js';

const accountService = new AccountService();

export const getAccounts = (req: Request, res: Response): void => {
  const accounts = accountService.getAllAccounts();
  res.json(accounts);
};

export const getAccountById = (req: Request, res: Response): void => {
  const account = accountService.getAccountById(req.params.id as string);
  if (account) {
    res.json(account);
  } else {
    res.status(404).json({ message: 'Account not found' });
  }
};