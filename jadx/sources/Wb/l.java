package Wb;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p251rb.H;

/* JADX INFO: loaded from: classes2.dex */
public abstract class l extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f18261b = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final l a(String str) {
            p026bb.n.g(str, "message");
            return new b(str);
        }

        private a() {
        }
    }

    public static final class b extends l {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f18262c;

        public b(String str) {
            p026bb.n.g(str, "message");
            this.f18262c = str;
        }

        @Override // Wb.g
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public p154kc.i a(H h10) {
            p026bb.n.g(h10, "module");
            return p154kc.l.d(p154kc.k.f38699y0, this.f18262c);
        }

        @Override // Wb.g
        public String toString() {
            return this.f18262c;
        }
    }

    public l() {
        super(Ma.D.f10906a);
    }

    @Override // Wb.g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Ma.D b() {
        throw new UnsupportedOperationException();
    }
}
