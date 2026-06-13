package io.flutter.plugin.editing;

import android.text.Selection;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import java.util.ArrayList;
import p094a2.C0889o;

/* JADX INFO: renamed from: io.flutter.plugin.editing.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1470f extends SpannableStringBuilder {

    /* JADX INFO: renamed from: f */
    public int f3966f = 0;

    /* JADX INFO: renamed from: g */
    public int f3967g = 0;

    /* JADX INFO: renamed from: h */
    public final ArrayList f3968h = new ArrayList();

    /* JADX INFO: renamed from: i */
    public final ArrayList f3969i = new ArrayList();

    /* JADX INFO: renamed from: j */
    public final ArrayList f3970j = new ArrayList();

    /* JADX INFO: renamed from: k */
    public String f3971k;

    /* JADX INFO: renamed from: l */
    public String f3972l;

    /* JADX INFO: renamed from: m */
    public int f3973m;

    /* JADX INFO: renamed from: n */
    public int f3974n;

    /* JADX INFO: renamed from: o */
    public int f3975o;

    /* JADX INFO: renamed from: p */
    public int f3976p;

    /* JADX INFO: renamed from: q */
    public final C1468d f3977q;

    public C1470f(C0889o c0889o, View view) {
        this.f3977q = new C1468d(view, this);
        if (c0889o != null) {
            m3104f(c0889o);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3099a(InterfaceC1469e interfaceC1469e) {
        if (this.f3967g > 0) {
            Log.e("ListenableEditingState", "adding a listener " + interfaceC1469e.toString() + " in a listener callback");
        }
        if (this.f3966f <= 0) {
            this.f3968h.add(interfaceC1469e);
        } else {
            Log.w("ListenableEditingState", "a listener was added to EditingState while a batch edit was in progress");
            this.f3969i.add(interfaceC1469e);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3100b() {
        this.f3966f++;
        if (this.f3967g > 0) {
            Log.e("ListenableEditingState", "editing state should not be changed in a listener callback");
        }
        if (this.f3966f != 1 || this.f3968h.isEmpty()) {
            return;
        }
        this.f3972l = toString();
        this.f3973m = Selection.getSelectionStart(this);
        this.f3974n = Selection.getSelectionEnd(this);
        this.f3975o = BaseInputConnection.getComposingSpanStart(this);
        this.f3976p = BaseInputConnection.getComposingSpanEnd(this);
    }

    /* JADX INFO: renamed from: c */
    public final void m3101c() {
        int i3 = this.f3966f;
        if (i3 == 0) {
            Log.e("ListenableEditingState", "endBatchEdit called without a matching beginBatchEdit");
            return;
        }
        ArrayList arrayList = this.f3968h;
        ArrayList<InterfaceC1469e> arrayList2 = this.f3969i;
        if (i3 == 1) {
            for (InterfaceC1469e interfaceC1469e : arrayList2) {
                this.f3967g++;
                interfaceC1469e.mo3094a(true);
                this.f3967g--;
            }
            if (!arrayList.isEmpty()) {
                String.valueOf(arrayList.size());
                m3102d(!toString().equals(this.f3972l), (this.f3973m == Selection.getSelectionStart(this) && this.f3974n == Selection.getSelectionEnd(this)) ? false : true, (this.f3975o == BaseInputConnection.getComposingSpanStart(this) && this.f3976p == BaseInputConnection.getComposingSpanEnd(this)) ? false : true);
            }
        }
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        this.f3966f--;
    }

    /* JADX INFO: renamed from: d */
    public final void m3102d(boolean z3, boolean z4, boolean z5) {
        if (z3 || z4 || z5) {
            for (InterfaceC1469e interfaceC1469e : this.f3968h) {
                this.f3967g++;
                interfaceC1469e.mo3094a(z3);
                this.f3967g--;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m3103e(InterfaceC1469e interfaceC1469e) {
        if (this.f3967g > 0) {
            Log.e("ListenableEditingState", "removing a listener " + interfaceC1469e.toString() + " in a listener callback");
        }
        this.f3968h.remove(interfaceC1469e);
        if (this.f3966f > 0) {
            this.f3969i.remove(interfaceC1469e);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m3104f(C0889o c0889o) {
        int i3;
        m3100b();
        replace(0, length(), (CharSequence) c0889o.f2223a);
        int i4 = c0889o.f2224b;
        if (i4 >= 0) {
            Selection.setSelection(this, i4, c0889o.f2225c);
        } else {
            Selection.removeSelection(this);
        }
        int i5 = c0889o.f2226d;
        if (i5 < 0 || i5 >= (i3 = c0889o.f2227e)) {
            BaseInputConnection.removeComposingSpans(this);
        } else {
            this.f3977q.setComposingRegion(i5, i3);
        }
        this.f3970j.clear();
        m3101c();
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void setSpan(Object obj, int i3, int i4, int i5) {
        super.setSpan(obj, i3, i4, i5);
        ArrayList arrayList = this.f3970j;
        String string = toString();
        int selectionStart = Selection.getSelectionStart(this);
        int selectionEnd = Selection.getSelectionEnd(this);
        int composingSpanStart = BaseInputConnection.getComposingSpanStart(this);
        int composingSpanEnd = BaseInputConnection.getComposingSpanEnd(this);
        C1472h c1472h = new C1472h();
        c1472h.f3986e = selectionStart;
        c1472h.f3987f = selectionEnd;
        c1472h.f3988g = composingSpanStart;
        c1472h.f3989h = composingSpanEnd;
        c1472h.f3982a = string;
        c1472h.f3983b = "";
        c1472h.f3984c = -1;
        c1472h.f3985d = -1;
        arrayList.add(c1472h);
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public final String toString() {
        String str = this.f3971k;
        if (str != null) {
            return str;
        }
        String string = super.toString();
        this.f3971k = string;
        return string;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i3, int i4, CharSequence charSequence, int i5, int i6) {
        if (this.f3967g > 0) {
            Log.e("ListenableEditingState", "editing state should not be changed in a listener callback");
        }
        String string = toString();
        int i7 = i4 - i3;
        boolean z3 = i7 != i6 - i5;
        for (int i8 = 0; i8 < i7 && !z3; i8++) {
            z3 |= charAt(i3 + i8) != charSequence.charAt(i5 + i8);
        }
        if (z3) {
            this.f3971k = null;
        }
        int selectionStart = Selection.getSelectionStart(this);
        int selectionEnd = Selection.getSelectionEnd(this);
        int composingSpanStart = BaseInputConnection.getComposingSpanStart(this);
        int composingSpanEnd = BaseInputConnection.getComposingSpanEnd(this);
        SpannableStringBuilder spannableStringBuilderReplace = super.replace(i3, i4, charSequence, i5, i6);
        ArrayList arrayList = this.f3970j;
        int selectionStart2 = Selection.getSelectionStart(this);
        int selectionEnd2 = Selection.getSelectionEnd(this);
        int composingSpanStart2 = BaseInputConnection.getComposingSpanStart(this);
        int composingSpanEnd2 = BaseInputConnection.getComposingSpanEnd(this);
        C1472h c1472h = new C1472h();
        c1472h.f3986e = selectionStart2;
        c1472h.f3987f = selectionEnd2;
        c1472h.f3988g = composingSpanStart2;
        c1472h.f3989h = composingSpanEnd2;
        String string2 = charSequence.toString();
        c1472h.f3982a = string;
        c1472h.f3983b = string2;
        c1472h.f3984c = i3;
        c1472h.f3985d = i4;
        arrayList.add(c1472h);
        if (this.f3966f > 0) {
            return spannableStringBuilderReplace;
        }
        m3102d(z3, (Selection.getSelectionStart(this) == selectionStart && Selection.getSelectionEnd(this) == selectionEnd) ? false : true, (BaseInputConnection.getComposingSpanStart(this) == composingSpanStart && BaseInputConnection.getComposingSpanEnd(this) == composingSpanEnd) ? false : true);
        return spannableStringBuilderReplace;
    }
}
