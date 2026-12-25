package p198o0;

import p026bb.n;
import p156l0.a;
import p225q.K;
import p225q.T;

/* JADX INFO: renamed from: o0.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2706n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f40313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private K f40314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final A0 f40315c = new A0(AbstractC2707o.f40319a);

    public C2706n(boolean z10) {
        this.f40313a = z10;
    }

    private final K f() {
        if (this.f40314b == null) {
            this.f40314b = T.b();
        }
        K k10 = this.f40314b;
        n.d(k10);
        return k10;
    }

    public final void a(I i10) {
        if (!i10.a()) {
            a.b("DepthSortedSet.add called on an unattached node");
        }
        if (this.f40313a) {
            K kF = f();
            int iE = kF.e(i10, Integer.MAX_VALUE);
            if (iE == Integer.MAX_VALUE) {
                kF.u(i10, i10.R());
            } else {
                if (!(iE == i10.R())) {
                    a.b("invalid node depth");
                }
            }
        }
        this.f40315c.add(i10);
    }

    public final boolean b(I i10) {
        boolean zContains = this.f40315c.contains(i10);
        if (this.f40313a) {
            if (!(zContains == f().a(i10))) {
                a.b("inconsistency in TreeSet");
            }
        }
        return zContains;
    }

    public final boolean c() {
        return this.f40315c.isEmpty();
    }

    public final I d() {
        I i10 = (I) this.f40315c.first();
        e(i10);
        return i10;
    }

    public final boolean e(I i10) {
        if (!i10.a()) {
            a.b("DepthSortedSet.remove called on an unattached node");
        }
        boolean zRemove = this.f40315c.remove(i10);
        if (this.f40313a) {
            K kF = f();
            if (kF.a(i10)) {
                int iC = kF.c(i10);
                kF.r(i10);
                if (!(iC == (zRemove ? i10.R() : Integer.MAX_VALUE))) {
                    a.b("invalid node depth");
                }
            }
        }
        return zRemove;
    }

    public String toString() {
        return this.f40315c.toString();
    }
}
