package p065e7;

import W6.h;
import Y6.i;
import Y6.o;
import Y6.t;
import Z6.e;
import Z6.m;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import p079f7.x;
import p093g7.InterfaceC2420d;
import p107h7.b;

/* JADX INFO: loaded from: classes2.dex */
public class c implements e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Logger f34613f = Logger.getLogger(t.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x f34614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f34615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f34616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InterfaceC2420d f34617d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f34618e;

    public c(Executor executor, e eVar, x xVar, InterfaceC2420d interfaceC2420d, b bVar) {
        this.f34615b = executor;
        this.f34616c = eVar;
        this.f34614a = xVar;
        this.f34617d = interfaceC2420d;
        this.f34618e = bVar;
    }

    public static /* synthetic */ Object b(c cVar, o oVar, i iVar) {
        cVar.f34617d.e0(oVar, iVar);
        cVar.f34614a.a(oVar, 1);
        return null;
    }

    public static /* synthetic */ void c(final c cVar, final o oVar, h hVar, i iVar) {
        cVar.getClass();
        try {
            m mVarA = cVar.f34616c.a(oVar.b());
            if (mVarA == null) {
                String str = String.format("Transport backend '%s' is not registered", oVar.b());
                f34613f.warning(str);
                hVar.a(new IllegalArgumentException(str));
            } else {
                final i iVarA = mVarA.a(iVar);
                cVar.f34618e.e(new b.a() { // from class: e7.b
                    @Override // h7.b.a
                    public final Object a() {
                        return c.b(this.f34610a, oVar, iVarA);
                    }
                });
                hVar.a(null);
            }
        } catch (Exception e10) {
            f34613f.warning("Error scheduling event " + e10.getMessage());
            hVar.a(e10);
        }
    }

    @Override // p065e7.e
    public void a(final o oVar, final i iVar, final h hVar) {
        this.f34615b.execute(new Runnable() { // from class: e7.a
            @Override // java.lang.Runnable
            public final void run() {
                c.c(this.f34606q, oVar, hVar, iVar);
            }
        });
    }
}
