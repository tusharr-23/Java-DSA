package Hashing;

import java.util.*;

//HashMap Implementation
public class HashMapImpt {

    static class HashMap<K,V> { //K & V are generic -- parametarized  types( means key & value are of any datatypes)
                                //when our type is not fixed than we call it generic -- sab k liye general
                                //this class object always have two values K(key) and V(value)
        private class Node {
            K key;
            V value;
            public Node(K key, V value) {  //these node are LL nodes present in bucket
                this.key = key;
                this.value = value;
            }
        }

        private int n; //n  -- total number of nodes exists HashMap
        private int N; //N(buckets.length)
        private LinkedList<Node> buckets[]; //array(we can say it actual HashMap)

        @SuppressWarnings("unchecked") //we have to give the type of LL while initializing buckets
                                       //otherwise java compiler give error (in some versions) so we add this LINE
        public HashMap() {
            this.N = 4;
            this.buckets = new LinkedList[4]; //initializing buckets
            for(int i=0; i<4; i++) {
                //if we don't create this LL then we have only empty array
                this.buckets[i] = new LinkedList<>(); //create LL at each idx (so we can put directly here)
                                                      //otherwise we have to check whether LL is exists or not in func
            }
        }

        private int hashFunction(K key) {
            int hc = key.hashCode();  //inbuilt func - for any object or value -- return hashcode(int)
            return Math.abs(hc) % N; //because hc may be -ve but we want +ve value only
                                //we took modulo because we want value between 0 to N-1(bucket size), here it is 4
        }

        private int searchInLL(K key, int bi) {
            LinkedList<Node> ll = buckets[bi];
            int di = 0;

            for(int i=0; i<ll.size(); i++) {
                Node node = ll.get(i);
                if(node.key == key) {
                    return di;
                }
                di++;
            }

            return -1;
        }

        @SuppressWarnings("unchecked")
        private void rehash() { //used to optimize our data structure (HashMap)
            //store our curr data
            LinkedList<Node> oldBuck[] = buckets;
            //now empty the bucket -- make size double 
            buckets = new LinkedList[N*2];
            N = 2*N;
            for(int i=0; i<buckets.length; i++) {
                this.buckets[i] = new LinkedList<>();
            }
            //add nodes into bucket from oldBuck
            //reinitialize bucket
            for(int i=0; i<oldBuck.length; i++) {
                LinkedList<Node> ll = oldBuck[i];
                for(int j=0; j<ll.size(); j++) {
                    Node node = ll.remove();
                    put(node.key, node.value);
                }
            }
        }

        //All functions have same TC i.e. O(lambda) = O(1)
        public void put(K key, V value) {
            //find out our bucket idx
            int bi = hashFunction(key); 
            //search in LL -- try to find data idx
            //if key already exists we get valid idx otherwise -1
            int di = searchInLL(key, bi); 
            //already exists -- valid idx
            if(di != -1) {
                Node node = buckets[bi].get(di); //accessing that particular node
                node.value = value; //update the value
            } else { //not exists
                buckets[bi].add(new Node(key, value)); //create/add new node in bi indexed LL
                n++;
            }

            //checking for rehashing -- lambda
            double lambda = (double)n/N;
            //threshold value = 2.0
            if(lambda > 2.0) { //if lambda value becomes greater than threshold value than we do rehashing
                rehash();
            }
        }

        public boolean containsKey(K key) {
            int bi = hashFunction(key);
            int di = searchInLL(key, bi);

            if(di != -1) { //key exists
                return true;
            } else {
                //key not exists
                return false;
            }
        }

        public V remove(K key) {
            int bi = hashFunction(key);
            int di = searchInLL(key, bi);

            if(di != -1) { //key exists
                Node node = buckets[bi].remove(di); //remove node
                n--;
                return node.value;
            } else {
                //key not exists
                return null;
            }
        }

        public V get(K key) {
            int bi = hashFunction(key);
            int di = searchInLL(key, bi);

            if(di != -1) { //key exists
                Node node = buckets[bi].get(di);
                return node.value;
            } else {
                //key not exists
                return null;
            }
        }

        public ArrayList<K> keySet() {
            ArrayList<K> keys = new ArrayList<>();

            for(int i=0; i<buckets.length; i++) {
                LinkedList<Node> ll = buckets[i];
                for(Node node : ll) {
                    keys.add(node.key);
                }
            }

            return keys;
        }

        public boolean isEmpty() {
            return n == 0;
        }
    }
    

    public static void main(String[] args) {
        HashMap<String, Integer> hm = new HashMap<>();
        hm.put("India", 100);
        hm.put("China", 150);
        hm.put("US", 50);
        hm.put("Nepal", 5);

        ArrayList<String> keys = hm.keySet();
        for (String key : keys) {
            System.out.println(key);
        }

        System.out.println(hm.get("India"));
        System.out.println(hm.remove("India"));
        System.out.println(hm.get("India")); //check why this line give error
    }
}