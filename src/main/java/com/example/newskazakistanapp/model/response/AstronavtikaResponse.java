//package com.example.newskazakistanapp.model.response;
//
//import lombok.Data;
//
//import java.time.LocalDateTime;
//
//@Data
//public class AstronavtikaResponse {
//    private long id;
//    private String name;
//    private String mission;
//    private LocalDateTime createdAt;
//}
package com.example.newskazakistanapp.model.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AstronavtikaResponse {
    private long id;
    private String name;
    private String mission;
    private LocalDateTime createdAt;
}