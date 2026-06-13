package R1;

import android.R;
import android.content.Context;
import android.graphics.Matrix;
import android.os.Build;
import android.util.LongSparseArray;
import android.util.TypedValue;
import android.view.InputDevice;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.PriorityQueue;

/* JADX INFO: renamed from: R1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0096a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Matrix f1473f = new Matrix();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.flutter.embedding.engine.renderer.j f1474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z1.g f1475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f1476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f1477d = new HashMap();
    public int e;

    public C0096a(io.flutter.embedding.engine.renderer.j jVar, boolean z3) {
        this.f1474a = jVar;
        if (z1.g.f5610j == null) {
            z1.g.f5610j = new z1.g(18);
        }
        this.f1475b = z1.g.f5610j;
        this.f1476c = z3;
    }

    public static int b(int i3) {
        if (i3 == 0) {
            return 4;
        }
        if (i3 == 1) {
            return 6;
        }
        if (i3 == 5) {
            return 4;
        }
        if (i3 == 6) {
            return 6;
        }
        if (i3 == 2) {
            return 5;
        }
        if (i3 == 7) {
            return 3;
        }
        if (i3 == 3) {
            return 0;
        }
        return i3 == 8 ? 3 : -1;
    }

    public final void a(MotionEvent motionEvent, int i3, int i4, int i5, Matrix matrix, ByteBuffer byteBuffer, Context context) {
        int i6;
        long buttonState;
        int i7;
        int i8;
        long jIncrementAndGet;
        double min;
        double max;
        MotionEvent motionEvent2;
        int i9;
        double d3;
        double d4;
        double scaledVerticalScrollFactor;
        C0096a c0096a;
        float fC;
        InputDevice.MotionRange motionRange;
        if (i4 == -1) {
            return;
        }
        int i10 = 3;
        int pointerId = (motionEvent.getPointerId(i3) << 3) | (motionEvent.getToolType(i3) & 7);
        int toolType = motionEvent.getToolType(i3);
        if (toolType == 1) {
            i10 = 0;
        } else if (toolType == 2) {
            i10 = 2;
        } else if (toolType == 3) {
            i10 = 1;
        } else if (toolType != 4) {
            i10 = 5;
        }
        float[] fArr = {motionEvent.getX(i3), motionEvent.getY(i3)};
        matrix.mapPoints(fArr);
        HashMap map = this.f1477d;
        if (i10 == 1) {
            buttonState = motionEvent.getButtonState() & 31;
            if (buttonState == 0 && motionEvent.getSource() == 8194) {
                i6 = 4;
                if (i4 == 4) {
                    map.put(Integer.valueOf(pointerId), fArr);
                }
            } else {
                i6 = 4;
            }
        } else {
            i6 = 4;
            buttonState = i10 == 2 ? (motionEvent.getButtonState() >> 4) & 15 : 0L;
        }
        boolean zContainsKey = map.containsKey(Integer.valueOf(pointerId));
        if (zContainsKey) {
            i7 = i4 == i6 ? 7 : i4 == 5 ? 8 : (i4 == 6 || i4 == 0) ? 9 : -1;
            if (i7 == -1) {
                return;
            }
        } else {
            i7 = -1;
        }
        if (this.f1476c) {
            z1.g gVar = this.f1475b;
            gVar.getClass();
            i8 = pointerId;
            jIncrementAndGet = C.f1465b.incrementAndGet();
            ((LongSparseArray) gVar.f5612g).put(jIncrementAndGet, MotionEvent.obtain(motionEvent));
            ((PriorityQueue) gVar.f5613h).add(Long.valueOf(jIncrementAndGet));
        } else {
            i8 = pointerId;
            jIncrementAndGet = 0;
        }
        int i11 = motionEvent.getActionMasked() == 8 ? 1 : 0;
        long eventTime = motionEvent.getEventTime() * 1000;
        byteBuffer.putLong(jIncrementAndGet);
        byteBuffer.putLong(eventTime);
        if (zContainsKey) {
            byteBuffer.putLong(i7);
            byteBuffer.putLong(4L);
        } else {
            byteBuffer.putLong(i4);
            byteBuffer.putLong(i10);
        }
        byteBuffer.putLong(i11);
        int i12 = i8;
        byteBuffer.putLong(i12);
        byteBuffer.putLong(0L);
        if (zContainsKey) {
            float[] fArr2 = (float[]) map.get(Integer.valueOf(i12));
            byteBuffer.putDouble(fArr2[0]);
            byteBuffer.putDouble(fArr2[1]);
        } else {
            byteBuffer.putDouble(fArr[0]);
            byteBuffer.putDouble(fArr[1]);
        }
        byteBuffer.putDouble(0.0d);
        byteBuffer.putDouble(0.0d);
        byteBuffer.putLong(buttonState);
        byteBuffer.putLong(0L);
        byteBuffer.putLong(0L);
        byteBuffer.putDouble(motionEvent.getPressure(i3));
        if (motionEvent.getDevice() == null || (motionRange = motionEvent.getDevice().getMotionRange(2)) == null) {
            min = 0.0d;
            max = 1.0d;
        } else {
            min = motionRange.getMin();
            max = motionRange.getMax();
        }
        byteBuffer.putDouble(min);
        byteBuffer.putDouble(max);
        if (i10 == 2) {
            motionEvent2 = motionEvent;
            i9 = i3;
            byteBuffer.putDouble(motionEvent2.getAxisValue(24, i9));
            byteBuffer.putDouble(0.0d);
        } else {
            motionEvent2 = motionEvent;
            i9 = i3;
            byteBuffer.putDouble(0.0d);
            byteBuffer.putDouble(0.0d);
        }
        byteBuffer.putDouble(motionEvent.getSize(i3));
        byteBuffer.putDouble(motionEvent.getToolMajor(i3));
        byteBuffer.putDouble(motionEvent.getToolMinor(i3));
        byteBuffer.putDouble(0.0d);
        byteBuffer.putDouble(0.0d);
        byteBuffer.putDouble(motionEvent2.getAxisValue(8, i9));
        if (i10 == 2) {
            byteBuffer.putDouble(motionEvent2.getAxisValue(25, i9));
        } else {
            byteBuffer.putDouble(0.0d);
        }
        byteBuffer.putLong(i5);
        if (i11 == 1) {
            if (context != null) {
                int i13 = Build.VERSION.SDK_INT;
                if (i13 >= 26) {
                    fC = ViewConfiguration.get(context).getScaledHorizontalScrollFactor();
                    c0096a = this;
                } else {
                    c0096a = this;
                    fC = c0096a.c(context);
                }
                d4 = fC;
                scaledVerticalScrollFactor = i13 >= 26 ? ViewConfiguration.get(context).getScaledVerticalScrollFactor() : c0096a.c(context);
            } else {
                d4 = 48.0d;
                scaledVerticalScrollFactor = 48.0d;
            }
            double d5 = d4 * ((double) (-motionEvent2.getAxisValue(10, i9)));
            double d6 = scaledVerticalScrollFactor * ((double) (-motionEvent2.getAxisValue(9, i9)));
            byteBuffer.putDouble(d5);
            byteBuffer.putDouble(d6);
        } else {
            byteBuffer.putDouble(0.0d);
            byteBuffer.putDouble(0.0d);
        }
        if (zContainsKey) {
            float[] fArr3 = (float[]) map.get(Integer.valueOf(i12));
            byteBuffer.putDouble(fArr[0] - fArr3[0]);
            byteBuffer.putDouble(fArr[1] - fArr3[1]);
            d3 = 0.0d;
        } else {
            d3 = 0.0d;
            byteBuffer.putDouble(0.0d);
            byteBuffer.putDouble(0.0d);
        }
        byteBuffer.putDouble(d3);
        byteBuffer.putDouble(d3);
        byteBuffer.putDouble(1.0d);
        byteBuffer.putDouble(d3);
        byteBuffer.putLong(0L);
        if (zContainsKey && i7 == 9) {
            map.remove(Integer.valueOf(i12));
        }
    }

    public final int c(Context context) {
        if (this.e == 0) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                return 48;
            }
            this.e = (int) typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.e;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0037 A[PHI: r5
      0x0037: PHI (r5v6 char) = (r5v5 char), (r5v7 char) binds: [B:17:0x002e, B:21:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(android.view.MotionEvent r16, android.graphics.Matrix r17) {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: R1.C0096a.d(android.view.MotionEvent, android.graphics.Matrix):void");
    }
}
