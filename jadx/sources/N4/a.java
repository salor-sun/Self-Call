package N4;

import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public interface a {
    void a();

    void b(int i10, int i11, p012ab.a aVar);

    void c(b bVar, L4.b bVar2, K4.a aVar, int i10, p012ab.a aVar2);

    p188n4.a d(int i10, int i11, int i12);

    void e();

    /* JADX INFO: renamed from: N4.a$a, reason: collision with other inner class name */
    public static final class C0163a {
        public static p188n4.a b(a aVar, int i10, int i11, int i12) {
            return null;
        }

        public static void e(a aVar, b bVar, L4.b bVar2, K4.a aVar2, int i10, p012ab.a aVar3) {
            n.g(bVar, "bitmapFramePreparer");
            n.g(bVar2, "bitmapFrameCache");
            n.g(aVar2, "animationBackend");
        }

        public static /* synthetic */ void f(a aVar, b bVar, L4.b bVar2, K4.a aVar2, int i10, p012ab.a aVar3, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: prepareFrames");
            }
            if ((i11 & 16) != 0) {
                aVar3 = null;
            }
            aVar.c(bVar, bVar2, aVar2, i10, aVar3);
        }

        public static void a(a aVar) {
        }

        public static void c(a aVar) {
        }

        public static void d(a aVar, int i10, int i11, p012ab.a aVar2) {
        }
    }
}
