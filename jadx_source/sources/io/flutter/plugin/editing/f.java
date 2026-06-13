package io.flutter.plugin.editing;

import a2.C0136o;
import android.text.Selection;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class f extends SpannableStringBuilder {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3791f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3792g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f3793h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f3794i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f3795j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f3796k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f3797l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3798m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3799n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f3800o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3801p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final d f3802q;

    public f(C0136o c0136o, View view) {
        this.f3802q = new d(view, this);
        if (c0136o != null) {
            f(c0136o);
        }
    }

    public final void a(e eVar) {
        if (this.f3792g > 0) {
            Log.e("ListenableEditingState", "adding a listener " + eVar.toString() + " in a listener callback");
        }
        if (this.f3791f <= 0) {
            this.f3793h.add(eVar);
        } else {
            Log.w("ListenableEditingState", "a listener was added to EditingState while a batch edit was in progress");
            this.f3794i.add(eVar);
        }
    }

    public final void b() {
        this.f3791f++;
        if (this.f3792g > 0) {
            Log.e("ListenableEditingState", "editing state should not be changed in a listener callback");
        }
        if (this.f3791f != 1 || this.f3793h.isEmpty()) {
            return;
        }
        this.f3797l = toString();
        this.f3798m = Selection.getSelectionStart(this);
        this.f3799n = Selection.getSelectionEnd(this);
        this.f3800o = BaseInputConnection.getComposingSpanStart(this);
        this.f3801p = BaseInputConnection.getComposingSpanEnd(this);
    }

    public final void c() {
        int i3 = this.f3791f;
        if (i3 == 0) {
            Log.e("ListenableEditingState", "endBatchEdit called without a matching beginBatchEdit");
            return;
        }
        ArrayList arrayList = this.f3793h;
        ArrayList<e> arrayList2 = this.f3794i;
        if (i3 == 1) {
            for (e eVar : arrayList2) {
                this.f3792g++;
                eVar.a(true);
                this.f3792g--;
            }
            if (!arrayList.isEmpty()) {
                String.valueOf(arrayList.size());
                d(!toString().equals(this.f3797l), (this.f3798m == Selection.getSelectionStart(this) && this.f3799n == Selection.getSelectionEnd(this)) ? false : true, (this.f3800o == BaseInputConnection.getComposingSpanStart(this) && this.f3801p == BaseInputConnection.getComposingSpanEnd(this)) ? false : true);
            }
        }
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        this.f3791f--;
    }

    public final void d(boolean z3, boolean z4, boolean z5) {
        if (z3 || z4 || z5) {
            for (e eVar : this.f3793h) {
                this.f3792g++;
                eVar.a(z3);
                this.f3792g--;
            }
        }
    }

    public final void e(e eVar) {
        if (this.f3792g > 0) {
            Log.e("ListenableEditingState", "removing a listener " + eVar.toString() + " in a listener callback");
        }
        this.f3793h.remove(eVar);
        if (this.f3791f > 0) {
            this.f3794i.remove(eVar);
        }
    }

    public final void f(C0136o c0136o) {
        int i3;
        b();
        replace(0, length(), (CharSequence) c0136o.f2119a);
        int i4 = c0136o.f2120b;
        if (i4 >= 0) {
            Selection.setSelection(this, i4, c0136o.f2121c);
        } else {
            Selection.removeSelection(this);
        }
        int i5 = c0136o.f2122d;
        if (i5 < 0 || i5 >= (i3 = c0136o.e)) {
            BaseInputConnection.removeComposingSpans(this);
        } else {
            this.f3802q.setComposingRegion(i5, i3);
        }
        this.f3795j.clear();
        c();
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void setSpan(Object obj, int i3, int i4, int i5) {
        super.setSpan(obj, i3, i4, i5);
        ArrayList arrayList = this.f3795j;
        String string = toString();
        int selectionStart = Selection.getSelectionStart(this);
        int selectionEnd = Selection.getSelectionEnd(this);
        int composingSpanStart = BaseInputConnection.getComposingSpanStart(this);
        int composingSpanEnd = BaseInputConnection.getComposingSpanEnd(this);
        h hVar = new h();
        hVar.e = selectionStart;
        hVar.f3811f = selectionEnd;
        hVar.f3812g = composingSpanStart;
        hVar.f3813h = composingSpanEnd;
        hVar.f3807a = string;
        hVar.f3808b = "";
        hVar.f3809c = -1;
        hVar.f3810d = -1;
        arrayList.add(hVar);
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public final String toString() {
        String str = this.f3796k;
        if (str != null) {
            return str;
        }
        String string = super.toString();
        this.f3796k = string;
        return string;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i3, int i4, CharSequence charSequence, int i5, int i6) {
        if (this.f3792g > 0) {
            Log.e("ListenableEditingState", "editing state should not be changed in a listener callback");
        }
        String string = toString();
        int i7 = i4 - i3;
        boolean z3 = i7 != i6 - i5;
        for (int i8 = 0; i8 < i7 && !z3; i8++) {
            z3 |= charAt(i3 + i8) != charSequence.charAt(i5 + i8);
        }
        if (z3) {
            this.f3796k = null;
        }
        int selectionStart = Selection.getSelectionStart(this);
        int selectionEnd = Selection.getSelectionEnd(this);
        int composingSpanStart = BaseInputConnection.getComposingSpanStart(this);
        int composingSpanEnd = BaseInputConnection.getComposingSpanEnd(this);
        SpannableStringBuilder spannableStringBuilderReplace = super.replace(i3, i4, charSequence, i5, i6);
        ArrayList arrayList = this.f3795j;
        int selectionStart2 = Selection.getSelectionStart(this);
        int selectionEnd2 = Selection.getSelectionEnd(this);
        int composingSpanStart2 = BaseInputConnection.getComposingSpanStart(this);
        int composingSpanEnd2 = BaseInputConnection.getComposingSpanEnd(this);
        h hVar = new h();
        hVar.e = selectionStart2;
        hVar.f3811f = selectionEnd2;
        hVar.f3812g = composingSpanStart2;
        hVar.f3813h = composingSpanEnd2;
        String string2 = charSequence.toString();
        hVar.f3807a = string;
        hVar.f3808b = string2;
        hVar.f3809c = i3;
        hVar.f3810d = i4;
        arrayList.add(hVar);
        if (this.f3791f > 0) {
            return spannableStringBuilderReplace;
        }
        d(z3, (Selection.getSelectionStart(this) == selectionStart && Selection.getSelectionEnd(this) == selectionEnd) ? false : true, (BaseInputConnection.getComposingSpanStart(this) == composingSpanStart && BaseInputConnection.getComposingSpanEnd(this) == composingSpanEnd) ? false : true);
        return spannableStringBuilderReplace;
    }
}
