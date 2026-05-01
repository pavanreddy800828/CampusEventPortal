package com.campusevents;

import com.campusevents.models.Event;
import com.campusevents.repositories.EventRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;

@Component
public class DataInitializer implements CommandLineRunner {

    private final EventRepository eventRepository;

    public DataInitializer(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (eventRepository.count() == 0) {
            Event e1 = new Event();
            e1.setTitle("Annual Tech Symposium");
            e1.setDescription("A gathering of tech enthusiasts to discuss the latest in AI and Software Engineering.");
            e1.setDepartment("Computer Science");
            e1.setType("Conference");
            e1.setVenue("Main Auditorium");
            e1.setEventDate(LocalDateTime.now().plusDays(5));
            e1.setEventTime("10:00 AM");
            e1.setCapacity(200);

            Event e2 = new Event();
            e2.setTitle("Cultural Fest 2026");
            e2.setDescription("Annual cultural festival featuring dance, music, and art competitions.");
            e2.setDepartment("Arts & Culture");
            e2.setType("Festival");
            e2.setVenue("Open Ground");
            e2.setEventDate(LocalDateTime.now().plusDays(10));
            e2.setEventTime("05:00 PM");
            e2.setCapacity(500);

            Event e3 = new Event();
            e3.setTitle("Robotics Workshop");
            e3.setDescription("Hands-on workshop on building and programming robots using Arduino.");
            e3.setDepartment("Electronics");
            e3.setType("Workshop");
            e3.setVenue("Lab 402");
            e3.setEventDate(LocalDateTime.now().plusDays(3));
            e3.setEventTime("09:00 AM");
            e3.setCapacity(50);

            Event e4 = new Event();
            e4.setTitle("Guest Lecture: Quantum Computing");
            e4.setDescription("Expert talk by Dr. Smith on the future of quantum computing.");
            e4.setDepartment("Physics");
            e4.setType("Seminar");
            e4.setVenue("Seminar Hall A");
            e4.setEventDate(LocalDateTime.now().plusDays(7));
            e4.setEventTime("02:00 PM");
            e4.setCapacity(150);

            Event e5 = new Event();
            e5.setTitle("Inter-College Basketball Tournament");
            e5.setDescription("Annual sports event with teams from across the state.");
            e5.setDepartment("Sports");
            e5.setType("Sports");
            e5.setVenue("Indoor Stadium");
            e5.setEventDate(LocalDateTime.now().plusDays(15));
            e5.setEventTime("08:00 AM");
            e5.setCapacity(1000);

            Event e6 = new Event();
            e6.setTitle("Startup Pitch Competition");
            e6.setDescription("Platform for student entrepreneurs to pitch their startup ideas.");
            e6.setDepartment("Business & Management");
            e6.setType("Competition");
            e6.setVenue("Conference Room 1");
            e6.setEventDate(LocalDateTime.now().plusDays(12));
            e6.setEventTime("11:00 AM");
            e6.setCapacity(100);

            Event e7 = new Event();
            e7.setTitle("Photography Exhibition");
            e7.setDescription("Showcase of selected photographs captured by our talented students.");
            e7.setDepartment("Media & Communication");
            e7.setType("Exhibition");
            e7.setVenue("Art Gallery");
            e7.setEventDate(LocalDateTime.now().plusDays(8));
            e7.setEventTime("10:00 AM");
            e7.setCapacity(300);

            Event e8 = new Event();
            e8.setTitle("Hackathon 24H");
            e8.setDescription("A 24-hour coding marathon to build innovative solutions.");
            e8.setDepartment("Computer Science");
            e8.setType("Competition");
            e8.setVenue("Computer Center");
            e8.setEventDate(LocalDateTime.now().plusDays(20));
            e8.setEventTime("09:00 AM");
            e8.setCapacity(120);

            Event e9 = new Event();
            e9.setTitle("Blood Donation Camp");
            e9.setDescription("A noble initiative to donate blood and save lives.");
            e9.setDepartment("Social Service");
            e9.setType("Volunteering");
            e9.setVenue("Student Center");
            e9.setEventDate(LocalDateTime.now().plusDays(4));
            e9.setEventTime("09:00 AM");
            e9.setCapacity(200);

            Event e10 = new Event();
            e10.setTitle("Alumni Meet 2026");
            e10.setDescription("A grand reunion for our alumni to reconnect and network.");
            e10.setDepartment("Alumni Association");
            e10.setType("Meetup");
            e10.setVenue("Grand Banquet Hall");
            e10.setEventDate(LocalDateTime.now().plusDays(30));
            e10.setEventTime("06:00 PM");
            e10.setCapacity(400);

            eventRepository.saveAll(Arrays.asList(e1, e2, e3, e4, e5, e6, e7, e8, e9, e10));
        }
    }
}
