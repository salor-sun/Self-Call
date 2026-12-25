package p143k1;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private LayoutInflater f38462A;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f38463y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f38464z;

    public c(Context context, int i10, Cursor cursor, boolean z10) {
        super(context, cursor, z10);
        this.f38464z = i10;
        this.f38463y = i10;
        this.f38462A = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // p143k1.a
    public View f(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f38462A.inflate(this.f38464z, viewGroup, false);
    }

    @Override // p143k1.a
    public View g(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f38462A.inflate(this.f38463y, viewGroup, false);
    }
}
