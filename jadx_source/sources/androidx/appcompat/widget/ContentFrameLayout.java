package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import k.InterfaceC0476v;

/* JADX INFO: loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TypedValue f2208f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TypedValue f2209g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TypedValue f2210h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TypedValue f2211i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public TypedValue f2212j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public TypedValue f2213k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Rect f2214l;

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f2214l = new Rect();
    }

    public final void a(Rect rect) {
        fitSystemWindows(rect);
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f2212j == null) {
            this.f2212j = new TypedValue();
        }
        return this.f2212j;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f2213k == null) {
            this.f2213k = new TypedValue();
        }
        return this.f2213k;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f2210h == null) {
            this.f2210h = new TypedValue();
        }
        return this.f2210h;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f2211i == null) {
            this.f2211i = new TypedValue();
        }
        return this.f2211i;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f2208f == null) {
            this.f2208f = new TypedValue();
        }
        return this.f2208f;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f2209g == null) {
            this.f2209g = new TypedValue();
        }
        return this.f2209g;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00de  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r17, int r18) {
        /*
            Method dump skipped, instruction units count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ContentFrameLayout.onMeasure(int, int):void");
    }

    public void setAttachListener(InterfaceC0476v interfaceC0476v) {
    }
}
