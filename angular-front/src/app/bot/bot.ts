import { AsyncPipe } from '@angular/common';
import {
  HttpClient,
  HttpDownloadProgressEvent,
  HttpErrorResponse,
  HttpEvent,
  HttpEventType,
} from '@angular/common/http';
import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { MarkdownComponent } from 'ngx-markdown';
import { catchError, map, Observable, of } from 'rxjs';
import { GATEWAY_URL } from '../model/api';
import { Loading } from '../services/loading';

export interface BotEvent {
  type: 'SENT' | 'RESPONSE' | 'ERROR' | 'OTHER';
  content?: string;
}

@Component({
  selector: 'app-bot',
  imports: [AsyncPipe, FormsModule, MarkdownComponent],
  templateUrl: './bot.html',
  styleUrl: './bot.css',
})
export class Bot {
  private http = inject(HttpClient);
  public loadingService = inject(Loading);
  public query = '';
  public response$?: Observable<BotEvent>;

  // Mode simple : la réponse s'affiche en une seule fois
  askAgent() {
    this.response$ = this.http
      .get(`${GATEWAY_URL}/EBANK-BOT/chat`, {
        params: { query: this.query },
        responseType: 'text', // la réponse est du texte, pas du JSON
      })
      .pipe(
        map((content): BotEvent => ({ type: 'RESPONSE', content })),
        catchError((err) => this.handleError(err)),
      );
  }

  // Mode streaming : la réponse s'affiche au fur et à mesure
  askAgentStream() {
    if (!this.query.trim()) return;
    this.response$ = this.http
      .get(`${GATEWAY_URL}/EBANK-BOT/chatStream`, {
        params: { query: this.query },
        responseType: 'text',
        observe: 'events',
        reportProgress: true, // obligatoire pour recevoir les morceaux
      })
      .pipe(
        map((event) => this.toBotEvent(event)),
        catchError((err) => this.handleError(err)),
      );
  }

  private toBotEvent(event: HttpEvent<string>): BotEvent {
    switch (event.type) {
      case HttpEventType.Sent:
        return { type: 'SENT' };
      case HttpEventType.DownloadProgress:
        // partialText contient tout le texte reçu jusqu'à maintenant
        return { type: 'RESPONSE', content: (event as HttpDownloadProgressEvent).partialText };
      case HttpEventType.Response:
        return { type: 'RESPONSE', content: event.body ?? '' };
      default:
        return { type: 'OTHER' };
    }
  }

  private handleError(err: HttpErrorResponse): Observable<BotEvent> {
    return of({ type: 'ERROR', content: err.message });
  }
}
