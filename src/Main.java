class Main {
    public static void main(String[] args) {
        Nummer n1 = new Nummer(new int[]{1, 3, 0, 0, 0, 0, 0, 0, 0});
        Nummer n2 = new Nummer(new int[]{8, 7, 0, 0, 0, 0, 0, 0, 0});
        Nummer sum = n1.add(n2);
        Nummer diff = n2.subtract(n1);
        Nummer prod = n1.multiply(3);
        Nummer div = n2.divide(8);

        for (int d : sum.digits)
            System.out.print(d + " ");

        System.out.println();

        for (int d : diff.digits)
            System.out.print(d + " ");

        System.out.println();

        for (int d : prod.digits)
            System.out.print(d + " ");

        System.out.println();

        for (int d : div.digits)
            System.out.print(d + " ");
    }
}

