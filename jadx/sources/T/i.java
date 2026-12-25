package T;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public interface i extends Qa.i.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f16481d = b.f16482q;

    public static final class a {
        public static Object a(i iVar, Object obj, Function2 function2) {
            return Qa.i.b.a.a(iVar, obj, function2);
        }

        public static Qa.i.b b(i iVar, Qa.i.c cVar) {
            return Qa.i.b.a.b(iVar, cVar);
        }

        public static Qa.i c(i iVar, Qa.i.c cVar) {
            return Qa.i.b.a.c(iVar, cVar);
        }

        public static Qa.i d(i iVar, Qa.i iVar2) {
            return Qa.i.b.a.d(iVar, iVar2);
        }
    }

    public static final class b implements Qa.i.c {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        static final /* synthetic */ b f16482q = new b();

        private b() {
        }
    }

    float M();

    @Override // Qa.i.b
    default Qa.i.c getKey() {
        return f16481d;
    }
}
