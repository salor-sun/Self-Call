package Wa;

import p083fb.c;

/* JADX INFO: loaded from: classes2.dex */
public class a extends Va.a {

    /* JADX INFO: renamed from: Wa.a$a, reason: collision with other inner class name */
    private static final class C0265a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0265a f18251a = new C0265a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Integer f18252b;

        static {
            Integer num;
            Integer num2 = null;
            try {
                Object obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
                num = obj instanceof Integer ? (Integer) obj : null;
            } catch (Throwable unused) {
            }
            if (num != null && num.intValue() > 0) {
                num2 = num;
            }
            f18252b = num2;
        }

        private C0265a() {
        }
    }

    private final boolean d(int i10) {
        Integer num = C0265a.f18252b;
        return num == null || num.intValue() >= i10;
    }

    @Override // Ua.a
    public c b() {
        return d(34) ? new p097gb.a() : super.b();
    }
}
