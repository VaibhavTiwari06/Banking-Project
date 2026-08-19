import { Pipe, PipeTransform } from '@angular/core';

@Pipe({
  name: 'accountNumber',
  standalone: false,
})
export class AccountNumberPipe implements PipeTransform {
  transform(value: string | null | undefined, isLoggedIn: boolean = false): string {
    if (!value) {
      return 'N/A';
    }

    if (!isLoggedIn) {
      const visible = value.slice(-4);
      return `****${visible}`;
    }

    return value;
  }
}
