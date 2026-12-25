package p034c5;

import com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl;
import java.util.concurrent.ExecutorService;
import p091g5.d;
import p104h4.g;
import p105h5.n;
import p133j5.InterfaceC2578p;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f27816a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f27817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static a f27818c;

    private b() {
    }

    public static final a a(d dVar, InterfaceC2578p interfaceC2578p, n nVar, boolean z10, boolean z11, int i10, int i11, ExecutorService executorService) {
        if (!f27817b) {
            try {
                Class cls = Boolean.TYPE;
                Class cls2 = Integer.TYPE;
                Object objNewInstance = AnimatedFactoryV2Impl.class.getConstructor(d.class, InterfaceC2578p.class, n.class, cls, cls, cls2, cls2, g.class).newInstance(dVar, interfaceC2578p, nVar, Boolean.valueOf(z10), Boolean.valueOf(z11), Integer.valueOf(i10), Integer.valueOf(i11), executorService);
                p026bb.n.e(objNewInstance, "null cannot be cast to non-null type com.facebook.imagepipeline.animated.factory.AnimatedFactory");
                f27818c = (a) objNewInstance;
            } catch (Throwable unused) {
            }
            if (f27818c != null) {
                f27817b = true;
            }
        }
        return f27818c;
    }
}
