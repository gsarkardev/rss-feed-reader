import { Component } from '@angular/core';
import { SubscriptionService } from '../../services/subscription.service';
import { Subscription } from '../../models/subscription.model';

@Component({
  selector: 'app-subscriptions-page',
  standalone: false,
  templateUrl: './subscriptions-page.component.html'
})
export class SubscriptionsPageComponent {

  subscriptions: Subscription[] = [];
  newUrl = '';
  loading = false;

  constructor(private subscriptionService: SubscriptionService) {
    this.loadSubscriptions();
  }

  addSubscription(): void {
    if (!this.newUrl.trim()) {
      return;
    }
    this.subscriptionService.addSubscription(this.newUrl.trim())
      .subscribe({
        next: () => {
          this.newUrl = '';
          this.loadSubscriptions();
        },
        error: () => {
          this.loadSubscriptions();
        }
      });
  }

  private loadSubscriptions(): void {
    this.loading = true;
    this.subscriptionService.getSubscriptions()
      .subscribe({
        next: (data) => {
          this.subscriptions = data;
          this.loading = false;
        },
        error: () => {
          this.loading = false;
        }
      });
  }
}
