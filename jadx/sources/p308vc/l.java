package p308vc;

import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public interface l {

    public static final class a {
        public static b a(l lVar) {
            return new b(lVar);
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l f44839a;

        public b(l lVar) {
            n.g(lVar, "match");
            this.f44839a = lVar;
        }

        public final l a() {
            return this.f44839a;
        }
    }

    b a();

    List b();
}
