package com.harshit.calenderAssistant.entity;

import com.harshit.calenderAssistant.entity.Meeting;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @OneToMany(mappedBy = "owner")
    private List<Meeting> ownedMeetings;

    @ManyToMany(mappedBy = "participants")
    private List<Meeting> participatingMeetings;
}