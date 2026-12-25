package Ac;

import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: Ac.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class AbstractC0654f {

    /* JADX INFO: renamed from: Ac.f$a */
    public static final class a implements InterfaceC0651c {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Object f711q;

        public a(Object obj) {
            this.f711q = obj;
        }

        @Override // Ac.InterfaceC0651c
        public Object a(InterfaceC0652d interfaceC0652d, Qa.e eVar) {
            Object objD = interfaceC0652d.d(this.f711q, eVar);
            return objD == Ra.b.e() ? objD : Ma.D.f10906a;
        }
    }

    public static final InterfaceC0651c a(Function2 function2) {
        return new v(function2);
    }

    public static final InterfaceC0651c b(Object obj) {
        return new a(obj);
    }
}
