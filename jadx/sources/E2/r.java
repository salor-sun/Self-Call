package E2;

import D1.C0739v;
import G1.InterfaceC0891m;
import java.util.Objects;
import p023b8.AbstractC1937u;

/* JADX INFO: loaded from: classes.dex */
public interface r {

    public interface a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f4536a = new C0055a();

        /* JADX INFO: renamed from: E2.r$a$a, reason: collision with other inner class name */
        class C0055a implements a {
            C0055a() {
            }

            @Override // E2.r.a
            public boolean b(C0739v c0739v) {
                return false;
            }

            @Override // E2.r.a
            public r c(C0739v c0739v) {
                throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
            }

            @Override // E2.r.a
            public int d(C0739v c0739v) {
                return 1;
            }
        }

        boolean b(C0739v c0739v);

        r c(C0739v c0739v);

        int d(C0739v c0739v);
    }

    public static class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final b f4537c = new b(-9223372036854775807L, false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f4538a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f4539b;

        private b(long j10, boolean z10) {
            this.f4538a = j10;
            this.f4539b = z10;
        }

        public static b b() {
            return f4537c;
        }

        public static b c(long j10) {
            return new b(j10, true);
        }
    }

    default j a(byte[] bArr, int i10, int i11) {
        final AbstractC1937u.a aVarS = AbstractC1937u.s();
        b bVar = b.f4537c;
        Objects.requireNonNull(aVarS);
        c(bArr, i10, i11, bVar, new InterfaceC0891m() { // from class: E2.q
            @Override // G1.InterfaceC0891m
            public final void accept(Object obj) {
                aVarS.a((d) obj);
            }
        });
        return new f(aVarS.k());
    }

    int b();

    void c(byte[] bArr, int i10, int i11, b bVar, InterfaceC0891m interfaceC0891m);

    default void reset() {
    }
}
