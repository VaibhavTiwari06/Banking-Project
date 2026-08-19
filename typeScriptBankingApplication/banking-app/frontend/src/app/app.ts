import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';

@Component({
  selector: 'app-rot',
  imports: [RouterOutlet],
  templateUrl: './app.html',
  // templateUrl: '<h1> HEHE </h1>',
  styleUrl: './app.css'
})
export class App {
  protected readonly title = signal('frontend');
}
