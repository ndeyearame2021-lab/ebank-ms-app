import { provideHttpClient } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { provideRouter } from '@angular/router';
import { provideMarkdown } from 'ngx-markdown';
import { ComponentFixture, TestBed } from '@angular/core/testing';

import { Bot } from './bot';

describe('Bot', () => {
  let component: Bot;
  let fixture: ComponentFixture<Bot>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [Bot],
      providers: [provideHttpClient(), provideHttpClientTesting(), provideRouter([]), provideMarkdown()],
    }).compileComponents();

    fixture = TestBed.createComponent(Bot);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
