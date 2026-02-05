//package com.example.newskazakistanapp.model.request;
//
//import lombok.Data;
//
//@Data
//public class AboutUsRequest {
//    private String title;
//    private String description;
//}
package com.example.newskazakistanapp.model.request;

import lombok.Data;

import java.util.Map;

/** Üç dilli: az, en, uz */
@Data
public class AboutUsRequest {
    private Map<String, String> title;
    private Map<String, String> description;
    private String imageUrl;
}