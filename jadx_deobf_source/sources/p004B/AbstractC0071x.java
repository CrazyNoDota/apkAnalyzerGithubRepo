package p004B;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.contentcapture.ContentCaptureSession;
import java.util.List;
import p016E.AbstractC0149a;

/* JADX INFO: renamed from: B.x */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0071x {
    /* JADX INFO: renamed from: a */
    public static View.AccessibilityDelegate m282a(View view) {
        return view.getAccessibilityDelegate();
    }

    /* JADX INFO: renamed from: b */
    public static ContentCaptureSession m283b(View view) {
        return view.getContentCaptureSession();
    }

    /* JADX INFO: renamed from: c */
    public static List<Rect> m284c(View view) {
        return view.getSystemGestureExclusionRects();
    }

    /* JADX INFO: renamed from: d */
    public static void m285d(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i3, int i4) {
        view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i3, i4);
    }

    /* JADX INFO: renamed from: e */
    public static void m286e(View view, AbstractC0149a abstractC0149a) {
        view.setContentCaptureSession(null);
    }

    /* JADX INFO: renamed from: f */
    public static void m287f(View view, List<Rect> list) {
        view.setSystemGestureExclusionRects(list);
    }
}
