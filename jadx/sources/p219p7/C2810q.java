package p219p7;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import p233q7.a;
import p233q7.c;

/* JADX INFO: renamed from: p7.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2810q extends a {
    public static final Parcelable.Creator<C2810q> CREATOR = new C2813u();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f41345q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private List f41346r;

    public C2810q(int i10, List list) {
        this.f41345q = i10;
        this.f41346r = list;
    }

    public final int a() {
        return this.f41345q;
    }

    public final List b() {
        return this.f41346r;
    }

    public final void c(C2805l c2805l) {
        if (this.f41346r == null) {
            this.f41346r = new ArrayList();
        }
        this.f41346r.add(c2805l);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.f(parcel, 1, this.f41345q);
        c.n(parcel, 2, this.f41346r, false);
        c.b(parcel, iA);
    }
}
