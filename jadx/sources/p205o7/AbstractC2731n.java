package p205o7;

import A7.g;
import p177m7.C2663c;
import p219p7.AbstractC2807n;

/* JADX INFO: renamed from: o7.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2731n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2663c[] f40625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f40626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f40627c;

    /* JADX INFO: renamed from: o7.n$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private InterfaceC2729l f40628a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private C2663c[] f40630c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f40629b = true;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f40631d = 0;

        /* synthetic */ a(P p10) {
        }

        public AbstractC2731n a() {
            AbstractC2807n.b(this.f40628a != null, "execute parameter required");
            return new O(this, this.f40630c, this.f40629b, this.f40631d);
        }

        public a b(InterfaceC2729l interfaceC2729l) {
            this.f40628a = interfaceC2729l;
            return this;
        }

        public a c(boolean z10) {
            this.f40629b = z10;
            return this;
        }

        public a d(C2663c... c2663cArr) {
            this.f40630c = c2663cArr;
            return this;
        }
    }

    protected AbstractC2731n(C2663c[] c2663cArr, boolean z10, int i10) {
        this.f40625a = c2663cArr;
        boolean z11 = false;
        if (c2663cArr != null && z10) {
            z11 = true;
        }
        this.f40626b = z11;
        this.f40627c = i10;
    }

    public static a a() {
        return new a(null);
    }

    protected abstract void b(n7.a.b bVar, g gVar);

    public boolean c() {
        return this.f40626b;
    }

    public final int d() {
        return this.f40627c;
    }

    public final C2663c[] e() {
        return this.f40625a;
    }
}
