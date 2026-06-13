package androidx.appcompat.widget;

import B.B;
import C0.d;
import a.AbstractC0119a;
import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import f.AbstractC0318a;
import i.InterfaceC0356a;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import k.AbstractC0468m;
import k.D;
import k.E;
import k.Q;
import k.S;
import k.T;
import k.U;
import k.V;
import k.W;
import k.X;
import k.Y;
import k.Z;
import k.a0;
import k.b0;
import k.c0;
import k.f0;
import kz.oigroup.sapar.R;

/* JADX INFO: loaded from: classes.dex */
public class SearchView extends D implements InterfaceC0356a {
    public static final X l0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final ImageView f2215A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final ImageView f2216B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final View f2217C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public c0 f2218D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final Rect f2219E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final Rect f2220F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final int[] f2221G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final int[] f2222H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final ImageView f2223I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final Drawable f2224J;
    public final int K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final int f2225L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final Intent f2226M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public final Intent f2227N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final CharSequence f2228O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public View.OnFocusChangeListener f2229P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public View.OnClickListener f2230Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public boolean f2231R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public boolean f2232S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public H.c f2233T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f2234U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public CharSequence f2235V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f2236W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f2237a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f2238b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f2239c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public CharSequence f2240d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f2241e0;
    public int f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public SearchableInfo f2242g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public Bundle f2243h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final S f2244i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final S f2245j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final WeakHashMap f2246k0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final SearchAutoComplete f2247u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final View f2248v;
    public final View w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final View f2249x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ImageView f2250y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ImageView f2251z;

    public static class SearchAutoComplete extends AbstractC0468m {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f2252i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public SearchView f2253j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f2254k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final c f2255l;

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2255l = new c(this);
            this.f2252i = getThreshold();
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i3 = configuration.screenWidthDp;
            int i4 = configuration.screenHeightDp;
            if (i3 >= 960 && i4 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i3 < 600) {
                return (i3 < 640 || i4 < 480) ? 160 : 192;
            }
            return 192;
        }

        @Override // android.widget.AutoCompleteTextView
        public final boolean enoughToFilter() {
            return this.f2252i <= 0 || super.enoughToFilter();
        }

