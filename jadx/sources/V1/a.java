package V1;

import D1.C0739v;
import p298v2.h;

/* JADX INFO: loaded from: classes.dex */
public interface a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f17591a = new C0255a();

    /* JADX INFO: renamed from: V1.a$a, reason: collision with other inner class name */
    class C0255a implements a {
        C0255a() {
        }

        @Override // V1.a
        public p228q2.a a(C0739v c0739v) {
            String str = c0739v.f3357o;
            if (str != null) {
                switch (str) {
                    case "application/vnd.dvb.ait":
                        return new p242r2.b();
                    case "application/x-icy":
                        return new p284u2.a();
                    case "application/id3":
                        return new h();
                    case "application/x-emsg":
                        return new p256s2.b();
                    case "application/x-scte35":
                        return new p326x2.c();
                }
            }
            throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
        }

        @Override // V1.a
        public boolean b(C0739v c0739v) {
            String str = c0739v.f3357o;
            return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
        }
    }

    p228q2.a a(C0739v c0739v);

    boolean b(C0739v c0739v);
}
