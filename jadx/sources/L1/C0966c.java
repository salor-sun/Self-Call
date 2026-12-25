package L1;

import D1.C0739v;
import G1.AbstractC0879a;

/* JADX INFO: renamed from: L1.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0966c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0739v f8518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0739v f8519c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8520d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f8521e;

    public C0966c(String str, C0739v c0739v, C0739v c0739v2, int i10, int i11) {
        AbstractC0879a.a(i10 == 0 || i11 == 0);
        this.f8517a = AbstractC0879a.d(str);
        this.f8518b = (C0739v) AbstractC0879a.e(c0739v);
        this.f8519c = (C0739v) AbstractC0879a.e(c0739v2);
        this.f8520d = i10;
        this.f8521e = i11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0966c.class == obj.getClass()) {
            C0966c c0966c = (C0966c) obj;
            if (this.f8520d == c0966c.f8520d && this.f8521e == c0966c.f8521e && this.f8517a.equals(c0966c.f8517a) && this.f8518b.equals(c0966c.f8518b) && this.f8519c.equals(c0966c.f8519c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((527 + this.f8520d) * 31) + this.f8521e) * 31) + this.f8517a.hashCode()) * 31) + this.f8518b.hashCode()) * 31) + this.f8519c.hashCode();
    }
}
