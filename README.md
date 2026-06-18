# London Musical Ticket System

A Java desktop application for browsing West End musicals, viewing show schedules, and booking tickets. Customers can pick a musical, choose a date and time, select seats from an interactive seating plan, buy multiple ticket types in one transaction, and receive a printable receipt.

> Built as an individual MSc coursework project (COMP1618 — Software Tools and Techniques, University of Greenwich).

## Features

- Browse available musicals with runtime, venue, pricing, and ratings
- View show schedules with dates, time slots, and live seat availability
- Interactive seat selection on a visual 50-seat grid (available / selected / taken)
- Multi-tier ticket pricing — Adult, Senior, and Student
- Real-time order summary that updates as tickets and seats are chosen
- Input validation for customer name and email
- Printable text receipts with a unique booking reference per transaction
- Search and category filtering via a JComboBox
- Enhanced GUI with show images and a background-audio toggle

## Tech Stack

- Java
- Java Swing (desktop GUI)
- CSV file storage for musical data and receipt output
- Developed in NetBeans

## Project Structure

```
src/
├── Main.java                # Application entry point
├── MainFrame.java           # Main application window
├── BookingPanel.java        # Booking flow and seat selection
├── BrowseMusicalPanel.java  # Musical listings
├── SchedulePanel.java       # Show schedules
├── models/                  # Booking, Musical, Showtime, Ticket
├── data/                    # CSVDataManager, ValidationHelper
└── gui/                     # Custom Swing components (buttons, panels, cards, audio)
```

The code is organised into separate model, data, and GUI packages, with a set of reusable custom Swing components (rounded buttons, gradient panels, star ratings, musical cards).

## Getting Started

### Prerequisites
- JDK 17 or later
- NetBeans (recommended) or another Java IDE

### Run in NetBeans
1. Clone the repository:
   ```bash
   git clone https://github.com/AmechiDavid/musical-ticket-system.git
   ```
2. Open the project folder in NetBeans.
3. Run `Main.java`.

### Run from the command line
From the `src` folder:
```bash
javac Main.java
java Main
```

## Testing

Validated with **24 white-box test cases** covering ticket selection, seat-count matching, name and email validation, ticket-counter logic, price calculation, and booking-reference generation — supported by control-flow analysis of the booking-confirmation method.

## Screenshots
![alt text](image-2.png)
![System booking functionality](image.png)
![Musical showtimes](image-1.png)

## Author

**Amechi David Morah**
- GitHub: [@AmechiDavid](https://github.com/AmechiDavid)

