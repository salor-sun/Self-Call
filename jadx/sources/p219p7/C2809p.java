package p219p7;

import android.os.Parcel;
import android.os.Parcelable;
import p233q7.a;
import p233q7.c;

/* JADX INFO: renamed from: p7.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2809p extends a {
    public static final Parcelable.Creator<C2809p> CREATOR = new N();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f41340q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f41341r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f41342s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f41343t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f41344u;

    public C2809p(int i10, boolean z10, boolean z11, int i11, int i12) {
        this.f41340q = i10;
        this.f41341r = z10;
        this.f41342s = z11;
        this.f41343t = i11;
        this.f41344u = i12;
    }

    public int a() {
        return this.f41343t;
    }

    public int b() {
        return this.f41344u;
    }

    public boolean c() {
        return this.f41341r;
    }

    public boolean d() {
        return this.f41342s;
    }

    public int e() {
        return this.f41340q;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.f(parcel, 1, e());
        c.c(parcel, 2, c());
        c.c(parcel, 3, d());
        c.f(parcel, 4, a());
        c.f(parcel, 5, b());
        c.b(parcel, iA);
    }
}
