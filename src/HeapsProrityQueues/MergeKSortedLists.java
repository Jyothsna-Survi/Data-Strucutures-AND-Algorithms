package HeapsProrityQueues;

import java.util.PriorityQueue;


class ListNode {
    int val;
    ListNode next;
    ListNode(int x){ val = x; }
}

public class MergeKSortedLists {
public static ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> pq = new PriorityQueue<>((a,b)->a.val - b.val);

        for (ListNode node : lists)
            if (node != null) pq.offer(node);

        ListNode dummy = new ListNode(0);
        ListNode cur = dummy;

        while (!pq.isEmpty()) {
            ListNode min = pq.poll();
            cur.next = min;
            cur = cur.next;
            if (min.next != null) pq.offer(min.next);
        }
        return dummy.next;
    }

    public static void main(String[] args) {
        ListNode l1 = new ListNode(1); l1.next = new ListNode(4); l1.next.next = new ListNode(5);
        ListNode l2 = new ListNode(1); l2.next = new ListNode(3); l2.next.next = new ListNode(4);
        ListNode l3 = new ListNode(2); l3.next = new ListNode(6);

        ListNode[] lists = {l1,l2,l3};
        ListNode res = mergeKLists(lists);

        System.out.print("Merged List: ");
        while (res != null) {
            System.out.print(res.val + " ");
            res = res.next;
        }
    }
}
