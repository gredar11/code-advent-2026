package advent.solutions.day04;

import advent.solutions.Solution;
import advent.utils.Parsing;
import com.google.common.collect.Lists;
import com.google.common.primitives.Chars;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;

@Service
public class Day04 implements Solution {
    private static boolean isValidInstruction(String barcode, char[] instruction) {
        var idx = 0;
        while (idx < barcode.length()) {
            for (int i = 0; i < instruction.length && idx < barcode.length(); i++, idx++) {
                var ch = instruction[i];
                if (ch == '?') {
                    ch = barcode.charAt(idx);
                    instruction[i] = ch;
                }
                if (barcode.charAt(idx) == '?') {
                    continue;
                }
                if (ch != barcode.charAt(idx)) {
                    return false;
                }
            }
        }
        return true;
    }

    private static int calculateMinimalInstruction(String barcode) {
        var len = barcode.length();
        if (len == 0) {
            return 0;
        }
        var uniqueChars = new HashSet<Character>();
        for (var ch : barcode.toCharArray()) {
            if (ch == '?') {
                continue;
            }
            uniqueChars.add(ch);
        }
        if (uniqueChars.isEmpty()) {
            return 1;
        }
        var uniqueInstructions = List.copyOf(uniqueChars);
        for (int i = uniqueChars.size(); i <= len; i++) {
            var cartesianProduct = Lists.cartesianProduct(Collections.nCopies(i, uniqueInstructions));
            for (var instr : cartesianProduct) {
                if (isValidInstruction(barcode, Chars.toArray(instr))) {
                    return instr.size();
                }
            }
        }
        return 0;
    }

    @Override
    public int day() {
        return 4;
    }

    @Override
    public Object part1(String input) {
        var barcodeLines = Parsing.lines(input);
        var count = 0;
        for (var line : barcodeLines) {
            count += calculateMinimalInstruction(line);
        }
        return count;
    }

    @Override
    public Object part2(String input) {
        var barcode = String.join("", Parsing.lines(input));
        for (int i = 1; i < barcode.length(); i++) {
            var substr = barcode.substring(0, i).toCharArray();
            if (isValidInstruction(barcode, substr)) {
                return substr.length;
            }
        }
        throw new IllegalArgumentException("can't to choose instruction");
    }


}
