import { ComponentFixture, TestBed } from '@angular/core/testing';
import { SubscriptionListComponent } from './subscription-list.component';

describe('SubscriptionListComponent', () => {
  let component: SubscriptionListComponent;
  let fixture: ComponentFixture<SubscriptionListComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [SubscriptionListComponent]
    }).compileComponents();

    fixture = TestBed.createComponent(SubscriptionListComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should show empty state message when no subscriptions and not loading', () => {
    component.subscriptions = [];
    component.loading = false;
    fixture.detectChanges();

    const compiled = fixture.nativeElement as HTMLElement;
    expect(compiled.textContent).toContain('No subscriptions yet');
  });

  it('should show loading indicator when loading', () => {
    component.subscriptions = [];
    component.loading = true;
    fixture.detectChanges();

    const compiled = fixture.nativeElement as HTMLElement;
    expect(compiled.textContent).toContain('Loading...');
  });

  it('should not show empty state when loading', () => {
    component.subscriptions = [];
    component.loading = true;
    fixture.detectChanges();

    const compiled = fixture.nativeElement as HTMLElement;
    expect(compiled.textContent).not.toContain('No subscriptions yet');
  });

  it('should display subscription URLs in a list', () => {
    component.subscriptions = [
      { id: '1', url: 'https://first.com/feed', addedAt: '2026-01-01T00:00:00Z' },
      { id: '2', url: 'https://second.com/feed', addedAt: '2026-01-02T00:00:00Z' }
    ];
    component.loading = false;
    fixture.detectChanges();

    const compiled = fixture.nativeElement as HTMLElement;
    expect(compiled.textContent).toContain('https://first.com/feed');
    expect(compiled.textContent).toContain('https://second.com/feed');
    expect(compiled.textContent).not.toContain('No subscriptions yet');
  });
});
