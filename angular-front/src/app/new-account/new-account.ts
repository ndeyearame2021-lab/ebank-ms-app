import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { Component, inject, signal } from '@angular/core';
import { form, FormField, min, required } from '@angular/forms/signals';
import { Router } from '@angular/router';
import { Account } from '../model/account.model';
import { GATEWAY_URL } from '../model/api';

@Component({
  selector: 'app-new-account',
  imports: [FormField],
  templateUrl: './new-account.html',
  styleUrl: './new-account.css',
})
export class NewAccount {
  private http = inject(HttpClient);
  private router = inject(Router);

  // Signal Forms (Angular 21) : le formulaire est relié à un signal
  public account = signal({ balance: 1000, type: 'CURRENT_ACCOUNT', customerId: 1 });
  public accountForm = form(this.account, (path) => {
    min(path.balance, 1000, { message: 'Le solde minimum est 1000' });
    required(path.type, { message: 'Le type est obligatoire' });
    min(path.customerId, 1, { message: "L'ID du client est obligatoire" });
  });
  public errorMessage = signal<string>('');

  save(event: Event) {
    event.preventDefault();
    if (this.accountForm().invalid()) return;
    this.http.post<Account>(`${GATEWAY_URL}/EBANK-SERVICE/accounts`, this.account()).subscribe({
      next: () => this.router.navigateByUrl('/accounts'),
      error: (err: HttpErrorResponse) => this.errorMessage.set(err.message),
    });
  }
}
