package B;

import Ac.InterfaceC0652d;
import G.F1;
import G.InterfaceC0871x0;

/* JADX INFO: renamed from: B.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0679v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p309w.i f922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f923b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f924c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f925d = 4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final InterfaceC0871x0 f926e = F1.a(0);

    /* JADX INFO: renamed from: B.v$a */
    static final class a implements InterfaceC0652d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ p225q.L f927q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ C0679v f928r;

        a(p225q.L l10, C0679v c0679v) {
            this.f927q = l10;
            this.f928r = c0679v;
        }

        @Override // Ac.InterfaceC0652d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object d(p309w.h hVar, Qa.e eVar) {
            int i10;
            if ((hVar instanceof p309w.f) || (hVar instanceof p309w.d) || (hVar instanceof p309w.n)) {
                this.f927q.k(hVar);
            } else if (hVar instanceof p309w.g) {
                this.f927q.q(((p309w.g) hVar).a());
            } else if (hVar instanceof p309w.e) {
                this.f927q.q(((p309w.e) hVar).a());
            } else if (hVar instanceof p309w.o) {
                this.f927q.q(((p309w.o) hVar).a());
            } else if (hVar instanceof p309w.m) {
                this.f927q.q(((p309w.m) hVar).a());
            }
            p225q.L l10 = this.f927q;
            C0679v c0679v = this.f928r;
            Object[] objArr = l10.f41685a;
            int i11 = l10.f41686b;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                p309w.h hVar2 = (p309w.h) objArr[i13];
                if (hVar2 instanceof p309w.f) {
                    i10 = c0679v.f924c;
                } else if (hVar2 instanceof p309w.d) {
                    i10 = c0679v.f923b;
                } else {
                    if (hVar2 instanceof p309w.n) {
                        i10 = c0679v.f925d;
                    }
                }
                i12 |= i10;
            }
            this.f928r.f926e.f(i12);
            return Ma.D.f10906a;
        }
    }

    public C0679v(p309w.i iVar) {
        this.f922a = iVar;
    }

    public final Object e(Qa.e eVar) {
        Object objA = this.f922a.b().a(new a(new p225q.L(0, 1, null), this), eVar);
        return objA == Ra.b.e() ? objA : Ma.D.f10906a;
    }

    public final boolean f() {
        return (this.f926e.d() & this.f923b) != 0;
    }

    public final boolean g() {
        return (this.f926e.d() & this.f924c) != 0;
    }

    public final boolean h() {
        return (this.f926e.d() & this.f925d) != 0;
    }
}
