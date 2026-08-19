import { Injectable } from '@angular/core';

@Injectable({ providedIn: 'root' })
export class NotificationService {
  private notifications: string[] = [];

  getNotifications(): string[] {
    return this.notifications;
  }

  addNotification(message: string): void {
    this.notifications = [message, ...this.notifications];
  }

  clear(): void {
    this.notifications = [];
  }
}
