package p026bb;

import java.util.List;
import p125ib.d;
import p125ib.e;
import p125ib.f;
import p125ib.g;
import p125ib.i;
import p125ib.l;
import p125ib.m;
import p125ib.n;

/* JADX INFO: loaded from: classes2.dex */
public class F {
    public d b(Class cls) {
        return new C1948f(cls);
    }

    public f c(Class cls, String str) {
        return new t(cls, str);
    }

    public String g(InterfaceC1952j interfaceC1952j) {
        String string = interfaceC1952j.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }

    public String h(p pVar) {
        return g(pVar);
    }

    public n i(e eVar, List list, boolean z10) {
        return new M(eVar, list, z10);
    }

    public g a(AbstractC1953k abstractC1953k) {
        return abstractC1953k;
    }

    public i d(q qVar) {
        return qVar;
    }

    public l e(u uVar) {
        return uVar;
    }

    public m f(w wVar) {
        return wVar;
    }
}
