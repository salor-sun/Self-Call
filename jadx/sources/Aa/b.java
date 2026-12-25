package Aa;

import android.os.Environment;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p308vc.o;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f475b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f476a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ String b(a aVar, String str, String str2, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                str2 = null;
            }
            return aVar.a(str, str2);
        }

        public final String a(String str, String str2) {
            String strK = Aa.a.k(str);
            if (str2 == null) {
                return b.b(strK + "/");
            }
            return b.b(strK + "/" + str2 + "/");
        }

        private a() {
        }
    }

    private /* synthetic */ b(String str) {
        this.f476a = str;
    }

    public static final /* synthetic */ b a(String str) {
        return new b(str);
    }

    public static String b(String str) {
        n.g(str, "value");
        if (new o("^[\\w-]+(/[\\w-]+)*/$").d(str)) {
            return str;
        }
        throw new IllegalArgumentException(("Invalid relative path: " + str).toString());
    }

    public static boolean c(String str, Object obj) {
        return (obj instanceof b) && n.c(str, ((b) obj).g());
    }

    public static int d(String str) {
        return str.hashCode();
    }

    public static final String e(String str) {
        return Environment.getExternalStorageDirectory().getAbsolutePath() + "/" + str + "/";
    }

    public static String f(String str) {
        return "RelativePath(value=" + str + ")";
    }

    public boolean equals(Object obj) {
        return c(this.f476a, obj);
    }

    public final /* synthetic */ String g() {
        return this.f476a;
    }

    public int hashCode() {
        return d(this.f476a);
    }

    public String toString() {
        return f(this.f476a);
    }
}
