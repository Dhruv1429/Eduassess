package EduAssess;

import java.util.List;
import java.util.PriorityQueue;

public class RankManager {

    public void displayTopRankers(List<Student> list, int count) {

        PriorityQueue<Student> maxHeap =
                new PriorityQueue<>((a, b) -> b.marks - a.marks);

        maxHeap.addAll(list);

        for (int i = 0; i < count && !maxHeap.isEmpty(); i++) {

            System.out.println((i + 1) + ". " + maxHeap.poll());
        }
    }
}