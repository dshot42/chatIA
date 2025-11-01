package org.example.service;

import org.springframework.stereotype.Service;

import java.text.Normalizer;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

@Service
public class PredicateService {

    // Predicate<Double> reluxPredicate = relux(0.4);

    private Predicate<Double> relux(double seuil) { // 0,5
        return score -> {
            // “Relux” = accepte si le score dépasse le seuil OU s’en approche
            double marge = 0.1; // tolérance IA
            return score >= seuil - marge;
        };
    }

    private static Predicate<Double> sigmoid(double tolerance) {
        return score -> {
            // calcul de la sigmoïde
            double s = 1 / (1 + Math.exp(-10 * (score - 0.5)));
            // renvoie true si sigmoïde dépasse le seuil
            return s >= tolerance;
        };
    }

    // ---- 🔹 Algorithme de similarité (Jaccard simplifié) ----
    private static double similarity(String text, String query) {
        // Normalisation : minuscules et suppression accents
        text = Normalizer.normalize(text, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .toLowerCase();
        query = Normalizer.normalize(query, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .toLowerCase();

        // Split en mots
        Set<String> textWords = Arrays.stream(text.split("\\W+"))
                .filter(w -> !w.isBlank())
                .collect(Collectors.toSet());

        Set<String> queryWords = Arrays.stream(query.split("\\W+"))
                .filter(w -> !w.isBlank())
                .collect(Collectors.toSet());

        if (textWords.isEmpty() || queryWords.isEmpty()) return 0.0;

        // Intersection des mots du texte avec ceux de la query
        Set<String> intersection = new HashSet<>(textWords);
        intersection.retainAll(queryWords);

        // Union pour ratio (ou juste taille query si tu veux ratio par rapport à query)
        return (double) intersection.size() / queryWords.size();
    }


    public Map<Double, Map<String, String>> predicat(String query, Map<String, String> knowledgeBase) {
        //example
        List<Double> averageList = new ArrayList<>();
        Map<Double, String> resultMap  = new HashMap<>(); // copie pour modification
        int i = 0;
        for (var entry : knowledgeBase.entrySet()) {
            double score = similarity(entry.getValue(), query);
            Predicate<Double> predict = sigmoid(0.01);
            if (predict.test(score)) { // seuil IA minimal
                resultMap.put(score,entry.getValue());
                averageList.add(score);
                i++;
            }
        }
        Double avergeScore = averageList.stream()
                .mapToDouble(Double::doubleValue).average()
                .orElse(0); // returns 0 if list is empty

        Map<Double, Map<String, String>> res = new HashMap<>();
        res.put(avergeScore, knowledgeBase);
        return res;
    }


}
