package p359z7;

import android.os.Parcel;
import android.os.Parcelable;
import p219p7.F;
import p233q7.a;
import p233q7.c;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends a {
    public static final Parcelable.Creator<j> CREATOR = new k();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f46076q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final F f46077r;

    j(int i10, F f10) {
        this.f46076q = i10;
        this.f46077r = f10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.f(parcel, 1, this.f46076q);
        c.j(parcel, 2, this.f46077r, i10, false);
        c.b(parcel, iA);
    }
}
