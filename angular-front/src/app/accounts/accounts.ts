import { Component, inject } from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {AsyncPipe} from '@angular/common';
import {Account, AccountListState, RequestStatus} from '../model/account.model';
import {catchError, map, Observable, of} from 'rxjs';
import {LoadingService} from '../services/loading';

@Component({
  imports: [
    AsyncPipe
  ],

  styleUrl: './accounts.css',
  templateUrl: './accounts.html',
})

export class Accounts {
  protected readonly RequestStatus = RequestStatus;
  private http  = inject(HttpClient);
  public loadingService = inject(LoadingService);
  accounts$ :Observable<AccountListState> =this.http.get<Account[]>
  ("http://localhost:9999/EBANCK-SERVICE/accounts")
    .pipe(
      map(resp => {
        return {accounts: resp, status:RequestStatus.SUCCESS};
      }),
      catchError((err,caught)=>{
        return of({status:RequestStatus.ERROR,errorMessage:err.statusText})
      })
    )

}
