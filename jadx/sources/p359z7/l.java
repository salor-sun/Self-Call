package p359z7;

import android.os.Parcel;
import android.os.Parcelable;
import p177m7.C2661a;
import p219p7.H;
import p233q7.a;
import p233q7.c;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends a {
    public static final Parcelable.Creator<l> CREATOR = new m();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f46078q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final C2661a f46079r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final H f46080s;

    l(int i10, C2661a c2661a, H h10) {
        this.f46078q = i10;
        this.f46079r = c2661a;
        this.f46080s = h10;
    }

    public final C2661a a() {
        return this.f46079r;
    }

    public final H b() {
        return this.f46080s;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.f(parcel, 1, this.f46078q);
        c.j(parcel, 2, this.f46079r, i10, false);
        c.j(parcel, 3, this.f46080s, i10, false);
        c.b(parcel, iA);
    }
}
