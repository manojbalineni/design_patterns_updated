package Structural.iterator;

class NameCollection implements Collection<String> {
    private String[] names = {"John", "Emma", "Raj", "Priya"};

    @Override
    public Iterator<String> createIterator() {
        return new NameIterator();
    }

    // Inner class for Concrete Iterator
    private class NameIterator implements Iterator<String> {
        int index = 0;

        @Override
        public boolean hasNext() {
            return index < names.length;
        }

        @Override
        public String next() {
            if (this.hasNext()) {
                return names[index++];
            }
            return null;
        }
    }
}