import { NgModule } from '@angular/core';

import { AccountNumberPipe } from './pipes/account-number.pipe';

@NgModule({
  declarations: [AccountNumberPipe],
  exports: [AccountNumberPipe],
})
export class SharedModule {}
