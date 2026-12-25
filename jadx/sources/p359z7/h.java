package p359z7;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import p233q7.a;
import p233q7.c;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends a {
    public static final Parcelable.Creator<h> CREATOR = new i();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List f46074q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final String f46075r;

    public h(List list, String str) {
        this.f46074q = list;
        this.f46075r = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        List list = this.f46074q;
        int iA = c.a(parcel);
        c.l(parcel, 1, list, false);
        c.k(parcel, 2, this.f46075r, false);
        c.b(parcel, iA);
    }
}
