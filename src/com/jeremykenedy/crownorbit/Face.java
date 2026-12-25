package com.jeremykenedy.crownorbit;

import android.graphics.*;
import java.util.*;

final class Face {
  static Bitmap draw(Calendar time, int model, int palette, boolean mode) {
    Bitmap b = Bitmap.createBitmap(1024, 1024, Bitmap.Config.ARGB_8888);
    Canvas c = new Canvas(b);
    Paint p = new Paint(5);
    int[] tone =
        new int[][] {
              {0xff03201b, 0xff168e75, 0xfffbd393},
              {0xff030c27, 0xff3168af, 0xffcee5ff},
              {0xff653826, 0xfff8ca8f, 0xffffe1b6}
            }
            [palette];
    c.translate(512, 512);
    p.setShader(
        new SweepGradient(0, 0, new int[] {tone[0], tone[1], tone[0], tone[1], tone[0]}, null));
    c.drawPaint(p);
    p.setShader(null);
    Random rand = new Random(74);
    for (int k = 0; k < 3000; k++) {
      p.setColor(rand.nextBoolean() ? 0x1bffffff : 0x35000000);
      c.drawLine(0, 0, 0, -511, p);
      c.rotate(.12f);
    }
    p.setStyle(Paint.Style.STROKE);
    for (int i = 1; i < 390; i += 5) {
      p.setColor(0x24000000);
      c.drawCircle(0, 0, i, p);
      p.setColor(0x14ffffff);
      c.drawCircle(0, 0, i + 1, p);
    }
    p.setStyle(Paint.Style.FILL);
    p.setShader(
        new RadialGradient(
            0,
            0,
            512,
            new int[] {0x00000000, 0x27000000, 0xe0000000},
            new float[] {0, .73f, 1},
            Shader.TileMode.CLAMP));
    c.drawPaint(p);
    p.setShader(null);
    p.setStyle(Paint.Style.STROKE);
    for (int r : new int[] {382, 387, 462, 492}) {
      p.setColor(tone[2]);
      p.setAlpha(157);
      p.setStrokeWidth(2);
      c.drawCircle(0, 0, r, p);
    }
    p.setStyle(Paint.Style.FILL);
    for (int k = 0; k < 60; k++) {
      p.setColor(tone[2]);
      c.drawRect(-2, -488, 2, k % 5 == 0 ? -456 : -471, p);
      if (k % 5 == 0 && k != 15) {
        c.save();
        c.translate(0, -411);
        if (model == 0) {
          p.setTextSize(78);
          p.setTypeface(Typeface.SERIF);
          p.setTextAlign(Paint.Align.CENTER);
          c.rotate(-6 * k);
          c.drawText("" + (k == 0 ? 12 : k / 5), 0, 25, p);
        } else {
          int w = model == 1 ? 16 : 35;
          int h = model == 1 || k % 15 == 0 ? 48 : 34;
          float r = model == 1 || k % 15 == 0 ? 4 : 34;
          p.setColor(0xb9000000);
          c.drawRoundRect(-w + 2, -h + 6, w + 4, h + 7, r, r, p);
          p.setShader(
              new LinearGradient(
                  -w,
                  -h,
                  w,
                  h,
                  new int[] {Color.WHITE, tone[2], 0xff513925, tone[2], Color.WHITE},
                  null,
                  Shader.TileMode.CLAMP));
          c.drawRoundRect(-w, -h, w, h, r, r, p);
          p.setShader(null);
          p.setColor(0xffd1faf3);
          c.drawRoundRect(-w + 7, -h + 7, w - 7, h - 7, r, r, p);
        }
        c.restore();
      }
      c.rotate(6);
    }
    p.setColor(tone[2]);
    c.drawRoundRect(293, -43, 448, 43, 8, 8, p);
    p.setColor(0xff080d10);
    c.drawRect(298, -38, 443, 38, p);
    p.setColor(0xffeeeae0);
    c.drawRect(303, -33, 438, 33, p);
    p.setTypeface(Typeface.DEFAULT_BOLD);
    p.setTextSize(59);
    p.setTextAlign(Paint.Align.CENTER);
    p.setColor(0xff1a1612);
    c.drawText("" + time.get(Calendar.DAY_OF_MONTH), 371, 21, p);
    return b;
  }
}
