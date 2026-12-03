
/**
 *
 * @author gladysarias
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

// --- Heap Implementation ---
class HeapPriorityQueue<K extends Comparable<K>> {
    private ArrayList<K> heap = new ArrayList<>();

    // Helper methods
    protected int parent(int j) { 
        return (j - 1) / 2;
    }
    protected int left(int j) { 
        return 2 * j + 1;
    }
    protected int right(int j) {
        return 2 * j + 2; 
    }
    public int size() { 
        return heap.size(); 
    }
    public boolean isEmpty() { 
        return heap.isEmpty(); 
    }
     private void swap(int i, int j) {
        K temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    public void insert(K key) {
        heap.add(key);
        upheap(heap.size() - 1);
    }

      public K removeMin() {
        if (isEmpty()) return null;
        K answer = heap.get(0);
        // Move last element to root
        K last = heap.remove(heap.size() - 1);
        if (!heap.isEmpty()) {
            heap.set(0, last);
            downheap(0);
        }
        return answer;
     }
    
      public K min() {
        return isEmpty() ? null : heap.get(0);
    }

    private void upheap(int j) {
        // TODO: While j > 0 and parent > child, swap and move up
        
        while(j>0){
            //parent of j
            int par = parent(j);;
            //comparing the parent and child
            if (heap.get(j).compareTo(heap.get(par)) >= 0) {
                break;
             }
            //swapping
            swap(j, par);
            //moving up
            j = par;
       }
    }

    private void downheap(int j) {
        // TODO: While j has left child...
         while (left(j) < heap.size()) {
              // Find smaller child, swap if child < parent, move down
              int smallChild = left(j);
              
                if (right(j) < heap.size() && heap.get(right(j)).compareTo(heap.get(left(j))) < 0) {
                    smallChild = right(j);
                }

                if (heap.get(j).compareTo(heap.get(smallChild)) <= 0) {
                     break;
                }
            //swapping
            swap(j, smallChild);
            //moving down
            j = smallChild;
        }
    }
}
