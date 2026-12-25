package p084fc;

import Yb.e;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p070ec.AbstractC2378u;
import p112hc.n;
import p251rb.H;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends AbstractC2378u implements p209ob.c {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final a f35587E = new a(null);

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final boolean f35588D;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final c a(Qb.c cVar, n nVar, H h10, InputStream inputStream, boolean z10) throws IOException {
            p026bb.n.g(cVar, "fqName");
            p026bb.n.g(nVar, "storageManager");
            p026bb.n.g(h10, "module");
            p026bb.n.g(inputStream, "inputStream");
            Pair pairA = Mb.c.a(inputStream);
            Lb.n nVar2 = (Lb.n) pairA.getFirst();
            Mb.a aVar = (Mb.a) pairA.getSecond();
            if (nVar2 != null) {
                return new c(cVar, nVar, h10, nVar2, aVar, z10, null);
            }
            throw new UnsupportedOperationException("Kotlin built-in definition format version is not supported: expected " + Mb.a.f10949h + ", actual " + aVar + ". Please update Kotlin");
        }

        private a() {
        }
    }

    public /* synthetic */ c(Qb.c cVar, n nVar, H h10, Lb.n nVar2, Mb.a aVar, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, nVar, h10, nVar2, aVar, z10);
    }

    @Override // p293ub.H, p293ub.AbstractC3022m
    public String toString() {
        return "builtins package fragment for " + f() + " from " + e.s(this);
    }

    private c(Qb.c cVar, n nVar, H h10, Lb.n nVar2, Mb.a aVar, boolean z10) {
        super(cVar, nVar, h10, nVar2, aVar, null);
        this.f35588D = z10;
    }
}
