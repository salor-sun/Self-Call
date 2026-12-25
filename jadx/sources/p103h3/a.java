package p103h3;

import Na.AbstractC1199u;
import Qa.e;
import Wc.K;
import p061e3.C;
import p061e3.D;
import p061e3.r;
import p075f3.C2394a;
import p075f3.EnumC2403j;
import p075f3.x;
import p229q3.o;
import p313w3.F;
import p313w3.u;

/* JADX INFO: loaded from: classes.dex */
public final class a implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C f37060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f37061b;

    /* JADX INFO: renamed from: h3.a$a, reason: collision with other inner class name */
    public static final class C0483a implements j.a {
        @Override // h3.j.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public j a(C c10, o oVar, r rVar) {
            if (F.g(c10)) {
                return new a(c10, oVar);
            }
            return null;
        }
    }

    public a(C c10, o oVar) {
        this.f37060a = c10;
        this.f37061b = oVar;
    }

    @Override // p103h3.j
    public Object a(e eVar) {
        String strT0 = AbstractC1199u.t0(AbstractC1199u.d0(D.f(this.f37060a), 1), "/", null, null, 0, null, null, 62, null);
        return new o(x.a(K.d(K.l(this.f37061b.c().getAssets().open(strT0))), this.f37061b.g(), new C2394a(strT0)), u.f44927a.b(strT0), EnumC2403j.DISK);
    }
}
