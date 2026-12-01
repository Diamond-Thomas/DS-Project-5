import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        ArrayCollection<Artifact> Artifacts = new ArrayCollection<>(10);

        Artifact Item1 = new Artifact("A101", "Stone Axe", "Neolithic");
        Artifact Item2 = new Artifact("B205", "Bronze Dagger", "Bronze Age");
        Artifact Item3 = new Artifact("C309", "Greek Vase", "Classical Era");

        Artifacts.add(Item1);
        Artifacts.add(Item2);
        Artifacts.add(Item3);

        System.out.println("=== INITIAL CATALOG ===");
        System.out.println("Collection size: " + Artifacts.size());

        Artifact search = new Artifact("B205", "", "");
        System.out.println("Contains B205? " + Artifacts.contains(search));
        System.out.println(Artifacts.get(search));

        boolean wasRemoved = Artifacts.remove(new Artifact("A101", "", ""));
        System.out.println("Was A101 removed? " + wasRemoved);
        System.out.println("New collection size: " + Artifacts.size());
        System.out.println("Still contains A101? " + Artifacts.contains(new Artifact("A101", "", "")));



        //Linked List Part

        LinkedCollection<Artifact> moreArtifacts = new LinkedCollection<>();

        moreArtifacts.add(new Artifact("Bio101", "Biology Book", "Modern"));
        moreArtifacts.add(new Artifact("Tech101", "Tech Book", "Modern"));
        moreArtifacts.add(new Artifact("Math101", "Math Book", "Modern"));

        Artifact searchKey = new Artifact("Tech101", "", "");

        System.out.println(moreArtifacts.contains(searchKey));
        System.out.println(moreArtifacts.get(searchKey));

        moreArtifacts.remove(searchKey);

        System.out.println(moreArtifacts.size());




        //THIS IS PART OF PHASE THREE!!!


        System.out.println("\n\n\n=== SORTING PHASE!!! ===");

        ArrayList<Artifact> modernArtifacts = new ArrayList<>();

        modernArtifacts.add(new Artifact("M04", "Mask", "Modern"));
        modernArtifacts.add(new Artifact("A01", "Arrow", "Modern"));
        modernArtifacts.add(new Artifact("Z99", "Zebra Hide", "Modern"));
        modernArtifacts.add(new Artifact("B12", "Balloon", "Modern"));

        System.out.println("\nBefore Sorting:");

        for (Artifact artifact : modernArtifacts) {
            System.out.println(artifact);
        }

        Collections.sort(modernArtifacts);

        System.out.println("\nAfter Sorting:");

        for (Artifact artifact : modernArtifacts) {
            System.out.println(artifact);
        }



    }
}
