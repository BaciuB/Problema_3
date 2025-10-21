public class Nummer {
    int[] digits;

    public Nummer(int[] digits) {
        this.digits = digits;
    }

    public Nummer add(Nummer other) {
        int minte = 0;
        int[] result = new int[digits.length];

        for (int i = digits.length - 1; i >= 0; i--) {
            int sum = this.digits[i] + other.digits[i] + minte;
            result[i] = sum % 10;
            minte = sum / 10;
        }

        if (minte > 0) {
            int[] extended = new int[result.length + 1];
            extended[0] = minte;

            for (int i = 0; i < result.length; i++) {
                extended[i + 1] = result[i];
            }

            result = extended;
        }

        return new Nummer(result);
    }

    public Nummer subtract(Nummer other) {
        int imprumut = 0;
        int[] result = new int[digits.length];

        for (int i = digits.length - 1; i >= 0; i--) {
            int diff = this.digits[i] - other.digits[i] - imprumut;
            if (diff < 0) {
                diff += 10;
                imprumut = 1;
            } else {
                imprumut = 0;
            }
            result[i] = diff;
        }

        return new Nummer(result);
    }

    public Nummer multiply(int number) {
        int minte = 0;
        int[] result = new int[digits.length];

        for (int i = digits.length - 1; i >= 0; i--) {
            int prod = this.digits[i] * number + minte;
            result[i] = prod % 10;
            minte = prod / 10;
        }

        if (minte > 0) {
            int[] extended = new int[result.length + 1];
            extended[0] = minte;

            for (int i = 0; i < result.length; i++) {
                extended[i + 1] = result[i];
            }

            result = extended;
        }

        return new Nummer(result);
    }

    public Nummer divide(int number) {
        int rest = 0;
        int[] result = new int[digits.length];

        for (int i = 0; i < digits.length; i++) {
            int current = rest * 10 + this.digits[i];
            result[i] = current / number;
            rest = current % number;
        }

        return new Nummer(result);
    }
}
