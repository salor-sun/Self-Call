package p191n7;

import android.content.Context;
import android.os.Looper;
import java.util.Set;
import p177m7.C2663c;
import p205o7.InterfaceC2721d;
import p205o7.InterfaceC2728k;
import p219p7.AbstractC2796c;
import p219p7.AbstractC2807n;
import p219p7.C2797d;
import p219p7.InterfaceC2802i;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC0527a f39700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f39701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f39702c;

    /* JADX INFO: renamed from: n7.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0527a extends e {
        public f a(Context context, Looper looper, C2797d c2797d, Object obj, n7.f.a aVar, n7.f.b bVar) {
            return b(context, looper, c2797d, obj, aVar, bVar);
        }

        public f b(Context context, Looper looper, C2797d c2797d, Object obj, InterfaceC2721d interfaceC2721d, InterfaceC2728k interfaceC2728k) {
            throw new UnsupportedOperationException("buildClient must be implemented");
        }
    }

    public interface b {
    }

    public static class c {
    }

    public interface d {
    }

    public static abstract class e {
    }

    public interface f extends b {
        void a(String str);

        boolean c();

        String d();

        void e(InterfaceC2802i interfaceC2802i, Set set);

        void f();

        void g(AbstractC2796c.InterfaceC0547c interfaceC0547c);

        boolean h();

        boolean i();

        void k(AbstractC2796c.e eVar);

        Set l();

        int m();

        C2663c[] n();

        String o();

        boolean p0();
    }

    public static final class g extends c {
    }

    public a(String str, AbstractC0527a abstractC0527a, g gVar) {
        AbstractC2807n.g(abstractC0527a, "Cannot construct an Api with a null ClientBuilder");
        AbstractC2807n.g(gVar, "Cannot construct an Api with a null ClientKey");
        this.f39702c = str;
        this.f39700a = abstractC0527a;
        this.f39701b = gVar;
    }

    public final AbstractC0527a a() {
        return this.f39700a;
    }

    public final String b() {
        return this.f39702c;
    }
}
