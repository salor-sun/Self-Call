package p177m7;

import android.os.Parcel;
import android.os.Parcelable;
import p219p7.AbstractC2806m;
import p233q7.a;
import p233q7.c;

/* JADX INFO: renamed from: m7.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2663c extends a {
    public static final Parcelable.Creator<C2663c> CREATOR = new u();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f39366q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f39367r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final long f39368s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean f39369t;

    public C2663c(String str, int i10, long j10, boolean z10) {
        this.f39366q = str;
        this.f39367r = i10;
        this.f39368s = j10;
        this.f39369t = z10;
    }

    public boolean a() {
        return this.f39369t;
    }

    public String b() {
        return this.f39366q;
    }

    public long c() {
        long j10 = this.f39368s;
        return j10 == -1 ? this.f39367r : j10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2663c) {
            C2663c c2663c = (C2663c) obj;
            if (AbstractC2806m.a(b(), c2663c.b()) && c() == c2663c.c() && a() == c2663c.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC2806m.b(b(), Long.valueOf(c()), Boolean.valueOf(a()));
    }

    public final String toString() {
        AbstractC2806m.a aVarC = AbstractC2806m.c(this);
        aVarC.a("name", b());
        aVarC.a("version", Long.valueOf(c()));
        aVarC.a("is_fully_rolled_out", Boolean.valueOf(a()));
        return aVarC.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.k(parcel, 1, b(), false);
        c.f(parcel, 2, this.f39367r);
        c.i(parcel, 3, c());
        c.c(parcel, 4, a());
        c.b(parcel, iA);
    }

    public C2663c(String str, long j10) {
        this(str, -1, j10, false);
    }
}
