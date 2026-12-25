package com.jeremykenedy.crownorbit;

import java.util.Arrays;
import java.util.Random;

public final class CrownTest {
  private static void check(boolean condition) {
    if (!condition) throw new AssertionError();
  }

  public static void main(String[] args) {
    String[] values = new String[CrownOptions.SCHEMA.length];
    for (int row = 0; row < values.length; row++) values[row] = CrownOptions.SCHEMA[row][2];
    CrownOptions defaults = new CrownOptions(values, new Random(1), false);
    check(
        defaults.palette == 0
            && defaults.density == 1
            && defaults.speed == 1
            && defaults.brightness == 1);
    check(!CrownOptions.supported(null, "random"));
    check(!CrownOptions.supported("palette", null));
    check(!CrownOptions.supported("palette", "invalid"));
    check(!CrownOptions.supported("randomize_all", "random"));
    check(CrownOptions.supported("randomize_all", "true"));
    check(CrownOptions.supported("randomize_all", "false"));
    for (int row = 0; row < values.length; row++) {
      String[] spec = CrownOptions.SCHEMA[row];
      check(CrownOptions.row(spec[0]) == row);
      for (int option = 3; option < spec.length; option++) {
        values[row] = spec[option];
        check(CrownOptions.supported(spec[0], values[row]));
        CrownOptions resolved = new CrownOptions(values, new Random(1), false);
        check(resolved.speed > 0 && resolved.brightness > 0);
      }
      values[row] = null;
      CrownOptions fallback = new CrownOptions(values, new Random(1), false);
      check(fallback.speed > 0);
      values[row] = spec[2];
      check(CrownOptions.supported(spec[0], "random"));
    }
    Arrays.fill(values, "random");

    values[4] = "on";
    values[5] = CrownOptions.SCHEMA[5][4];
    CrownOptions custom = new CrownOptions(values, new Random(0), false);
    check(custom.diamonds && !custom.mode);
    values[4] = "off";
    values[5] = CrownOptions.SCHEMA[5][3];
    custom = new CrownOptions(values, new Random(0), false);
    check(!custom.diamonds && custom.mode);
    boolean slow = false, fast = false;
    for (int seed = 0; seed < 100; seed++) {
      CrownOptions opts = new CrownOptions(values, new Random(seed * 73), seed % 2 == 0);
      check(opts.palette >= 0 && opts.palette <= 2 && opts.density >= 0 && opts.density <= 2);
      slow |= opts.speed < 1;
      fast |= opts.speed > 1;
    }
    check(slow && fast);
    values[0] = "invalid";
    check(new CrownOptions(values, new Random(5), false).palette == 0);
  }
}
