package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import p128k.InterfaceC1699v;

/* JADX INFO: loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: f */
    public TypedValue f2315f;

    /* JADX INFO: renamed from: g */
    public TypedValue f2316g;

    /* JADX INFO: renamed from: h */
    public TypedValue f2317h;

    /* JADX INFO: renamed from: i */
    public TypedValue f2318i;

    /* JADX INFO: renamed from: j */
    public TypedValue f2319j;

    /* JADX INFO: renamed from: k */
    public TypedValue f2320k;

    /* JADX INFO: renamed from: l */
    public final Rect f2321l;

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f2321l = new Rect();
    }

    /* JADX INFO: renamed from: a */
    public final void m1739a(Rect rect) {
        fitSystemWindows(rect);
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f2319j == null) {
            this.f2319j = new TypedValue();
        }
        return this.f2319j;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f2320k == null) {
            this.f2320k = new TypedValue();
        }
        return this.f2320k;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f2317h == null) {
            this.f2317h = new TypedValue();
        }
        return this.f2317h;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f2318i == null) {
            this.f2318i = new TypedValue();
        }
        return this.f2318i;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f2315f == null) {
            this.f2315f = new TypedValue();
        }
        return this.f2315f;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f2316g == null) {
            this.f2316g = new TypedValue();
        }
        return this.f2316g;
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

    public void setAttachListener(InterfaceC1699v interfaceC1699v) {
    }
}
