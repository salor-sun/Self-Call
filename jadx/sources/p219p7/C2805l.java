package p219p7;

import android.os.Parcel;
import android.os.Parcelable;
import p233q7.a;
import p233q7.c;

/* JADX INFO: renamed from: p7.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2805l extends a {
    public static final Parcelable.Creator<C2805l> CREATOR = new E();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f41326q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f41327r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f41328s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final long f41329t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final long f41330u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final String f41331v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final String f41332w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f41333x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int f41334y;

    public C2805l(int i10, int i11, int i12, long j10, long j11, String str, String str2, int i13, int i14) {
        this.f41326q = i10;
        this.f41327r = i11;
        this.f41328s = i12;
        this.f41329t = j10;
        this.f41330u = j11;
        this.f41331v = str;
        this.f41332w = str2;
        this.f41333x = i13;
        this.f41334y = i14;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f41326q;
        int iA = c.a(parcel);
        c.f(parcel, 1, i11);
        c.f(parcel, 2, this.f41327r);
        c.f(parcel, 3, this.f41328s);
        c.i(parcel, 4, this.f41329t);
        c.i(parcel, 5, this.f41330u);
        c.k(parcel, 6, this.f41331v, false);
        c.k(parcel, 7, this.f41332w, false);
        c.f(parcel, 8, this.f41333x);
        c.f(parcel, 9, this.f41334y);
        c.b(parcel, iA);
    }
}
