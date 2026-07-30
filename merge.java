import java.util.PriorityQueue;

public class MergeKSortedLists {

    // Definition for singly-linked list.
    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }

    public static ListNode mergeKLists(ListNode[] lists) {

        PriorityQueue<ListNode> pq = new PriorityQueue<>(
                (a, b) -> a.val - b.val);

        // Add first node of each list
        for (ListNode node : lists) {
            if (node != null)
                pq.offer(node);
        }

        ListNode dummy = new ListNode(-1);
        ListNode curr = dummy;

        while (!pq.isEmpty()) {

            ListNode smallest = pq.poll();

            curr.next = smallest;
            curr = curr.next;

            if (smallest.next != null)
                pq.offer(smallest.next);
        }

        return dummy.next;
    }

    // Create linked list
    static ListNode createList(int[] arr) {

        ListNode dummy = new ListNode(-1);
        ListNode curr = dummy;

        for (int x : arr) {
            curr.next = new ListNode(x);
            curr = curr.next;
        }

        return dummy.next;
    }

    // Print linked list
    static void printList(ListNode head) {

        while (head != null) {
            System.out.print(head.val + " ");
            head = head.next;
        }

        System.out.println();
    }

    public static void main(String[] args) {

        ListNode[] lists = new ListNode[3];

        lists[0] = createList(new int[]{1,4,5});
        lists[1] = createList(new int[]{1,3,4});
        lists[2] = createList(new int[]{2,6});

        ListNode ans = mergeKLists(lists);

        printList(ans);
    }
}