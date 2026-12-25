package p219p7;

import android.os.Parcel;
import android.os.Parcelable;
import p233q7.a;
import p233q7.c;

/* JADX INFO: renamed from: p7.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2798e extends a {
    public static final Parcelable.Creator<C2798e> CREATOR = new Y();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C2809p f41292q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f41293r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f41294s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int[] f41295t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f41296u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int[] f41297v;

    public C2798e(C2809p c2809p, boolean z10, boolean z11, int[] iArr, int i10, int[] iArr2) {
        this.f41292q = c2809p;
        this.f41293r = z10;
        this.f41294s = z11;
        this.f41295t = iArr;
        this.f41296u = i10;
        this.f41297v = iArr2;
    }

    public int a() {
        return this.f41296u;
    }

    public int[] b() {
        return this.f41295t;
    }

    public int[] c() {
        return this.f41297v;
    }

    public boolean d() {
        return this.f41293r;
    }

    public boolean e() {
        return this.f41294s;
    }

    public final C2809p f() {
        return this.f41292q;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.j(parcel, 1, this.f41292q, i10, false);
        c.c(parcel, 2, d());
        c.c(parcel, 3, e());
        c.g(parcel, 4, b(), false);
        c.f(parcel, 5, a());
        c.g(parcel, 6, c(), false);
        c.b(parcel, iA);
    }
}
