import { AccountNumberPipe } from './account-number.pipe';

describe('AccountNumberPipe', () => {
  it('should mask the account number when the user is logged out', () => {
    const pipe = new AccountNumberPipe();
    expect(pipe.transform('100120230001', false)).toBe('****0001');
  });

  it('should display the full account number when the user is logged in', () => {
    const pipe = new AccountNumberPipe();
    expect(pipe.transform('100120230001', true)).toBe('100120230001');
  });
});
