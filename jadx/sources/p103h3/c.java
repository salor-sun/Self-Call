package p103h3;

import Qa.e;
import Wc.C1573h;
import p061e3.r;
import p075f3.EnumC2403j;
import p075f3.x;
import p229q3.o;

/* JADX INFO: loaded from: classes.dex */
public final class c implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f37064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f37065b;

    public static final class a implements j.a {
        @Override // h3.j.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public j a(byte[] bArr, o oVar, r rVar) {
            return new c(bArr, oVar);
        }
    }

    public c(byte[] bArr, o oVar) {
        this.f37064a = bArr;
        this.f37065b = oVar;
    }

    @Override // p103h3.j
    public Object a(e eVar) {
        C1573h c1573h = new C1573h();
        c1573h.write(this.f37064a);
        return new o(x.c(c1573h, this.f37065b.g(), null, 4, null), null, EnumC2403j.MEMORY);
    }
}
