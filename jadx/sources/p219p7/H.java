package p219p7;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import p177m7.C2661a;
import p233q7.a;
import p233q7.c;

/* JADX INFO: loaded from: classes2.dex */
public final class H extends a {
    public static final Parcelable.Creator<H> CREATOR = new I();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f41194q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final IBinder f41195r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final C2661a f41196s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean f41197t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f41198u;

    H(int i10, IBinder iBinder, C2661a c2661a, boolean z10, boolean z11) {
        this.f41194q = i10;
        this.f41195r = iBinder;
        this.f41196s = c2661a;
        this.f41197t = z10;
        this.f41198u = z11;
    }

    public final C2661a a() {
        return this.f41196s;
    }

    public final InterfaceC2802i b() {
        IBinder iBinder = this.f41195r;
        if (iBinder == null) {
            return null;
        }
        return InterfaceC2802i.a.x(iBinder);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H)) {
            return false;
        }
        H h10 = (H) obj;
        return this.f41196s.equals(h10.f41196s) && AbstractC2806m.a(b(), h10.b());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.f(parcel, 1, this.f41194q);
        c.e(parcel, 2, this.f41195r, false);
        c.j(parcel, 3, this.f41196s, i10, false);
        c.c(parcel, 4, this.f41197t);
        c.c(parcel, 5, this.f41198u);
        c.b(parcel, iA);
    }
}
