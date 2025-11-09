import { platformBrowserDynamic } from '@angular/platform-browser-dynamic';
import { AppModule } from './app/app.module'; // ← .module pas -module

platformBrowserDynamic().bootstrapModule(AppModule)
  .catch((err: any) => console.error(err));