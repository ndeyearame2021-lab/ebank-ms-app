import { AsyncPipe, DatePipe, DecimalPipe } from '@angular/common';
import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { Component, inject } from '@angular/core';
import { catchError, map, Observable, of } from 'rxjs';
import { Account, AccountListState } from '../model/account.model';
import { GATEWAY_URL } from '../model/api';
import { RequestStatus } from '../model/request-status';
import { Loading } from '../services/loading';

@Component({
  selector: 'app-accounts',
  imports: [AsyncPipe, DatePipe, DecimalPipe],
  templateUrl: './accounts.html',
  styleUrl: './accounts.css',
})
export class Accounts {
  private http = inject(HttpClient);
  public loadingService = inject(Loading);
  public readonly RequestStatus = RequestStatus;

  public accounts$: Observable<AccountListState> = this.http
    .get<Account[]>(`${GATEWAY_URL}/EBANK-SERVICE/accounts`)
    .pipe(
      map((accounts) => ({ accounts, status: RequestStatus.SUCCESS })),
      catchError((err: HttpErrorResponse) =>
        of({ status: RequestStatus.ERROR, errorMessage: err.message }),
      ),
    );
}
