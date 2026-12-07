package king.greg.aoc2026;

import com.microsoft.z3.*;

import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day07 {

    private final Map<String, List<String>> locationInstructions;
    private final List<String> lines;
    private final Map<String, Point> locations = new HashMap<>();

    public Day07(final List<String> lines) {
        this.lines = lines;
        locationInstructions = new HashMap<>();
        for (final var line: lines){
            final var parts = line.split(" is ");
            locationInstructions.merge(parts[0], new ArrayList<>(List.of(parts[1])), (oldList, newList) -> {
                oldList.addAll(newList);
                return oldList;
            });
        }
    }

    public String findLocation(final String location) {
        final var coordinates = find(location);
        return coordinates.x + "," + coordinates.y;
    }

    public String findLocationZ3(final String location) {
        try(final Context ctx = new Context()) {
            final RealExpr two = ctx.mkReal(2);
            final Solver solver = ctx.mkSolver();
            final Map<String, RealExpr> vars = new HashMap<>();
            for (final var line : lines) {
                final List<ArithExpr<?>> sumTerms_x = new ArrayList<>();
                final List<ArithExpr<?>> sumTerms_y = new ArrayList<>();
                Point point;
                final var parts = line.split(" ");
                final var variableA = parts[0];
                final RealExpr variableA_x = vars.computeIfAbsent(variableA + "_x", ctx::mkRealConst);
                final RealExpr variableA_y = vars.computeIfAbsent(variableA + "_y", ctx::mkRealConst);
                if ("at".equals(parts[2])) {
                    sumTerms_x.add(variableA_x);
                    sumTerms_y.add(variableA_y);
                    point = point(parts[3]);
                } else if ("from".equals(parts[3])) {
                    sumTerms_x.add(variableA_x);
                    sumTerms_y.add(variableA_y);
                    final var variableB = parts[4];
                    final RealExpr variableB_x = vars.computeIfAbsent(variableB + "_x", ctx::mkRealConst);
                    final RealExpr variableB_y = vars.computeIfAbsent(variableB + "_y", ctx::mkRealConst);
                    sumTerms_x.add(ctx.mkUnaryMinus(variableB_x));
                    sumTerms_y.add(ctx.mkUnaryMinus(variableB_y));
                    point = point(parts[2]);
                } else if ("between".equals(parts[2])) {
                    sumTerms_x.add(ctx.mkMul(variableA_x, two));
                    sumTerms_y.add(ctx.mkMul(variableA_y, two));
                    final var variableB = parts[3];
                    final RealExpr variableB_x = vars.computeIfAbsent(variableB + "_x", ctx::mkRealConst);
                    final RealExpr variableB_y = vars.computeIfAbsent(variableB + "_y", ctx::mkRealConst);
                    sumTerms_x.add(ctx.mkUnaryMinus(variableB_x));
                    sumTerms_y.add(ctx.mkUnaryMinus(variableB_y));
                    final var variableC = parts[5];
                    final RealExpr variableC_x = vars.computeIfAbsent(variableC + "_x", ctx::mkRealConst);
                    final RealExpr variableC_y = vars.computeIfAbsent(variableC + "_y", ctx::mkRealConst);
                    sumTerms_x.add(ctx.mkUnaryMinus(variableC_x));
                    sumTerms_y.add(ctx.mkUnaryMinus(variableC_y));
                    point = new Point(0, 0);
                } else {
                    throw new RuntimeException("Unknown instruction");
                }
                final var lhs_x = ctx.mkAdd(sumTerms_x.toArray(new ArithExpr[0]));
                final var lhs_y = ctx.mkAdd(sumTerms_y.toArray(new ArithExpr[0]));
                final var rhs_x = ctx.mkReal(point.x);
                final var rhs_y = ctx.mkReal(point.y);
                solver.add(ctx.mkEq(lhs_x, rhs_x));
                solver.add(ctx.mkEq(lhs_y, rhs_y));
            }
            solver.check();
            final Model model = solver.getModel();
            final var solution_x = model.evaluate(vars.get(location + "_x"), true);
            final var solution_y = model.evaluate(vars.get(location + "_y"), true);
            return solution_x + "," + solution_y;
        }
    }

    private Point find(final String location) {

        if (locations.containsKey(location)) {
            return locations.get(location);
        }
        final var instructions = locationInstructions.get(location);
        for (final var instruction : instructions) {
            try {
                final Point point;
                final var parts = instruction.split(" ");
                if ("at".equals(parts[0])) {
                    point = point(parts[1]);
                } else if ("from".equals(parts[1])) {
                    final var transform = point(parts[0]);
                    final var pointA = find(parts[2]);
                    point = new Point(pointA.x + transform.x, pointA.y + transform.y);
                } else if ("between".equals(parts[0])) {
                    final var pointA = find(parts[1]);
                    final var pointB = find(parts[3]);
                    point = new Point(pointB.x + ((pointA.x - pointB.x) / 2), pointB.y + ((pointA.y - pointB.y) / 2));
                } else {
                    throw new RuntimeException("Unknown instruction");
                }
                locations.put(location, point);
                return point;
            } catch (final RuntimeException rte) {
                System.out.println("Unable to locate " + location + " with instruction " + instruction);
            }
        }
        throw new RuntimeException("Unable to locate " + location);
    }

    private Point point(final String coordinate) {
        final var parts = coordinate.split(",");
        return new Point(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]));
    }
}
