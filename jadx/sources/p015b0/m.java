package p015b0;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p225q.AbstractC2870o;
import p225q.F;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final F f26431a;

    static {
        k kVar = k.f26395a;
        int iB = kVar.p().b();
        int iB2 = kVar.p().b();
        r.a aVar = r.f26449a;
        DefaultConstructorMarker defaultConstructorMarker = null;
        f26431a = AbstractC2870o.d(iB | (iB2 << 6) | (aVar.b() << 12), l.f26421g.c(kVar.p()), kVar.p().b() | (kVar.o().b() << 6) | (aVar.b() << 12), new l(kVar.p(), kVar.o(), aVar.b(), defaultConstructorMarker), kVar.o().b() | (kVar.p().b() << 6) | (aVar.b() << 12), new l(kVar.o(), kVar.p(), aVar.b(), defaultConstructorMarker));
    }

    public static final F a() {
        return f26431a;
    }
}
