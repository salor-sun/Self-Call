package p027bc;

import Na.X;
import Qb.f;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public interface k extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f27404a = a.f27405a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f27405a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Function1 f27406b = j.f27403q;

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean a(f fVar) {
            n.g(fVar, "it");
            return true;
        }

        public final Function1 c() {
            return f27406b;
        }
    }

    public static final class b extends l {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f27407b = new b();

        private b() {
        }

        @Override // p027bc.l, p027bc.k
        public Set b() {
            return X.d();
        }

        @Override // p027bc.l, p027bc.k
        public Set d() {
            return X.d();
        }

        @Override // p027bc.l, p027bc.k
        public Set g() {
            return X.d();
        }
    }

    Collection a(f fVar, p363zb.b bVar);

    Set b();

    Collection c(f fVar, p363zb.b bVar);

    Set d();

    Set g();
}
