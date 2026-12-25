package p359z7;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import p233q7.a;
import p233q7.c;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends a {
    public static final Parcelable.Creator<b> CREATOR = new c();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f46071q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f46072r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Intent f46073s;

    b(int i10, int i11, Intent intent) {
        this.f46071q = i10;
        this.f46072r = i11;
        this.f46073s = intent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f46071q;
        int iA = c.a(parcel);
        c.f(parcel, 1, i11);
        c.f(parcel, 2, this.f46072r);
        c.j(parcel, 3, this.f46073s, i10, false);
        c.b(parcel, iA);
    }
}
