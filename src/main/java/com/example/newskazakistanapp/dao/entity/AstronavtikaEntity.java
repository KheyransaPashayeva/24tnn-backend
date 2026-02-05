//package com.example.newskazakistanapp.dao.entity;
//
//import jakarta.persistence.*;
//import lombok.AllArgsConstructor;
//import lombok.Builder;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//
//import java.time.LocalDateTime;
//
//@Entity
//@Table(name="astronavtika")
//@Data
//@AllArgsConstructor
//@NoArgsConstructor
//@Builder
//public class AstronavtikaEntity {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @Column(nullable = false)
//    private String name;
//
//    @Column(nullable = false)
//    private String mission;
//
//    private LocalDateTime createdAt =  LocalDateTime.now();
//}
//

package com.example.newskazakistanapp.dao.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name="astronavtika")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AstronavtikaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String mission;

    private LocalDateTime createdAt =  LocalDateTime.now();
}
