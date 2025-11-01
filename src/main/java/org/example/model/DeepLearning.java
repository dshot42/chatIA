package org.example.model;

import org.springframework.data.mongodb.core.mapping.Document;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.data.annotation.Id;
import java.util.Map;

@Document(collection = "deeplearning")
public class DeepLearning {


    @Id
    private String id;

    @JsonProperty
    public Map<String,String> data;
}
