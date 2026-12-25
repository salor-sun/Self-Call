package p103h3;

import Qa.e;
import Wc.K;
import Wc.Q;
import p026bb.n;
import p061e3.C;
import p061e3.r;
import p075f3.EnumC2403j;
import p075f3.x;
import p229q3.o;
import p308vc.q;
import p313w3.j;
import p313w3.u;

/* JADX INFO: loaded from: classes.dex */
public final class m implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C f37079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f37080b;

    public static final class a implements j.a {
        private final boolean c(C c10) {
            return n.c(c10.c(), "jar:file");
        }

        @Override // h3.j.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public j a(C c10, o oVar, r rVar) {
            if (c(c10)) {
                return new m(c10, oVar);
            }
            return null;
        }
    }

    public m(C c10, o oVar) {
        this.f37079a = c10;
        this.f37080b = oVar;
    }

    @Override // p103h3.j
    public Object a(e eVar) {
        String strB = this.f37079a.b();
        if (strB == null) {
            strB = "";
        }
        String str = strB;
        int iF0 = q.f0(str, '!', 0, false, 6, null);
        if (iF0 == -1) {
            throw new IllegalStateException(("Invalid jar:file URI: " + this.f37079a).toString());
        }
        Q.a aVar = Q.f18287r;
        String strSubstring = str.substring(0, iF0);
        n.f(strSubstring, "substring(...)");
        Q qE = Q.a.e(aVar, strSubstring, false, 1, null);
        String strSubstring2 = str.substring(iF0 + 1, str.length());
        n.f(strSubstring2, "substring(...)");
        Q qE2 = Q.a.e(aVar, strSubstring2, false, 1, null);
        return new o(x.d(qE2, K.f(this.f37080b.g(), qE), null, null, null, 28, null), u.f44927a.a(j.d(qE2)), EnumC2403j.DISK);
    }
}
