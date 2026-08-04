export interface Account {
  id: string;
  accountHolder: string;
  balance: number;
  type: 'checking' | 'savings';
}