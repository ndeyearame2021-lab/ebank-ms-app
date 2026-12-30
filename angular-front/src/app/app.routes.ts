import { Routes } from '@angular/router';
import { Accounts } from './accounts/accounts';
import { Bot } from './bot/bot';
import { Customers } from './customers/customers';
import { NewAccount } from './new-account/new-account';

export const routes: Routes = [
  { path: '', redirectTo: 'accounts', pathMatch: 'full' },
  { path: 'accounts', component: Accounts },
  { path: 'new-account', component: NewAccount },
  { path: 'customers', component: Customers },
  { path: 'bot', component: Bot },
];
