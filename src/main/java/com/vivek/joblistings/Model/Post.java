package com.vivek.joblistings.Model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document (collection = "Jobs")
public class Post {

    private String title;
    private String desc;
    private String payRate;
    private int exp;
    private String[] techs;

}
