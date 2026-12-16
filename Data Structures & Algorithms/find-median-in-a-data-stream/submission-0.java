class MedianFinder {

    PriorityQueue<Integer> sh;
    PriorityQueue<Integer> uh;

    public MedianFinder() {
        uh = new PriorityQueue<>((a,b)->Integer.compare(a,b));// min heap
        sh = new PriorityQueue<>((a,b)->Integer.compare(b,a)); // max heap
    }
    
    public void addNum(int num) {
        sh.add(num);
        uh.add(sh.poll());
        if(uh.size()-sh.size()>1)
            sh.add(uh.poll());
    }
    
    public double findMedian() {
        if(uh.size()>sh.size())
            return (double) uh.peek();
        else{// equal length i.e. even length
            return ((double) sh.peek() + (double) uh.peek())/2;
        }
    }
}
