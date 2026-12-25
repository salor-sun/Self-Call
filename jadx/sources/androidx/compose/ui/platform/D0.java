package androidx.compose.ui.platform;

import Q.AbstractC1231l;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p336xc.AbstractC3149k;

/* JADX INFO: loaded from: classes.dex */
public final class D0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final D0 f22229a = new D0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f22230b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AtomicBoolean f22231c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f22232d = 8;

    static final class a extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f22233u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f22234v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f22235w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ p364zc.g f22236x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(p364zc.g gVar, Qa.e eVar) {
            super(2, eVar);
            this.f22236x = gVar;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return new a(this.f22236x, eVar);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0037 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:19:0x0040 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:6:0x0013, B:17:0x0038, B:19:0x0040, B:14:0x002b, B:20:0x0054, B:13:0x0026), top: B:27:0x0007 }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0035 -> B:17:0x0038). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // Sa.a
        public final java.lang.Object t(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = Ra.b.e()
                int r1 = r5.f22235w
                r2 = 1
                if (r1 == 0) goto L21
                if (r1 != r2) goto L19
                java.lang.Object r1 = r5.f22234v
                zc.i r1 = (p364zc.i) r1
                java.lang.Object r3 = r5.f22233u
                zc.v r3 = (p364zc.v) r3
                Ma.r.b(r6)     // Catch: java.lang.Throwable -> L17
                goto L38
            L17:
                r6 = move-exception
                goto L5d
            L19:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L21:
                Ma.r.b(r6)
                zc.g r3 = r5.f22236x
                zc.i r6 = r3.iterator()     // Catch: java.lang.Throwable -> L17
                r1 = r6
            L2b:
                r5.f22233u = r3     // Catch: java.lang.Throwable -> L17
                r5.f22234v = r1     // Catch: java.lang.Throwable -> L17
                r5.f22235w = r2     // Catch: java.lang.Throwable -> L17
                java.lang.Object r6 = r1.a(r5)     // Catch: java.lang.Throwable -> L17
                if (r6 != r0) goto L38
                return r0
            L38:
                java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch: java.lang.Throwable -> L17
                boolean r6 = r6.booleanValue()     // Catch: java.lang.Throwable -> L17
                if (r6 == 0) goto L54
                java.lang.Object r6 = r1.next()     // Catch: java.lang.Throwable -> L17
                Ma.D r6 = (Ma.D) r6     // Catch: java.lang.Throwable -> L17
                java.util.concurrent.atomic.AtomicBoolean r6 = androidx.compose.ui.platform.D0.a()     // Catch: java.lang.Throwable -> L17
                r4 = 0
                r6.set(r4)     // Catch: java.lang.Throwable -> L17
                Q.l$a r6 = Q.AbstractC1231l.f13229e     // Catch: java.lang.Throwable -> L17
                r6.m()     // Catch: java.lang.Throwable -> L17
                goto L2b
            L54:
                Ma.D r6 = Ma.D.f10906a     // Catch: java.lang.Throwable -> L17
                r6 = 0
                p364zc.n.a(r3, r6)
                Ma.D r6 = Ma.D.f10906a
                return r6
            L5d:
                throw r6     // Catch: java.lang.Throwable -> L5e
            L5e:
                r0 = move-exception
                p364zc.n.a(r3, r6)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.D0.a.t(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(p336xc.N n10, Qa.e eVar) {
            return ((a) m(n10, eVar)).t(Ma.D.f10906a);
        }
    }

    static final class b extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ p364zc.g f22237r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(p364zc.g gVar) {
            super(1);
            this.f22237r = gVar;
        }

        public final void a(Object obj) {
            if (D0.f22231c.compareAndSet(false, true)) {
                this.f22237r.d(Ma.D.f10906a);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a(obj);
            return Ma.D.f10906a;
        }
    }

    private D0() {
    }

    public final void b() {
        if (f22230b.compareAndSet(false, true)) {
            p364zc.g gVarB = p364zc.j.b(1, null, null, 6, null);
            AbstractC3149k.d(p336xc.O.a(Q.f22317C.b()), null, null, new a(gVarB, null), 3, null);
            AbstractC1231l.f13229e.j(new b(gVarB));
        }
    }
}
