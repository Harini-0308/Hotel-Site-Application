import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ApiService } from '../../services/api.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-room-booking',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './room-booking.component.html',
  styleUrl: './room-booking.component.css'
})
export class RoomBookingComponent implements OnInit {
  rooms: any[] = [];
  error = '';

  constructor(private api: ApiService, private router: Router) {}

  ngOnInit(): void {
    this.api.getRooms().subscribe({
      next: (data) => {
        this.rooms = data;
      },
      error: (err) => {
        this.error = 'Failed to load rooms. Ensure Tomcat is running.';
      }
    });
  }

  bookRoom(roomId: number) {
    // Basic booking logic placeholder
    alert('Booking system integration coming soon for Room ID: ' + roomId);
  }

  goBack() {
    this.router.navigate(['/dashboard']);
  }
}
