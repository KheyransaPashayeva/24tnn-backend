//package com.example.newskazakistanapp.model.response;
//
//import lombok.Data;
//
//import java.time.LocalDateTime;
//
//@Data
//public class AboutUsResponse {
//private long id;
//private String title;
//private String description;
//private LocalDateTime createdAt;
//}
package com.example.newskazakistanapp.model.response;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

@Data
public class AboutUsResponse {
    private long id;
    private Map<String, String> title;
    private Map<String, String> description;
    private String imageUrl;
    private LocalDateTime createdAt;
}