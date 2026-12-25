package p209ob;

import Ma.j;
import Ma.m;
import Na.AbstractC1199u;
import java.util.ServiceLoader;
import kotlin.Lazy;
import p026bb.n;
import p251rb.H;
import p251rb.O;
import p279tb.c;

/* JADX INFO: loaded from: classes2.dex */
public interface b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f40784a = a.f40785a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f40785a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Lazy f40786b = j.a(m.PUBLICATION, p209ob.a.f40783q);

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final b a() {
            ServiceLoader serviceLoaderLoad = ServiceLoader.load(b.class, b.class.getClassLoader());
            n.d(serviceLoaderLoad);
            b bVar = (b) AbstractC1199u.k0(serviceLoaderLoad);
            if (bVar != null) {
                return bVar;
            }
            throw new IllegalStateException("No BuiltInsLoader implementation was found. Please ensure that the META-INF/services/ is not stripped from your application and that the Java virtual machine is not running under a security manager");
        }

        public final b c() {
            return (b) f40786b.getValue();
        }
    }

    O a(p112hc.n nVar, H h10, Iterable iterable, c cVar, p279tb.a aVar, boolean z10);
}
