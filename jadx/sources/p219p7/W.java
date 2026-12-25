package p219p7;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p177m7.C2663c;
import p233q7.a;
import p233q7.c;

/* JADX INFO: loaded from: classes2.dex */
public final class W extends a {
    public static final Parcelable.Creator<W> CREATOR = new X();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    Bundle f41220q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    C2663c[] f41221r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f41222s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    C2798e f41223t;

    W(Bundle bundle, C2663c[] c2663cArr, int i10, C2798e c2798e) {
        this.f41220q = bundle;
        this.f41221r = c2663cArr;
        this.f41222s = i10;
        this.f41223t = c2798e;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.d(parcel, 1, this.f41220q, false);
        c.m(parcel, 2, this.f41221r, i10, false);
        c.f(parcel, 3, this.f41222s);
        c.j(parcel, 4, this.f41223t, i10, false);
        c.b(parcel, iA);
    }
}
