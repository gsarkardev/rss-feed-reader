import { Component, Input } from '@angular/core';
import { Subscription } from '../../models/subscription.model';

@Component({
  selector: 'app-subscription-list',
  standalone: false,
  templateUrl: './subscription-list.component.html'
})
export class SubscriptionListComponent {

  @Input() subscriptions: Subscription[] = [];
  @Input() loading = false;
}