        @Override // k.AbstractC0468m, android.widget.TextView, android.view.View
        public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f2254k) {
                c cVar = this.f2255l;
                removeCallbacks(cVar);
                post(cVar);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.view.View
        public final void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onFocusChanged(boolean z3, int i3, Rect rect) {
            super.onFocusChanged(z3, i3, rect);
            SearchView searchView = this.f2253j;
            searchView.u(searchView.f2232S);
            searchView.post(searchView.f2244i0);
            if (searchView.f2247u.hasFocus()) {
                searchView.j();
            }
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final boolean onKeyPreIme(int i3, KeyEvent keyEvent) {
            if (i3 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f2253j.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i3, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onWindowFocusChanged(boolean z3) {
            Method method;
            super.onWindowFocusChanged(z3);
            if (z3 && this.f2253j.hasFocus() && getVisibility() == 0) {
                this.f2254k = true;
                Context context = getContext();
                X x2 = SearchView.l0;
                if (context.getResources().getConfiguration().orientation != 2 || (method = SearchView.l0.f4339c) == null) {
                    return;
                }
                try {
                    method.invoke(this, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public final void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        public final void replaceText(CharSequence charSequence) {
        }

        public void setImeVisibility(boolean z3) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            c cVar = this.f2255l;
            if (!z3) {
                this.f2254k = false;
                removeCallbacks(cVar);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f2254k = true;
                    return;
                }
                this.f2254k = false;
                removeCallbacks(cVar);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        public void setSearchView(SearchView searchView) {
            this.f2253j = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i3) {
            super.setThreshold(i3);
            this.f2252i = i3;
        }
    }

    static {
        X x2 = new X();
        try {
            Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", null);
            x2.f4337a = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException unused) {
        }
        try {
            Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", null);
            x2.f4338b = declaredMethod2;
            declaredMethod2.setAccessible(true);
        } catch (NoSuchMethodException unused2) {
        }
        try {
            Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
            x2.f4339c = method;
            method.setAccessible(true);
        } catch (NoSuchMethodException unused3) {
        }
        l0 = x2;
    }

    public SearchView(Context context) {
        this(context, null);
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_width);
    }

    private void setQuery(CharSequence charSequence) {
        SearchAutoComplete searchAutoComplete = this.f2247u;
        searchAutoComplete.setText(charSequence);
        searchAutoComplete.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void clearFocus() {
        this.f2237a0 = true;
        super.clearFocus();
        SearchAutoComplete searchAutoComplete = this.f2247u;
        searchAutoComplete.clearFocus();
        searchAutoComplete.setImeVisibility(false);
        this.f2237a0 = false;
    }

    public int getImeOptions() {
        return this.f2247u.getImeOptions();
    }

    public int getInputType() {
        return this.f2247u.getInputType();
    }

    public int getMaxWidth() {
        return this.f2238b0;
    }

    public CharSequence getQuery() {
        return this.f2247u.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f2235V;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f2242g0;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.f2228O : getContext().getText(this.f2242g0.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.f2225L;
    }

    public int getSuggestionRowLayout() {
        return this.K;
    }

    public H.c getSuggestionsAdapter() {
        return this.f2233T;
    }

    public final Intent h(String str, Uri uri, String str2, String str3) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f2240d0);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f2243h0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        intent.setComponent(this.f2242g0.getSearchActivity());
        return intent;
    }

    public final Intent i(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1073741824);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f2243h0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    public final void j() {
        int i3 = Build.VERSION.SDK_INT;
        SearchAutoComplete searchAutoComplete = this.f2247u;
        if (i3 >= 29) {
            searchAutoComplete.refreshAutoCompleteResults();
            return;
        }
        X x2 = l0;
        Method method = x2.f4337a;
        if (method != null) {
            try {
                method.invoke(searchAutoComplete, null);
            } catch (Exception unused) {
            }
        }
        Method method2 = x2.f4338b;
        if (method2 != null) {
            try {
                method2.invoke(searchAutoComplete, null);
            } catch (Exception unused2) {
            }
        }
    }

    public final void k() {
        SearchAutoComplete searchAutoComplete = this.f2247u;
        if (!TextUtils.isEmpty(searchAutoComplete.getText())) {
            searchAutoComplete.setText("");
            searchAutoComplete.requestFocus();
            searchAutoComplete.setImeVisibility(true);
        } else if (this.f2231R) {
            clearFocus();
            u(true);
        }
    }

    public final void l(int i3) {
        int position;
        String strH;
        Cursor cursor = this.f2233T.f450h;
        if (cursor != null && cursor.moveToPosition(i3)) {
            Intent intentH = null;
            try {
                int i4 = f0.f4356D;
                String strH2 = f0.h(cursor, cursor.getColumnIndex("suggest_intent_action"));
                if (strH2 == null) {
                    strH2 = this.f2242g0.getSuggestIntentAction();
                }
                if (strH2 == null) {
                    strH2 = "android.intent.action.SEARCH";
                }
                String strH3 = f0.h(cursor, cursor.getColumnIndex("suggest_intent_data"));
                if (strH3 == null) {
                    strH3 = this.f2242g0.getSuggestIntentData();
                }
                if (strH3 != null && (strH = f0.h(cursor, cursor.getColumnIndex("suggest_intent_data_id"))) != null) {
                    strH3 = strH3 + "/" + Uri.encode(strH);
                }
                intentH = h(strH2, strH3 == null ? null : Uri.parse(strH3), f0.h(cursor, cursor.getColumnIndex("suggest_intent_extra_data")), f0.h(cursor, cursor.getColumnIndex("suggest_intent_query")));
            } catch (RuntimeException e) {
                try {
                    position = cursor.getPosition();
                } catch (RuntimeException unused) {
                    position = -1;
                }
                Log.w("SearchView", "Search suggestions cursor at row " + position + " returned exception.", e);
            }
            if (intentH != null) {
                try {
                    getContext().startActivity(intentH);
                } catch (RuntimeException e3) {
                    Log.e("SearchView", "Failed launch activity: " + intentH, e3);
                }
            }
        }
        SearchAutoComplete searchAutoComplete = this.f2247u;
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    public final void m(int i3) {
        Editable text = this.f2247u.getText();
        Cursor cursor = this.f2233T.f450h;
        if (cursor == null) {
            return;
        }
        if (!cursor.moveToPosition(i3)) {
            setQuery(text);
            return;
        }
        String strC = this.f2233T.c(cursor);
        if (strC != null) {
            setQuery(strC);
        } else {
            setQuery(text);
        }
    }

    public final void n(CharSequence charSequence) {
        setQuery(charSequence);
    }

    public final void o() {
        SearchAutoComplete searchAutoComplete = this.f2247u;
        Editable text = searchAutoComplete.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        if (this.f2242g0 != null) {
            getContext().startActivity(h("android.intent.action.SEARCH", null, null, text.toString()));
        }
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.f2244i0);
        post(this.f2245j0);
        super.onDetachedFromWindow();
    }

    @Override // k.D, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        super.onLayout(z3, i3, i4, i5, i6);
        if (z3) {
            int[] iArr = this.f2221G;
            SearchAutoComplete searchAutoComplete = this.f2247u;
            searchAutoComplete.getLocationInWindow(iArr);
            int[] iArr2 = this.f2222H;
            getLocationInWindow(iArr2);
            int i7 = iArr[1] - iArr2[1];
            int i8 = iArr[0] - iArr2[0];
            int width = searchAutoComplete.getWidth() + i8;
            int height = searchAutoComplete.getHeight() + i7;
            Rect rect = this.f2219E;
            rect.set(i8, i7, width, height);
            int i9 = rect.left;
            int i10 = rect.right;
            int i11 = i6 - i4;
            Rect rect2 = this.f2220F;
            rect2.set(i9, 0, i10, i11);
            c0 c0Var = this.f2218D;
            if (c0Var == null) {
                c0 c0Var2 = new c0(rect2, rect, searchAutoComplete);
                this.f2218D = c0Var2;
                setTouchDelegate(c0Var2);
            } else {
                c0Var.f4346b.set(rect2);
                Rect rect3 = c0Var.f4348d;
                rect3.set(rect2);
                int i12 = -c0Var.e;
                rect3.inset(i12, i12);
                c0Var.f4347c.set(rect);
            }
        }
    }

    @Override // k.D, android.view.View
    public final void onMeasure(int i3, int i4) {
        int i5;
        if (this.f2232S) {
            super.onMeasure(i3, i4);
            return;
        }
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        if (mode == Integer.MIN_VALUE) {
            int i6 = this.f2238b0;
            size = i6 > 0 ? Math.min(i6, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.f2238b0;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i5 = this.f2238b0) > 0) {
            size = Math.min(i5, size);
        }
        int mode2 = View.MeasureSpec.getMode(i4);
        int size2 = View.MeasureSpec.getSize(i4);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof b0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        b0 b0Var = (b0) parcelable;
        super.onRestoreInstanceState(b0Var.f479a);
        u(b0Var.f4342c);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        b0 b0Var = new b0(super.onSaveInstanceState());
        b0Var.f4342c = this.f2232S;
        return b0Var;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z3) {
        super.onWindowFocusChanged(z3);
        post(this.f2244i0);
    }

    public final void p() {
        boolean zIsEmpty = TextUtils.isEmpty(this.f2247u.getText());
        int i3 = (!zIsEmpty || (this.f2231R && !this.f2241e0)) ? 0 : 8;
        ImageView imageView = this.f2215A;
        imageView.setVisibility(i3);
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            drawable.setState(!zIsEmpty ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    public final void q() {
        int[] iArr = this.f2247u.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.w.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f2249x.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void r() {
        CharSequence queryHint = getQueryHint();
        CharSequence charSequence = queryHint;
        if (queryHint == null) {
            charSequence = "";
        }
        boolean z3 = this.f2231R;
        SearchAutoComplete searchAutoComplete = this.f2247u;
        CharSequence charSequence2 = charSequence;
        if (z3) {
            Drawable drawable = this.f2224J;
            charSequence2 = charSequence;
            if (drawable != null) {
                int textSize = (int) (((double) searchAutoComplete.getTextSize()) * 1.25d);
                drawable.setBounds(0, 0, textSize, textSize);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
                spannableStringBuilder.setSpan(new ImageSpan(drawable), 1, 2, 33);
                spannableStringBuilder.append(charSequence);
                charSequence2 = spannableStringBuilder;
            }
        }
        searchAutoComplete.setHint(charSequence2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i3, Rect rect) {
        if (this.f2237a0 || !isFocusable()) {
            return false;
        }
        if (this.f2232S) {
            return super.requestFocus(i3, rect);
        }
        boolean zRequestFocus = this.f2247u.requestFocus(i3, rect);
        if (zRequestFocus) {
            u(false);
        }
        return zRequestFocus;
    }

    public final void s() {
        this.f2249x.setVisibility(((this.f2234U || this.f2239c0) && !this.f2232S && (this.f2251z.getVisibility() == 0 || this.f2216B.getVisibility() == 0)) ? 0 : 8);
    }

    public void setAppSearchData(Bundle bundle) {
        this.f2243h0 = bundle;
    }

    public void setIconified(boolean z3) {
        if (z3) {
            k();
            return;
        }
        u(false);
        SearchAutoComplete searchAutoComplete = this.f2247u;
        searchAutoComplete.requestFocus();
        searchAutoComplete.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f2230Q;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public void setIconifiedByDefault(boolean z3) {
        if (this.f2231R == z3) {
            return;
        }
        this.f2231R = z3;
        u(z3);
        r();
    }

    public void setImeOptions(int i3) {
        this.f2247u.setImeOptions(i3);
    }

    public void setInputType(int i3) {
        this.f2247u.setInputType(i3);
    }

    public void setMaxWidth(int i3) {
        this.f2238b0 = i3;
        requestLayout();
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f2229P = onFocusChangeListener;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f2230Q = onClickListener;
    }

    public void setQueryHint(CharSequence charSequence) {
        this.f2235V = charSequence;
        r();
    }

    public void setQueryRefinementEnabled(boolean z3) {
        this.f2236W = z3;
        H.c cVar = this.f2233T;
        if (cVar instanceof f0) {
            ((f0) cVar).f4368v = z3 ? 2 : 1;
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.f2242g0 = searchableInfo;
        Intent intent = null;
        SearchAutoComplete searchAutoComplete = this.f2247u;
        if (searchableInfo != null) {
            searchAutoComplete.setThreshold(searchableInfo.getSuggestThreshold());
            searchAutoComplete.setImeOptions(this.f2242g0.getImeOptions());
            int inputType = this.f2242g0.getInputType();
            if ((inputType & 15) == 1) {
                inputType &= -65537;
                if (this.f2242g0.getSuggestAuthority() != null) {
                    inputType |= 589824;
                }
            }
            searchAutoComplete.setInputType(inputType);
            H.c cVar = this.f2233T;
            if (cVar != null) {
                cVar.b(null);
            }
            if (this.f2242g0.getSuggestAuthority() != null) {
                f0 f0Var = new f0(getContext(), this, this.f2242g0, this.f2246k0);
                this.f2233T = f0Var;
                searchAutoComplete.setAdapter(f0Var);
                ((f0) this.f2233T).f4368v = this.f2236W ? 2 : 1;
            }
            r();
        }
        SearchableInfo searchableInfo2 = this.f2242g0;
        boolean z3 = false;
        if (searchableInfo2 != null && searchableInfo2.getVoiceSearchEnabled()) {
            if (this.f2242g0.getVoiceSearchLaunchWebSearch()) {
                intent = this.f2226M;
            } else if (this.f2242g0.getVoiceSearchLaunchRecognizer()) {
                intent = this.f2227N;
            }
            if (intent != null) {
                z3 = getContext().getPackageManager().resolveActivity(intent, 65536) != null;
            }
        }
        this.f2239c0 = z3;
        if (z3) {
            searchAutoComplete.setPrivateImeOptions("nm");
        }
        u(this.f2232S);
    }

    public void setSubmitButtonEnabled(boolean z3) {
        this.f2234U = z3;
        u(this.f2232S);
    }

    public void setSuggestionsAdapter(H.c cVar) {
        this.f2233T = cVar;
        this.f2247u.setAdapter(cVar);
    }

    public final void t(boolean z3) {
        boolean z4 = this.f2234U;
        this.f2251z.setVisibility((!z4 || !(z4 || this.f2239c0) || this.f2232S || !hasFocus() || (!z3 && this.f2239c0)) ? 8 : 0);
    }

    public final void u(boolean z3) {
        this.f2232S = z3;
        int i3 = 8;
        int i4 = z3 ? 0 : 8;
        boolean zIsEmpty = TextUtils.isEmpty(this.f2247u.getText());
        this.f2250y.setVisibility(i4);
        t(!zIsEmpty);
        this.f2248v.setVisibility(z3 ? 8 : 0);
        ImageView imageView = this.f2223I;
        imageView.setVisibility((imageView.getDrawable() == null || this.f2231R) ? 8 : 0);
        p();
        if (this.f2239c0 && !this.f2232S && zIsEmpty) {
            this.f2251z.setVisibility(8);
            i3 = 0;
        }
        this.f2216B.setVisibility(i3);
        s();
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.searchViewStyle);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f2219E = new Rect();
        this.f2220F = new Rect();
        this.f2221G = new int[2];
        this.f2222H = new int[2];
        this.f2244i0 = new S(this, 0);
        this.f2245j0 = new S(this, 1);
        this.f2246k0 = new WeakHashMap();
        a aVar = new a(this);
        b bVar = new b(this);
        V v3 = new V(this);
        W w = new W(this);
        E e = new E(1, this);
        Q q3 = new Q(this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0318a.f3387q, i3, 0);
        d dVar = new d(context, typedArrayObtainStyledAttributes);
        LayoutInflater.from(context).inflate(typedArrayObtainStyledAttributes.getResourceId(9, R.layout.abc_search_view), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(R.id.search_src_text);
        this.f2247u = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f2248v = findViewById(R.id.search_edit_frame);
        View viewFindViewById = findViewById(R.id.search_plate);
        this.w = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.submit_area);
        this.f2249x = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(R.id.search_button);
        this.f2250y = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.search_go_btn);
        this.f2251z = imageView2;
        ImageView imageView3 = (ImageView) findViewById(R.id.search_close_btn);
        this.f2215A = imageView3;
        ImageView imageView4 = (ImageView) findViewById(R.id.search_voice_btn);
        this.f2216B = imageView4;
        ImageView imageView5 = (ImageView) findViewById(R.id.search_mag_icon);
        this.f2223I = imageView5;
        Drawable drawableV = dVar.v(10);
        Field field = B.f28a;
        viewFindViewById.setBackground(drawableV);
        viewFindViewById2.setBackground(dVar.v(14));
        imageView.setImageDrawable(dVar.v(13));
        imageView2.setImageDrawable(dVar.v(7));
        imageView3.setImageDrawable(dVar.v(4));
        imageView4.setImageDrawable(dVar.v(16));
        imageView5.setImageDrawable(dVar.v(13));
        this.f2224J = dVar.v(12);
        AbstractC0119a.r0(imageView, getResources().getString(R.string.abc_searchview_description_search));
        this.K = typedArrayObtainStyledAttributes.getResourceId(15, R.layout.abc_search_dropdown_item_icons_2line);
        this.f2225L = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        imageView.setOnClickListener(aVar);
        imageView3.setOnClickListener(aVar);
        imageView2.setOnClickListener(aVar);
        imageView4.setOnClickListener(aVar);
        searchAutoComplete.setOnClickListener(aVar);
        searchAutoComplete.addTextChangedListener(q3);
        searchAutoComplete.setOnEditorActionListener(v3);
        searchAutoComplete.setOnItemClickListener(w);
        searchAutoComplete.setOnItemSelectedListener(e);
        searchAutoComplete.setOnKeyListener(bVar);
        searchAutoComplete.setOnFocusChangeListener(new T(this));
        setIconifiedByDefault(typedArrayObtainStyledAttributes.getBoolean(8, true));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1);
        if (dimensionPixelSize != -1) {
            setMaxWidth(dimensionPixelSize);
        }
        this.f2228O = typedArrayObtainStyledAttributes.getText(6);
        this.f2235V = typedArrayObtainStyledAttributes.getText(11);
        int i4 = typedArrayObtainStyledAttributes.getInt(3, -1);
        if (i4 != -1) {
            setImeOptions(i4);
        }
        int i5 = typedArrayObtainStyledAttributes.getInt(2, -1);
        if (i5 != -1) {
            setInputType(i5);
        }
        setFocusable(typedArrayObtainStyledAttributes.getBoolean(0, true));
        dVar.M();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.f2226M = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f2227N = intent2;
        intent2.addFlags(268435456);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.f2217C = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new U(this));
        }
        u(this.f2231R);
        r();
    }

    public void setOnCloseListener(Y y2) {
    }

    public void setOnQueryTextListener(Z z3) {
    }

    public void setOnSuggestionListener(a0 a0Var) {
    }
}
