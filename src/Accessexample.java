
    class AccessExample {
        public int publicField = 1;
        protected int protectedField = 2;
        int defaultField = 3;
        private int privateField = 4;
        public void showFields() {
            System.out.println("Public: " + publicField);
            System.out.println("Protected: " + protectedField);
            System.out.println("Default: " + defaultField);
            System.out.println("Private: " + privateField);
        }
    

        public static void main(String[] args) {
            AccessExample obj = new AccessExample();
            obj.showFields();
        }
    }

