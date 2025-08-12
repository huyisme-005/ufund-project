import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { catchError, Observable, of, tap } from 'rxjs';
import { Message } from './Message';

@Injectable({
  providedIn: 'root'
})
export class MessageService {
  private messagesUrl = 'http://localhost:8080/messages';
  httpOptions = {
    headers: new HttpHeaders({ 'Content-Type': 'application/json' })
  };

  constructor(private http: HttpClient) {  }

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

  /** GET: All messages */
  getMessages(): Observable<Message[]> {
    return this.http.get<Message[]>(this.messagesUrl)
    .pipe(
      tap(_ => console.log('fetched messages')),
      catchError(this.handleError<Message[]>('getMessages', []))
    );
  }

  createMessage(message: Message): Observable<Message> {
    console.log('in Create MESSAGE');
    console.log(message);
    return this.http.post<Message>(this.messagesUrl, message, this.httpOptions);
  }
}
