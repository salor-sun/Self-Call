package p181mb;

import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public interface h {

    public static final class a {
        public static void a(h hVar, Object[] objArr) {
            n.g(objArr, "args");
            if (j.a(hVar) == objArr.length) {
                return;
            }
            throw new IllegalArgumentException("Callable expects " + j.a(hVar) + " arguments, but " + objArr.length + " were provided.");
        }

        public static boolean b(h hVar) {
            return false;
        }
    }

    List a();

    Member b();

    boolean c();

    Type e();

    Object t(Object[] objArr);
}
