package org.example;

import org.example.service.NeuronalNode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Configuration;

import java.util.Scanner;


@Configuration
@SpringBootApplication
public class Main {

    static NeuronalNode neuronalNode;

    @Autowired
    public Main(NeuronalNode neuronalNode) {
        this.neuronalNode = neuronalNode;
    }


    public static void main(String[] args) {
        try {
            SpringApplication.run(Main.class, args);
            Scanner scanner = new Scanner(System.in); // Crée un scanner lié à l'entrée standard (clavier)

            removeAllCollection();
           learningPersonne();
           learningString();
            query();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    private static void removeAllCollection ()   {
        neuronalNode.deepLearningService.deepLearningRepository.deleteAll();
    }

    private static void learningPersonne() throws InterruptedException {
        neuronalNode.analyseRequest("[learn] theme:personnage , result: Michael Jackson , age: 50 ans , profession: chanteur , date de naissance: 29 aout 1958 , date de decès: 25 juin 2009");
        neuronalNode.analyseRequest("[learn] theme:personnage , result: Albert Einstein , age: 76 ans , profession: physicien , date de naissance: 14 mars 1879 , date de décès: 18 avril 1955");
        neuronalNode.analyseRequest("[learn] theme:personnage , result: Leonardo da Vinci , age: 67 ans , profession: peintre et inventeur , date de naissance: 15 avril 1452 , date de décès: 2 mai 1519");
        neuronalNode.analyseRequest("[learn] theme:personnage , result: Marie Curie , age: 66 ans , profession: chimiste , date de naissance: 7 novembre 1867 , date de décès: 4 juillet 1934");
        neuronalNode.analyseRequest("[learn] theme:personnage , result: Nelson Mandela , age: 95 ans , profession: homme politique , date de naissance: 18 juillet 1918 , date de décès: 5 décembre 2013");
        neuronalNode.analyseRequest("[learn] theme:personnage , result: Frida Kahlo , age: 47 ans , profession: peintre , date de naissance: 6 juillet 1907 , date de décès: 13 juillet 1954");
        neuronalNode.analyseRequest("[learn] theme:personnage , result: Mahatma Gandhi , age: 78 ans , profession: leader politique , date de naissance: 2 octobre 1869 , date de décès: 30 janvier 1948");
        neuronalNode.analyseRequest("[learn] theme:personnage , result: Marilyn Monroe , age: 36 ans , profession: actrice , date de naissance: 1 juin 1926 , date de décès: 5 août 1962");
        neuronalNode.analyseRequest("[learn] theme:personnage , result: William Shakespeare , age: 52 ans , profession: dramaturge , date de naissance: 26 avril 1564 , date de décès: 23 avril 1616");
        neuronalNode.analyseRequest("[learn] theme:personnage , result: Martin Luther King Jr. , age: 39 ans , profession: activiste , date de naissance: 15 janvier 1929 , date de décès: 4 avril 1968");
        neuronalNode.analyseRequest("[learn] theme:personnage , result: Coco Chanel , age: 87 ans , profession: styliste , date de naissance: 19 août 1883 , date de décès: 10 janvier 1971");

    }

    private static void learningString() throws InterruptedException {
        neuronalNode.analyseRequest("[learn] theme:info , result: toto est un personnage fictif souvent utilisé dans les blagues et les histoires humoristiques.");
        neuronalNode.analyseRequest("[learn] theme:info , result: titi est un petit oiseau jaune célèbre pour être le compagnon de Grosminet dans les dessins animés de Warner Bros.");
    }

    private static void query() throws InterruptedException {
        neuronalNode.analyseRequest("[query] theme:personnage , qui est Michael Jackson et quel age a t-il ?");
        neuronalNode.analyseRequest("[query] theme=personnage, qui est Martin Luther King ?");
        neuronalNode.analyseRequest("[query] qui faisait de la politique ?");
        neuronalNode.analyseRequest("[query] toto est il un oiseau  ?");
    }
}
