import { provideHttpClient } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { provideRouter } from '@angular/router';
import { provideMarkdown } from 'ngx-markdown';
import { ComponentFixture, TestBed } from '@angular/core/testing';

import { NewAccount } from './new-account';

describe('NewAccount', () => {
  let component: NewAccount;
  let fixture: ComponentFixture<NewAccount>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [NewAccount],
      providers: [provideHttpClient(), provideHttpClientTesting(), provideRouter([]), provideMarkdown()],
    }).compileComponents();

    fixture = TestBed.createComponent(NewAccount);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
