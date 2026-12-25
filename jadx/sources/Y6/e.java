package Y6;

import android.content.Context;
import javax.inject.Provider;
import p079f7.w;
import p093g7.C2423g;
import p093g7.C2424h;
import p093g7.C2425i;
import p093g7.C2426j;
import p093g7.InterfaceC2420d;
import p093g7.N;
import p093g7.V;

/* JADX INFO: loaded from: classes2.dex */
final class e extends u {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private Provider f18948A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private Provider f18949B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private Provider f18950C;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Provider f18951q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Provider f18952r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Provider f18953s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Provider f18954t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Provider f18955u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Provider f18956v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Provider f18957w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Provider f18958x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Provider f18959y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Provider f18960z;

    private static final class b implements u.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f18961a;

        private b() {
        }

        @Override // Y6.u.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b a(Context context) {
            this.f18961a = (Context) p008a7.d.b(context);
            return this;
        }

        @Override // Y6.u.a
        public u build() {
            p008a7.d.a(this.f18961a, Context.class);
            return new e(this.f18961a);
        }
    }

    public static u.a e() {
        return new b();
    }

    private void j(Context context) {
        this.f18951q = p008a7.a.a(k.a());
        p008a7.b bVarA = p008a7.c.a(context);
        this.f18952r = bVarA;
        Z6.j jVarA = Z6.j.a(bVarA, p121i7.c.a(), p121i7.d.a());
        this.f18953s = jVarA;
        this.f18954t = p008a7.a.a(Z6.l.a(this.f18952r, jVarA));
        this.f18955u = V.a(this.f18952r, C2423g.a(), C2425i.a());
        this.f18956v = p008a7.a.a(C2424h.a(this.f18952r));
        this.f18957w = p008a7.a.a(N.a(p121i7.c.a(), p121i7.d.a(), C2426j.a(), this.f18955u, this.f18956v));
        p065e7.g gVarB = p065e7.g.b(p121i7.c.a());
        this.f18958x = gVarB;
        p065e7.i iVarA = p065e7.i.a(this.f18952r, this.f18957w, gVarB, p121i7.d.a());
        this.f18959y = iVarA;
        Provider provider = this.f18951q;
        Provider provider2 = this.f18954t;
        Provider provider3 = this.f18957w;
        this.f18960z = p065e7.d.a(provider, provider2, iVarA, provider3, provider3);
        Provider provider4 = this.f18952r;
        Provider provider5 = this.f18954t;
        Provider provider6 = this.f18957w;
        this.f18948A = p079f7.s.a(provider4, provider5, provider6, this.f18959y, this.f18951q, provider6, p121i7.c.a(), p121i7.d.a(), this.f18957w);
        Provider provider7 = this.f18951q;
        Provider provider8 = this.f18957w;
        this.f18949B = w.a(provider7, provider8, this.f18959y, provider8);
        this.f18950C = p008a7.a.a(v.a(p121i7.c.a(), p121i7.d.a(), this.f18960z, this.f18948A, this.f18949B));
    }

    @Override // Y6.u
    InterfaceC2420d a() {
        return (InterfaceC2420d) this.f18957w.get();
    }

    @Override // Y6.u
    t b() {
        return (t) this.f18950C.get();
    }

    private e(Context context) {
        j(context);
    }
}
