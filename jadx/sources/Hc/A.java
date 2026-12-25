package Hc;

import java.io.IOException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public enum A {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC("quic");


    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f6775r = new a(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f6783q;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final A a(String str) throws IOException {
            p026bb.n.g(str, "protocol");
            A a10 = A.HTTP_1_0;
            if (p026bb.n.c(str, a10.f6783q)) {
                return a10;
            }
            A a11 = A.HTTP_1_1;
            if (p026bb.n.c(str, a11.f6783q)) {
                return a11;
            }
            A a12 = A.H2_PRIOR_KNOWLEDGE;
            if (p026bb.n.c(str, a12.f6783q)) {
                return a12;
            }
            A a13 = A.HTTP_2;
            if (p026bb.n.c(str, a13.f6783q)) {
                return a13;
            }
            A a14 = A.SPDY_3;
            if (p026bb.n.c(str, a14.f6783q)) {
                return a14;
            }
            A a15 = A.QUIC;
            if (p026bb.n.c(str, a15.f6783q)) {
                return a15;
            }
            throw new IOException("Unexpected protocol: " + str);
        }

        private a() {
        }
    }

    A(String str) {
        this.f6783q = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f6783q;
    }
}
