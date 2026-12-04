package king.greg.aoc2026;

import java.util.List;

public record Day04 (List<String> barcodes) {

    public int totalInstructions() {
        int total = 0;
        for (final String barcode : barcodes) {
            total += fold(barcode);
        }
        return total;
    }

    public int veryLongInstructions() {
        final StringBuilder sb = new StringBuilder();
        for (final String barcode : barcodes) {
            sb.append(barcode);
        }
        return fold(sb.toString());
    }

    int fold (final String barcode) {
        for (int i = 1; i <= barcode.length(); i++){
            final char[] instructions = new char[i];
            boolean success = true;
            for (int j = 0; j < barcode.length(); j++) {
                if (barcode.charAt(j) == '?') {continue;}
                if (0 == instructions[j % i]) {
                    instructions[j % i] = barcode.charAt(j);
                    continue;
                }
                if (barcode.charAt(j) != instructions[j % i]) {
                    success = false;
                    break;
                }
            }
            if (success) {return i;}
        }
        return barcode.length();
    }

}
