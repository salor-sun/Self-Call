package L9;

import expo.modules.kotlin.exception.CodedException;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface s {

    public static final class a {
        public static void a(s sVar, CodedException codedException) {
            p026bb.n.g(codedException, "exception");
            sVar.reject(codedException.getCode(), codedException.getLocalizedMessage(), codedException.getCause());
        }

        public static void b(s sVar) {
            sVar.resolve((Object) null);
        }

        public static void c(s sVar, double d10) {
            sVar.resolve(Double.valueOf(d10));
        }

        public static void d(s sVar, float f10) {
            sVar.resolve(Float.valueOf(f10));
        }

        public static void e(s sVar, int i10) {
            sVar.resolve(Integer.valueOf(i10));
        }

        public static void f(s sVar, String str) {
            p026bb.n.g(str, "result");
            sVar.resolve((Object) str);
        }

        public static void g(s sVar, Collection collection) {
            p026bb.n.g(collection, "result");
            sVar.resolve(collection);
        }

        public static void h(s sVar, Map map) {
            p026bb.n.g(map, "result");
            sVar.resolve(map);
        }

        public static void i(s sVar, boolean z10) {
            sVar.resolve(Boolean.valueOf(z10));
        }
    }

    void a(boolean z10);

    void b();

    void c(int i10);

    void d(double d10);

    void e(float f10);

    void f(Map map);

    void g(Collection collection);

    void h(CodedException codedException);

    void reject(String str, String str2, Throwable th);

    void resolve(Object obj);

    void resolve(String str);
}
