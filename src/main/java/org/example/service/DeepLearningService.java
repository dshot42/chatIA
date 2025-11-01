package org.example.service;

import org.example.model.DeepLearning;
import org.example.repository.DeepLearningRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class DeepLearningService {
@Autowired
public DeepLearningRepository deepLearningRepository;

@Autowired
private  MongoTemplate mongoTemplate;

    public void queryHandler(String query) {
        // Implementation goes here
      // theme
        // result
    }

    public void learn(String input) {
        // On parse l'entrée en JSON
        Map<String, String> jsonObject = parseToJson(input);
        DeepLearning deepLearning = new DeepLearning();
        deepLearning.data = jsonObject;
        System.out.println("[insert] new Entry in DeepLearning DB : " + deepLearning.data.toString());
        deepLearningRepository.save(deepLearning);
    }

    public static Map<String, String> parseToJson(String input) {
        // On découpe d’abord les paires clé:valeur
        String[] parts = input.split("\\s*,\\s*");

        Map<String, String> map = new LinkedHashMap<>();

        for (String part : parts) {
            // découpe à partir du premier ":"
            String[] kv = part.split(":", 2);
            if (kv.length == 2) {
                String key = kv[0].trim();
                String value = kv[1].trim();
                map.put(key, value);
            }
        }

        return map;
    }

    public List<DeepLearning> searchInDb(String query) {
        String theme = null;
        if (parseToJson(query).containsKey("theme")) {
            theme = parseToJson(query).get("theme");
        }
        if (theme == null) {
            return  deepLearningRepository.findAll();
        } else {
            return  deepLearningRepository.findAll();

          // return this.findByKey(theme);
        }
    }


    public List<DeepLearning> findByKey(String key) {
        Query query = new Query();
        query.addCriteria(Criteria.where("object.data." + key).exists(true));
        return mongoTemplate.find(query, DeepLearning.class);
    }
}
