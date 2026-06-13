package k;

import android.app.SearchableInfo;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.SearchView;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.WeakHashMap;
import kz.oigroup.sapar.R;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends H.c implements View.OnClickListener {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final /* synthetic */ int f4356D = 0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f4357A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f4358B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f4359C;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f4360n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f4361o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final LayoutInflater f4362p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final SearchView f4363q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final SearchableInfo f4364r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Context f4365s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final WeakHashMap f4366t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f4367u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f4368v;
    public ColorStateList w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f4369x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f4370y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f4371z;

    public f0(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap weakHashMap) {
        int suggestionRowLayout = searchView.getSuggestionRowLayout();
        this.f449g = true;
        this.f450h = null;
        this.f448f = false;
        this.f451i = context;
        this.f452j = -1;
        this.f453k = new H.a(this);
        this.f454l = new H.b(0, this);
        this.f4361o = suggestionRowLayout;
        this.f4360n = suggestionRowLayout;
        this.f4362p = (LayoutInflater) context.getSystemService("layout_inflater");
        this.f4368v = 1;
        this.f4369x = -1;
        this.f4370y = -1;
        this.f4371z = -1;
        this.f4357A = -1;
        this.f4358B = -1;
        this.f4359C = -1;
        this.f4363q = searchView;
        this.f4364r = searchableInfo;
        this.f4367u = searchView.getSuggestionCommitIconResId();
        this.f4365s = context;
        this.f4366t = weakHashMap;
    }

    public static String h(Cursor cursor, int i3) {
        if (i3 == -1) {
            return null;
        }
        try {
            return cursor.getString(i3);
        } catch (Exception e) {
            Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0144  */
    @Override // H.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(android.view.View r22, android.database.Cursor r23) {
        /*
            Method dump skipped, instruction units count: 436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k.f0.a(android.view.View, android.database.Cursor):void");
    }

    @Override // H.c
    public final void b(Cursor cursor) {
        try {
            super.b(cursor);
            if (cursor != null) {
                this.f4369x = cursor.getColumnIndex("suggest_text_1");
                this.f4370y = cursor.getColumnIndex("suggest_text_2");
                this.f4371z = cursor.getColumnIndex("suggest_text_2_url");
                this.f4357A = cursor.getColumnIndex("suggest_icon_1");
                this.f4358B = cursor.getColumnIndex("suggest_icon_2");
                this.f4359C = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e);
        }
    }

    @Override // H.c
    public final String c(Cursor cursor) {
        String strH;
        String strH2;
        if (cursor == null) {
            return null;
        }
        String strH3 = h(cursor, cursor.getColumnIndex("suggest_intent_query"));
        if (strH3 != null) {
            return strH3;
        }
        SearchableInfo searchableInfo = this.f4364r;
        if (searchableInfo.shouldRewriteQueryFromData() && (strH2 = h(cursor, cursor.getColumnIndex("suggest_intent_data"))) != null) {
            return strH2;
        }
        if (!searchableInfo.shouldRewriteQueryFromText() || (strH = h(cursor, cursor.getColumnIndex("suggest_text_1"))) == null) {
            return null;
        }
        return strH;
    }

    @Override // H.c
    public final View d(ViewGroup viewGroup) {
        View viewInflate = this.f4362p.inflate(this.f4360n, viewGroup, false);
        viewInflate.setTag(new e0(viewInflate));
        ((ImageView) viewInflate.findViewById(R.id.edit_query)).setImageResource(this.f4367u);
        return viewInflate;
    }

    public final Drawable e(Uri uri) throws FileNotFoundException {
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException("No authority: " + uri);
        }
        try {
            Resources resourcesForApplication = this.f451i.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new FileNotFoundException("No path: " + uri);
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    identifier = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                }
            } else {
                if (size != 2) {
                    throw new FileNotFoundException("More than two path segments: " + uri);
                }
                identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (identifier != 0) {
                return resourcesForApplication.getDrawable(identifier);
            }
            throw new FileNotFoundException("No resource found for: " + uri);
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new FileNotFoundException("No package found for authority: " + uri);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x010c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.drawable.Drawable f(java.lang.String r11) {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k.f0.f(java.lang.String):android.graphics.drawable.Drawable");
    }

    public final Cursor g(SearchableInfo searchableInfo, String str) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder builderFragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            builderFragment.appendEncodedPath(suggestPath);
        }
        builderFragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            builderFragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        builderFragment.appendQueryParameter("limit", String.valueOf(50));
        return this.f451i.getContentResolver().query(builderFragment.build(), null, suggestSelection, strArr2, null);
    }

    @Override // H.c, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public final View getDropDownView(int i3, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i3, view, viewGroup);
        } catch (RuntimeException e) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e);
            View viewInflate = this.f4362p.inflate(this.f4361o, viewGroup, false);
            if (viewInflate != null) {
                ((e0) viewInflate.getTag()).f4350a.setText(e.toString());
            }
            return viewInflate;
        }
    }

    @Override // H.c, android.widget.Adapter
    public final View getView(int i3, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i3, view, viewGroup);
        } catch (RuntimeException e) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e);
            View viewD = d(viewGroup);
            ((e0) viewD.getTag()).f4350a.setText(e.toString());
            return viewD;
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        Cursor cursor = this.f450h;
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        Cursor cursor = this.f450h;
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f4363q.n((CharSequence) tag);
        }
    }
}
