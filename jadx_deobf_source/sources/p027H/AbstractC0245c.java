package p027H;

import android.content.Context;
import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import p003A2.AbstractC0010h;
import p128k.ViewOnClickListenerC1668f0;

/* JADX INFO: renamed from: H.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0245c extends BaseAdapter implements Filterable {

    /* JADX INFO: renamed from: f */
    public boolean f480f;

    /* JADX INFO: renamed from: g */
    public boolean f481g;

    /* JADX INFO: renamed from: h */
    public Cursor f482h;

    /* JADX INFO: renamed from: i */
    public Context f483i;

    /* JADX INFO: renamed from: j */
    public int f484j;

    /* JADX INFO: renamed from: k */
    public C0243a f485k;

    /* JADX INFO: renamed from: l */
    public C0244b f486l;

    /* JADX INFO: renamed from: m */
    public C0246d f487m;

    /* JADX INFO: renamed from: a */
    public abstract void mo659a(View view, Cursor cursor);

    /* JADX INFO: renamed from: b */
    public void mo660b(Cursor cursor) {
        Cursor cursor2 = this.f482h;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                C0243a c0243a = this.f485k;
                if (c0243a != null) {
                    cursor2.unregisterContentObserver(c0243a);
                }
                C0244b c0244b = this.f486l;
                if (c0244b != null) {
                    cursor2.unregisterDataSetObserver(c0244b);
                }
            }
            this.f482h = cursor;
            if (cursor != null) {
                C0243a c0243a2 = this.f485k;
                if (c0243a2 != null) {
                    cursor.registerContentObserver(c0243a2);
                }
                C0244b c0244b2 = this.f486l;
                if (c0244b2 != null) {
                    cursor.registerDataSetObserver(c0244b2);
                }
                this.f484j = cursor.getColumnIndexOrThrow("_id");
                this.f480f = true;
                notifyDataSetChanged();
            } else {
                this.f484j = -1;
                this.f480f = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract String mo661c(Cursor cursor);

    /* JADX INFO: renamed from: d */
    public abstract View mo662d(ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public final int getCount() {
        Cursor cursor;
        if (!this.f480f || (cursor = this.f482h) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i3, View view, ViewGroup viewGroup) {
        if (!this.f480f) {
            return null;
        }
        this.f482h.moveToPosition(i3);
        if (view == null) {
            ViewOnClickListenerC1668f0 viewOnClickListenerC1668f0 = (ViewOnClickListenerC1668f0) this;
            view = viewOnClickListenerC1668f0.f4565p.inflate(viewOnClickListenerC1668f0.f4564o, viewGroup, false);
        }
        mo659a(view, this.f482h);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        if (this.f487m == null) {
            C0246d c0246d = new C0246d();
            c0246d.f488a = this;
            this.f487m = c0246d;
        }
        return this.f487m;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i3) {
        Cursor cursor;
        if (!this.f480f || (cursor = this.f482h) == null) {
            return null;
        }
        cursor.moveToPosition(i3);
        return this.f482h;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i3) {
        Cursor cursor;
        if (this.f480f && (cursor = this.f482h) != null && cursor.moveToPosition(i3)) {
            return this.f482h.getLong(this.f484j);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i3, View view, ViewGroup viewGroup) {
        if (!this.f480f) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (!this.f482h.moveToPosition(i3)) {
            throw new IllegalStateException(AbstractC0010h.m15j("couldn't move cursor to position ", i3));
        }
        if (view == null) {
            view = mo662d(viewGroup);
        }
        mo659a(view, this.f482h);
        return view;
    }
}
