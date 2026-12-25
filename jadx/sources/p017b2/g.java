package p017b2;

import D1.C0739v;
import E2.k;
import E2.r;
import F2.c;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public interface g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f26479a = new a();

    class a implements g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final E2.g f26480b = new E2.g();

        a() {
        }

        @Override // p017b2.g
        public k a(C0739v c0739v) {
            String str = c0739v.f3357o;
            if (str != null) {
                switch (str) {
                    case "application/x-mp4-cea-608":
                    case "application/cea-608":
                        return new F2.a(str, c0739v.f3337L, 16000L);
                    case "application/cea-708":
                        return new c(c0739v.f3337L, c0739v.f3360r);
                }
            }
            if (!this.f26480b.b(c0739v)) {
                throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
            }
            r rVarC = this.f26480b.c(c0739v);
            return new b(rVarC.getClass().getSimpleName() + "Decoder", rVarC);
        }

        @Override // p017b2.g
        public boolean b(C0739v c0739v) {
            String str = c0739v.f3357o;
            return this.f26480b.b(c0739v) || Objects.equals(str, "application/cea-608") || Objects.equals(str, "application/x-mp4-cea-608") || Objects.equals(str, "application/cea-708");
        }
    }

    k a(C0739v c0739v);

    boolean b(C0739v c0739v);
}
