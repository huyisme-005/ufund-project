import { platformBrowserDynamic } from '@angular/platform-browser-dynamic';
import { AppModule } from './app/app.module';
import { User } from './user';
import { Need } from './app/Need';
import { NgModuleRef } from '@angular/core';


platformBrowserDynamic().bootstrapModule(AppModule, {
    ngZoneEventCoalescing: true,
})
    .catch(err => console.error(err));
