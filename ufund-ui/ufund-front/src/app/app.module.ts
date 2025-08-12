import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { RouterModule, Routes } from '@angular/router';
import { HttpClient, HttpClientModule } from '@angular/common/http';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { NeedsComponent } from './needs/needs.component';
import { NgFor, NgIf, UpperCasePipe } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { NeedService } from './need.service';
import {provideHttpClient } from '@angular/common/http';
import { LoginComponent } from './login/login.component';
import { HelperComponent } from './helper/helper.component';
import { BrowserComponent } from './browser/browser.component';
import { BasketComponent } from './basket/basket.component';
import { CreateComponent } from './create/create.component';
import { ManagerComponent } from './manager/manager.component';
import { MessagesComponent } from './messages/messages.component';



@NgModule({
  declarations: [
    AppComponent,
    NeedsComponent,
    LoginComponent,
    HelperComponent,
    BrowserComponent,
    BasketComponent,
    CreateComponent,
    ManagerComponent,
    MessagesComponent
  ],
  exports: [ NeedsComponent ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    FormsModule,
    NgIf,
    NgFor,
    UpperCasePipe,
    RouterModule,
    HttpClientModule,
  ],
  providers: [ NeedService, provideHttpClient()],
  bootstrap: [ AppComponent ]
})
export class AppModule { }