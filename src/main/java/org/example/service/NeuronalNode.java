package org.example.service;


import org.example.model.DeepLearning;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

@Service
public class NeuronalNode {

    @Autowired
    public DeepLearningService deepLearningService;

    @Autowired
    public PredicateService predicateService;

    public void analyseRequest(String request) throws InterruptedException {
        if (request.contains("[learn]")) {
            deepLearningService.learn(request.replace("[learn]", ""));
        } else if (request.contains("[query]")) {
            this.search(request.replace("[query]", ""));
        }
    }

    public void search(String query) throws InterruptedException {
        System.out.println("\n🔍 Recherche pour : \"" + query + "\"");

        List<DeepLearning> listDL = deepLearningService.searchInDb(query);
        List<Map<Double, Map<String, String>>> results = new java.util.ArrayList<>();

        ExecutorService executor = Executors.newFixedThreadPool(listDL.size());
        List<Callable<String>> tasks = new ArrayList<>();
        for (DeepLearning dl : listDL) {
            tasks.add(
                    () -> {
                        Map<Double, Map<String, String>> predicat = predicateService.predicat(query.replace("[query]", ""), dl.data);
                        if (predicat.entrySet().iterator().next().getKey() > 0.1) results.add(predicat);
                        return "Done";
                    });
        }
        List<Future<String>> futures = executor.invokeAll(tasks); // blocks until all done
        executor.shutdown();

        results.sort((a, b) ->
        {
            Double keyA = a.keySet().iterator().next();
            Double keyB = b.keySet().iterator().next();
            return keyB.compareTo(keyA); // descending
        });

        // Print sorted list
        if (!results.isEmpty()) {
            results.forEach((e) -> {
                e.forEach((key, value) -> System.out.println(key + " => " + value.toString()));
            });
        } else {
            System.out.println("\n❌ No Result founded");
        }

    }

}
