package p293ub;

import Qb.c;
import p112hc.n;
import p251rb.G;
import p251rb.V;

/* JADX INFO: loaded from: classes2.dex */
public interface I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f43867a = a.f43868a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f43868a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final G f43869b = new G("PackageViewDescriptorFactory");

        private a() {
        }

        public final G a() {
            return f43869b;
        }
    }

    public static final class b implements I {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f43870b = new b();

        private b() {
        }

        @Override // p293ub.I
        public V a(F f10, c cVar, n nVar) {
            p026bb.n.g(f10, "module");
            p026bb.n.g(cVar, "fqName");
            p026bb.n.g(nVar, "storageManager");
            return new C3032x(f10, cVar, nVar);
        }
    }

    V a(F f10, c cVar, n nVar);
}
