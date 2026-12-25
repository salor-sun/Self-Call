package p313w3;

import Ma.j;
import java.util.List;
import java.util.ServiceLoader;
import kotlin.Lazy;
import p012ab.a;
import p294uc.l;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f44929a = new z();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Lazy f44930b = j.b(new a() { // from class: w3.x
        @Override // p012ab.a
        public final Object invoke() {
            return z.d();
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Lazy f44931c = j.b(new a() { // from class: w3.y
        @Override // p012ab.a
        public final Object invoke() {
            return z.c();
        }
    });

    private z() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List c() {
        return AbstractC3092c.c(l.R(l.g(ServiceLoader.load(InterfaceC3095f.class, InterfaceC3095f.class.getClassLoader()).iterator())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List d() {
        return AbstractC3092c.c(l.R(l.g(ServiceLoader.load(h.class, h.class.getClassLoader()).iterator())));
    }

    public final List e() {
        return (List) f44931c.getValue();
    }

    public final List f() {
        return (List) f44930b.getValue();
    }
}
