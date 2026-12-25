package p103h3;

import Qa.e;
import Wc.K;
import java.nio.ByteBuffer;
import p061e3.r;
import p075f3.C2401h;
import p075f3.EnumC2403j;
import p075f3.x;
import p229q3.o;

/* JADX INFO: loaded from: classes.dex */
public final class d implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteBuffer f37066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f37067b;

    public static final class a implements j.a {
        @Override // h3.j.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public j a(ByteBuffer byteBuffer, o oVar, r rVar) {
            return new d(byteBuffer, oVar);
        }
    }

    public d(ByteBuffer byteBuffer, o oVar) {
        this.f37066a = byteBuffer;
        this.f37067b = oVar;
    }

    @Override // p103h3.j
    public Object a(e eVar) {
        return new o(x.a(K.d(e.a(this.f37066a)), this.f37067b.g(), new C2401h(this.f37066a)), null, EnumC2403j.MEMORY);
    }
}
