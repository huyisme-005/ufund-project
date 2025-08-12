import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, of } from 'rxjs';
import { Need } from './Need';
import { catchError, map, tap } from 'rxjs/operators';

@Injectable({
  providedIn: 'root'
})
export class NeedService {
  private needsUrl = 'http://localhost:8080/cupboard';
  private usersUrl = 'http://localhost:8080/users';
  httpOptions = {
    headers: new HttpHeaders({ 'Content-Type': 'application/json' })
  };

  constructor( 
    private http: HttpClient) {  }

  /** GET funding basket for a user */
  getFundingBasket(username: string): Observable<Need[]> {
    const url = `${this.usersUrl}/${username}/basket`;
    return this.http.get<Need[]>(url).pipe(
      tap(_ => console.log(`fetched funding basket for user=${username}`)),
      catchError(this.handleError<Need[]>('getFundingBasket', []))
    );
  }

  /** DELETE a need from the funding basket */
  removeNeedFromBasket(username: string, id: number): Observable<any> {
    const url = `${this.usersUrl}/${username}/basket/${id}`;
    return this.http.delete(url, this.httpOptions).pipe(
      tap(_ => console.log(`removed need id=${id} from user=${username}'s basket`)),
      catchError(this.handleError<any>('removeNeedFromBasket'))
    );
  }

  /** DELETE all needs from the funding basket */
  clearBasket(username: string): Observable<any> {
    const url = `${this.usersUrl}/${username}/basket/clear`;
    return this.http.delete(url, this.httpOptions).pipe(
      tap(_ => console.log(`cleared basket for user=${username}`)),
      catchError(this.handleError<any>('clearBasket'))
    );
  }

  /** GET: All needs */
  getNeeds(): Observable<Need[]> {
    return this.http.get<Need[]>(this.needsUrl)
    .pipe(
      tap(_ => console.log('fetched needs')),
      catchError(this.handleError<Need[]>('getNeeds', []))
    );
  }

  /** GET: the need with a specific id */
  getNeed(id: number): Observable<Need> {
    const url = `${this.needsUrl}/${id}`;
    return this.http.get<Need>(url).pipe(
      tap(_ => console.log(`fetched need id=${id}`)),
      catchError(this.handleError<Need>(`getNeed id=${id}`))
    );
  }

  /**
   * Handle Http operation that failed.
   * Let the app continue.
   *
   * @param operation - name of the operation that failed
   * @param result - optional value to return as the observable result
   */
  private handleError<T>(operation = 'operation', result?: T) {
    return (error: any): Observable<T> => {

      // TODO: send the error to remote logging infrastructure
      console.error(error); // log to console instead

      // TODO: better job of transforming error for user consumption
      console.log(`${operation} failed: ${error.message}`);

      // Let the app keep running by returning an empty result.
      return of(result as T);
    };
  } 


   /** POST: add a new need to the server */
  addNeed(need: Need): Observable<Need> {
    return this.http.post<Need>(this.needsUrl, need, this.httpOptions).pipe(
      tap((newNeed: Need) => console.log(`added need w/ id=${newNeed.id}`)),
      catchError(this.handleError<Need>('addNeed'))
    );
  }

  /**PUT: update the current need. */
  updateNeed(need: Need): Observable<Need> {
    return this.http.put<Need>(`${this.needsUrl}`, need);
  }

  /**DELETE: delete the current need. */ 
  deleteNeed(id: number): Observable<void> {
    return this.http.delete<void>(`${this.needsUrl}/${id}`);
  }

  /** GET needs whose name contains search term */
  searchNeeds(term: string): Observable<Need[]> {
    if (!term.trim()) {
      // if not search term, return all needs.
      return this.getNeeds();
    }
    return this.http.get<Need[]>(`${this.needsUrl}/?name=${term}`).pipe(
      tap(x => x.length ?
        console.log(`found needs matching "${term}"`) :
        console.log(`no needs matching "${term}"`)),
      catchError(this.handleError<Need[]>('searchNeeds', []))
    );
  }

  /** POST: Add need to the funding basket of username */
  addNeedFunding(need: Need, username: string): Observable<Need> {
    return this.http.post<Need>(this.usersUrl + "/" + username + "/basket", need, this.httpOptions).pipe(
      tap((newNeed: Need) => {
      if (newNeed && newNeed.id) {
        console.log(`added need to funding basket w/ id=${newNeed.id}`);
      } else {
        console.log('added need to funding basket');
      }
    }),
      catchError(this.handleError<Need>('addNeedFunding'))
    );
  }
}