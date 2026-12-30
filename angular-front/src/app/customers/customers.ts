import { AsyncPipe } from '@angular/common';
import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { Component, inject } from '@angular/core';
import { catchError, map, Observable, of } from 'rxjs';
import { Customer, CustomerListState } from '../model/customer.model';
import { GATEWAY_URL } from '../model/api';
import { RequestStatus } from '../model/request-status';
import { Loading } from '../services/loading';

@Component({
  selector: 'app-customers',
  imports: [AsyncPipe],
  templateUrl: './customers.html',
  styleUrl: './customers.css',
})
export class Customers {
  private http = inject(HttpClient);
  public loadingService = inject(Loading);
  public readonly RequestStatus = RequestStatus;

  public customers$: Observable<CustomerListState> = this.http
    .get<Customer[]>(`${GATEWAY_URL}/CUSTOMER-SERVICE/customers`)
    .pipe(
      map((customers) => ({ customers, status: RequestStatus.SUCCESS })),
      catchError((err: HttpErrorResponse) =>
        of({ status: RequestStatus.ERROR, errorMessage: err.message }),
      ),
    );
}
