package aoc2026;

import aoc.Day;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Day6 implements Day {
    record Node(Integer value, Set<Integer> ancestors){
        Node(Integer value, Integer ancestor){
            this(value, new HashSet<>(Set.of(ancestor)));
        }

        Node(String s){
            String[] split = s.split("-");
            var value = Integer.parseInt(split[0]);
            var ancestors = Stream.of(split[1].split(","))
                .map(Integer::parseInt)
                .collect(Collectors.toCollection(HashSet::new));

            this(value, ancestors);
        }

        void addAncestor(Integer value){
            addAncestor(Set.of(value));
        }

        public void addAncestor(Set<Integer> ancestors) {
            this.ancestors.addAll(ancestors);
        }
    }

    record Grid(Set<Node> nodes){
        Grid(){
            this(new HashSet<>());
        }

        Grid addNode(Node node){
            findByValue(node.value())
                .ifPresentOrElse(
                    n -> n.addAncestor(node.ancestors()),
                    () -> nodes.add(node));

            node.ancestors()
                .forEach(a -> {
                    findByValue(a)
                        .ifPresentOrElse(
                            n -> n.addAncestor(node.value),
                            () -> {
                               nodes.add(new Node(a, node.value));
                            });

                    ;
                });

            return this;
        }

        private Optional<Node> findByValue(Integer value){
            return nodes.stream()
                .filter(n -> n.value().equals(value))
                .findFirst();
        }

        Integer middle(){
            // eliminovat vsetky, ktore maju 2, alebo 3 ancestory a takto to spravit az kym neostane len 1
            // najskor ich najdi a az tak odstran
            // ale mozno to nevyjde, kedze mi nesedia pocty ohladom hrany

            IO.println(nodes.stream()
                .filter(n -> /*n.ancestors().size() == 2 ||*/ n.ancestors().size() == 3)
                .count());

            nodes.stream().mapToInt(Node::value).sorted().forEach(IO::println);
            return 0;
        }
    }

    @Override
    public Integer part1(Stream<String> input) {
        Grid grid = input.map(Node::new)
            .reduce(new Grid(), Grid::addNode, (g1, g2) -> g1);
        grid.middle();
        return 0;
    }

    @Override
    public Integer part2(Stream<String> input) {
        Grid grid = input.map(Node::new)
            .reduce(new Grid(), Grid::addNode, (g1, g2) -> g1);

        return 0;
    }

    @Override
    public String inputClassPath() {
        return "/aoc2026/day6.txt";
    }
}
