import { createComponent, NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { NeedsComponent } from './needs/needs.component';
import { LoginComponent } from './login/login.component';
import { HelperComponent } from './helper/helper.component';
import { BrowserComponent } from './browser/browser.component';
import { BasketComponent } from './basket/basket.component';
import { CreateComponent } from './create/create.component';
import { ManagerComponent } from './manager/manager.component';
import { MessagesComponent } from './messages/messages.component';


const routes: Routes = [
  { path: '', redirectTo: '/login', pathMatch: 'full' },  //Go to login by deafult

  { path: 'login', component: LoginComponent},            //Default login page
  { path: 'create', component: CreateComponent},          //Create account page
  { path: 'helper', redirectTo: '/helper/browser', pathMatch: 'full' },  //Go to browser by deafult
  { path: 'helper', component: HelperComponent,           //Helper page
    children : [
      { path: 'browser', component: BrowserComponent},    //Helper browsing page
      { path: 'basket', component: BasketComponent},       //Helper funding basket page
      {path:'messages',component:MessagesComponent} //Helper's messages page
    ]
  },
  { path: 'manager', redirectTo: '/manager/needs', pathMatch: 'full' },  //Go to needs by deafult
  { path: 'manager', component: ManagerComponent,         //Manager page
    children : [
      { path: 'needs', component: NeedsComponent },       //Manager's Needs page
      { path: 'messages', component: MessagesComponent}   //Manager's messages page
    ]
  }
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }