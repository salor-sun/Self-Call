package p103h3;

import Qa.e;
import Wc.Q;
import p061e3.C;
import p061e3.D;
import p061e3.r;
import p075f3.EnumC2403j;
import p075f3.x;
import p229q3.o;
import p313w3.E;
import p313w3.j;
import p313w3.u;

/* JADX INFO: loaded from: classes.dex */
public final class k implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C f37074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f37075b;

    public static final class a implements j.a {
        @Override // h3.j.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public j a(C c10, o oVar, r rVar) {
            if (E.l(c10)) {
                return new k(c10, oVar);
            }
            return null;
        }
    }

    public k(C c10, o oVar) {
        this.f37074a = c10;
        this.f37075b = oVar;
    }

    @Override // p103h3.j
    public Object a(e eVar) {
        Q.a aVar = Q.f18287r;
        String strD = D.d(this.f37074a);
        if (strD == null) {
            throw new IllegalStateException("filePath == null");
        }
        Q qE = Q.a.e(aVar, strD, false, 1, null);
        return new o(x.d(qE, this.f37075b.g(), null, null, null, 28, null), u.f44927a.a(j.d(qE)), EnumC2403j.DISK);
    }
}
