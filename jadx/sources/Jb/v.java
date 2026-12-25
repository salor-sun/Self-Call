package Jb;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public interface v extends p070ec.A {

    public static abstract class a {

        /* JADX INFO: renamed from: Jb.v$a$a, reason: collision with other inner class name */
        public static final class C0124a extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final x f8027a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final byte[] f8028b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0124a(x xVar, byte[] bArr) {
                super(null);
                p026bb.n.g(xVar, "kotlinJvmBinaryClass");
                this.f8027a = xVar;
                this.f8028b = bArr;
            }

            public final x b() {
                return this.f8027a;
            }

            public /* synthetic */ C0124a(x xVar, byte[] bArr, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this(xVar, (i10 & 2) != 0 ? null : bArr);
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final x a() {
            C0124a c0124a = this instanceof C0124a ? (C0124a) this : null;
            if (c0124a != null) {
                return c0124a.b();
            }
            return null;
        }

        private a() {
        }
    }

    a a(Hb.g gVar, Nb.c cVar);

    a b(Qb.b bVar, Nb.c cVar);
}
