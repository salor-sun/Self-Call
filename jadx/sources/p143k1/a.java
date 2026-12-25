package p143k1;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends BaseAdapter implements Filterable, k1.b.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected boolean f38451q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected boolean f38452r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected Cursor f38453s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected Context f38454t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected int f38455u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected C0501a f38456v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected DataSetObserver f38457w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected p143k1.b f38458x;

    /* JADX INFO: renamed from: k1.a$a, reason: collision with other inner class name */
    private class C0501a extends ContentObserver {
        C0501a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z10) {
            a.this.h();
        }
    }

    private class b extends DataSetObserver {
        b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            a aVar = a.this;
            aVar.f38451q = true;
            aVar.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            a aVar = a.this;
            aVar.f38451q = false;
            aVar.notifyDataSetInvalidated();
        }
    }

    public a(Context context, Cursor cursor, boolean z10) {
        e(context, cursor, z10 ? 1 : 2);
    }

    public void a(Cursor cursor) {
        Cursor cursorI = i(cursor);
        if (cursorI != null) {
            cursorI.close();
        }
    }

    @Override // k1.b.a
    public Cursor c() {
        return this.f38453s;
    }

    public abstract CharSequence convertToString(Cursor cursor);

    public abstract void d(View view, Context context, Cursor cursor);

    void e(Context context, Cursor cursor, int i10) {
        if ((i10 & 1) == 1) {
            i10 |= 2;
            this.f38452r = true;
        } else {
            this.f38452r = false;
        }
        boolean z10 = cursor != null;
        this.f38453s = cursor;
        this.f38451q = z10;
        this.f38454t = context;
        this.f38455u = z10 ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i10 & 2) == 2) {
            this.f38456v = new C0501a();
            this.f38457w = new b();
        } else {
            this.f38456v = null;
            this.f38457w = null;
        }
        if (z10) {
            C0501a c0501a = this.f38456v;
            if (c0501a != null) {
                cursor.registerContentObserver(c0501a);
            }
            DataSetObserver dataSetObserver = this.f38457w;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    public abstract View f(Context context, Cursor cursor, ViewGroup viewGroup);

    public abstract View g(Context context, Cursor cursor, ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f38451q || (cursor = this.f38453s) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
        if (!this.f38451q) {
            return null;
        }
        this.f38453s.moveToPosition(i10);
        if (view == null) {
            view = f(this.f38454t, this.f38453s, viewGroup);
        }
        d(view, this.f38454t, this.f38453s);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f38458x == null) {
            this.f38458x = new p143k1.b(this);
        }
        return this.f38458x;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i10) {
        Cursor cursor;
        if (!this.f38451q || (cursor = this.f38453s) == null) {
            return null;
        }
        cursor.moveToPosition(i10);
        return this.f38453s;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        Cursor cursor;
        if (this.f38451q && (cursor = this.f38453s) != null && cursor.moveToPosition(i10)) {
            return this.f38453s.getLong(this.f38455u);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        if (!this.f38451q) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (this.f38453s.moveToPosition(i10)) {
            if (view == null) {
                view = g(this.f38454t, this.f38453s, viewGroup);
            }
            d(view, this.f38454t, this.f38453s);
            return view;
        }
        throw new IllegalStateException("couldn't move cursor to position " + i10);
    }

    protected void h() {
        Cursor cursor;
        if (!this.f38452r || (cursor = this.f38453s) == null || cursor.isClosed()) {
            return;
        }
        this.f38451q = this.f38453s.requery();
    }

    public Cursor i(Cursor cursor) {
        Cursor cursor2 = this.f38453s;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            C0501a c0501a = this.f38456v;
            if (c0501a != null) {
                cursor2.unregisterContentObserver(c0501a);
            }
            DataSetObserver dataSetObserver = this.f38457w;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f38453s = cursor;
        if (cursor == null) {
            this.f38455u = -1;
            this.f38451q = false;
            notifyDataSetInvalidated();
            return cursor2;
        }
        C0501a c0501a2 = this.f38456v;
        if (c0501a2 != null) {
            cursor.registerContentObserver(c0501a2);
        }
        DataSetObserver dataSetObserver2 = this.f38457w;
        if (dataSetObserver2 != null) {
            cursor.registerDataSetObserver(dataSetObserver2);
        }
        this.f38455u = cursor.getColumnIndexOrThrow("_id");
        this.f38451q = true;
        notifyDataSetChanged();
        return cursor2;
    }
}
