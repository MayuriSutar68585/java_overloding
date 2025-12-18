class java_overloding {

    void show() {
        System.out.println("No parameters");
    }

    void show(int a) {
        System.out.println("Integer value: " + a);
    }

    void show(int a, int b) {
        System.out.println("Two integers: " + a + " and " + b);
    }

    public static void main(String[] args) {
        java_overloding obj = new java_overloding();

        obj.show();
        obj.show(10);
        obj.show(10, 20);
    }
}
