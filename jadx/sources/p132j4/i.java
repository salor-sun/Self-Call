package p132j4;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f38026a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C0494a f38027b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private C0494a f38028c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f38029d;

        /* JADX INFO: renamed from: j4.i$a$a, reason: collision with other inner class name */
        private static final class C0494a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            String f38030a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f38031b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            C0494a f38032c;

            private C0494a() {
            }
        }

        private C0494a d() {
            C0494a c0494a = new C0494a();
            this.f38028c.f38032c = c0494a;
            this.f38028c = c0494a;
            return c0494a;
        }

        private a e(String str, Object obj) {
            C0494a c0494aD = d();
            c0494aD.f38031b = obj;
            c0494aD.f38030a = (String) k.g(str);
            return this;
        }

        public a a(String str, int i10) {
            return e(str, String.valueOf(i10));
        }

        public a b(String str, Object obj) {
            return e(str, obj);
        }

        public a c(String str, boolean z10) {
            return e(str, String.valueOf(z10));
        }

        public String toString() {
            boolean z10 = this.f38029d;
            StringBuilder sb2 = new StringBuilder(32);
            sb2.append(this.f38026a);
            sb2.append('{');
            String str = "";
            for (C0494a c0494a = this.f38027b.f38032c; c0494a != null; c0494a = c0494a.f38032c) {
                Object obj = c0494a.f38031b;
                if (!z10 || obj != null) {
                    sb2.append(str);
                    String str2 = c0494a.f38030a;
                    if (str2 != null) {
                        sb2.append(str2);
                        sb2.append('=');
                    }
                    if (obj == null || !obj.getClass().isArray()) {
                        sb2.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    str = ", ";
                }
            }
            sb2.append('}');
            return sb2.toString();
        }

        private a(String str) {
            C0494a c0494a = new C0494a();
            this.f38027b = c0494a;
            this.f38028c = c0494a;
            this.f38029d = false;
            this.f38026a = (String) k.g(str);
        }
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static a b(Object obj) {
        return new a(obj.getClass().getSimpleName());
    }
}
