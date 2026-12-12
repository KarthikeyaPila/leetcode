class Solution {
    // map <>
    HashMap<Node, Node> map = new HashMap<>();

    public Node copyRandomList(Node head) {
        if(head == null) return null; 
        if(map.containsKey(head)) return map.get(head);

        Node copy = new Node(head.val);
        map.put(head, copy); // the copy is a node with just he value field. 
        // both the next and random field are null.
        // populates the entire list beforehand. so the funcitons down will 
        // directly get it from there.

        copy.next = copyRandomList(head.next);
        copy.random = copyRandomList(head.random);

        return copy;
    }
}
