package p205o7;

import A7.f;
import A7.g;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.v4.media.session.b;
import android.util.Log;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.util.e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import p177m7.C2661a;
import p177m7.i;
import p219p7.AbstractC2801h;
import p219p7.C2805l;
import p219p7.C2808o;
import p219p7.C2809p;
import p219p7.C2810q;
import p219p7.D;
import p219p7.InterfaceC2811s;
import p219p7.r;
import p225q.C2857b;
import p303v7.h;

/* JADX INFO: renamed from: o7.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2722e implements Handler.Callback {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final Status f40604F = new Status(4, "Sign-out occurred while this API call was in progress.");

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final Status f40605G = new Status(4, "The user must be signed in to make this API call.");

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final Object f40606H = new Object();

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static C2722e f40607I;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final Handler f40611D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private volatile boolean f40612E;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private C2810q f40615s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private InterfaceC2811s f40616t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Context f40617u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final i f40618v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final D f40619w;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f40613q = 10000;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f40614r = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final AtomicInteger f40620x = new AtomicInteger(1);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final AtomicInteger f40621y = new AtomicInteger(0);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Map f40622z = new ConcurrentHashMap(5, 0.75f, 1);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private C2734q f40608A = null;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final Set f40609B = new C2857b();

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final Set f40610C = new C2857b();

    private C2722e(Context context, Looper looper, i iVar) {
        this.f40612E = true;
        this.f40617u = context;
        h hVar = new h(looper, this);
        this.f40611D = hVar;
        this.f40618v = iVar;
        this.f40619w = new D(iVar);
        if (e.a(context)) {
            this.f40612E = false;
        }
        hVar.sendMessage(hVar.obtainMessage(6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Status f(C2719b c2719b, C2661a c2661a) {
        return new Status(c2661a, "API: " + c2719b.b() + " is not available on this device. Connection failed with: " + String.valueOf(c2661a));
    }

    private final C2741y g(p191n7.e eVar) {
        Map map = this.f40622z;
        C2719b c2719bE = eVar.e();
        C2741y c2741y = (C2741y) map.get(c2719bE);
        if (c2741y == null) {
            c2741y = new C2741y(this, eVar);
            this.f40622z.put(c2719bE, c2741y);
        }
        if (c2741y.a()) {
            this.f40610C.add(c2719bE);
        }
        c2741y.E();
        return c2741y;
    }

    private final InterfaceC2811s h() {
        if (this.f40616t == null) {
            this.f40616t = r.a(this.f40617u);
        }
        return this.f40616t;
    }

    private final void i() {
        C2810q c2810q = this.f40615s;
        if (c2810q != null) {
            if (c2810q.a() > 0 || d()) {
                h().a(c2810q);
            }
            this.f40615s = null;
        }
    }

    private final void j(g gVar, int i10, p191n7.e eVar) {
        H hB;
        if (i10 == 0 || (hB = H.b(this, i10, eVar.e())) == null) {
            return;
        }
        f fVarA = gVar.a();
        final Handler handler = this.f40611D;
        handler.getClass();
        fVarA.b(new Executor() { // from class: o7.s
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                handler.post(runnable);
            }
        }, hB);
    }

    public static C2722e t(Context context) {
        C2722e c2722e;
        synchronized (f40606H) {
            try {
                if (f40607I == null) {
                    f40607I = new C2722e(context.getApplicationContext(), AbstractC2801h.b().getLooper(), i.k());
                }
                c2722e = f40607I;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c2722e;
    }

    final void A(C2805l c2805l, int i10, long j10, int i11) {
        this.f40611D.sendMessage(this.f40611D.obtainMessage(18, new I(c2805l, i10, j10, i11)));
    }

    public final void B(C2661a c2661a, int i10) {
        if (e(c2661a, i10)) {
            return;
        }
        Handler handler = this.f40611D;
        handler.sendMessage(handler.obtainMessage(5, i10, 0, c2661a));
    }

    public final void C() {
        Handler handler = this.f40611D;
        handler.sendMessage(handler.obtainMessage(3));
    }

    public final void D(p191n7.e eVar) {
        Handler handler = this.f40611D;
        handler.sendMessage(handler.obtainMessage(7, eVar));
    }

    public final void a(C2734q c2734q) {
        synchronized (f40606H) {
            try {
                if (this.f40608A != c2734q) {
                    this.f40608A = c2734q;
                    this.f40609B.clear();
                }
                this.f40609B.addAll(c2734q.t());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final void b(C2734q c2734q) {
        synchronized (f40606H) {
            try {
                if (this.f40608A == c2734q) {
                    this.f40608A = null;
                    this.f40609B.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final boolean d() {
        if (this.f40614r) {
            return false;
        }
        C2809p c2809pA = C2808o.b().a();
        if (c2809pA != null && !c2809pA.c()) {
            return false;
        }
        int iA = this.f40619w.a(this.f40617u, 203400000);
        return iA == -1 || iA == 0;
    }

    final boolean e(C2661a c2661a, int i10) {
        return this.f40618v.u(this.f40617u, c2661a, i10);
    }

    /* JADX WARN: Code duplicated, block: B:61:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:63:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:64:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:65:0x01ff  */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x01c1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:65:0x01ff, please report this as an issue */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i10 = message.what;
        C2741y c2741y = null;
        switch (i10) {
            case 1:
                this.f40613q = true == ((Boolean) message.obj).booleanValue() ? 10000L : 300000L;
                this.f40611D.removeMessages(12);
                for (C2719b c2719b : this.f40622z.keySet()) {
                    Handler handler = this.f40611D;
                    handler.sendMessageDelayed(handler.obtainMessage(12, c2719b), this.f40613q);
                }
                return true;
            case 2:
                b.a(message.obj);
                throw null;
            case 3:
                for (C2741y c2741y2 : this.f40622z.values()) {
                    c2741y2.D();
                    c2741y2.E();
                }
                return true;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 8:
            case 13:
                J j10 = (J) message.obj;
                C2741y c2741yG = (C2741y) this.f40622z.get(j10.f40557c.e());
                if (c2741yG == null) {
                    c2741yG = g(j10.f40557c);
                }
                if (!c2741yG.a() || this.f40621y.get() == j10.f40556b) {
                    c2741yG.F(j10.f40555a);
                } else {
                    j10.f40555a.a(f40604F);
                    c2741yG.K();
                }
                return true;
            case 5:
                int i11 = message.arg1;
                C2661a c2661a = (C2661a) message.obj;
                for (C2741y c2741y3 : this.f40622z.values()) {
                    if (c2741y3.p() == i11) {
                        c2741y = c2741y3;
                        if (c2741y != null) {
                            Log.wtf("GoogleApiManager", "Could not find API instance " + i11 + " while trying to fail enqueued calls.", new Exception());
                        } else if (c2661a.b() == 13) {
                            c2741y.e(new Status(17, "Error resolution was canceled by the user, original error message: " + this.f40618v.d(c2661a.b()) + ": " + c2661a.c()));
                        } else {
                            c2741y.e(f(c2741y.f40648d, c2661a));
                        }
                        return true;
                    }
                }
                if (c2741y != null) {
                    Log.wtf("GoogleApiManager", "Could not find API instance " + i11 + " while trying to fail enqueued calls.", new Exception());
                } else if (c2661a.b() == 13) {
                    c2741y.e(new Status(17, "Error resolution was canceled by the user, original error message: " + this.f40618v.d(c2661a.b()) + ": " + c2661a.c()));
                } else {
                    c2741y.e(f(c2741y.f40648d, c2661a));
                }
                return true;
            case 6:
                if (this.f40617u.getApplicationContext() instanceof Application) {
                    ComponentCallbacks2C2720c.c((Application) this.f40617u.getApplicationContext());
                    ComponentCallbacks2C2720c.b().a(new C2736t(this));
                    if (!ComponentCallbacks2C2720c.b().e(true)) {
                        this.f40613q = 300000L;
                    }
                }
                return true;
            case 7:
                g((p191n7.e) message.obj);
                return true;
            case 9:
                if (this.f40622z.containsKey(message.obj)) {
                    ((C2741y) this.f40622z.get(message.obj)).J();
                }
                return true;
            case 10:
                Iterator it = this.f40610C.iterator();
                while (it.hasNext()) {
                    C2741y c2741y4 = (C2741y) this.f40622z.remove((C2719b) it.next());
                    if (c2741y4 != null) {
                        c2741y4.K();
                    }
                }
                this.f40610C.clear();
                return true;
            case 11:
                if (this.f40622z.containsKey(message.obj)) {
                    ((C2741y) this.f40622z.get(message.obj)).L();
                }
                return true;
            case 12:
                if (this.f40622z.containsKey(message.obj)) {
                    ((C2741y) this.f40622z.get(message.obj)).b();
                }
                return true;
            case 14:
                b.a(message.obj);
                throw null;
            case 15:
                A a10 = (A) message.obj;
                if (this.f40622z.containsKey(a10.f40533a)) {
                    C2741y.B((C2741y) this.f40622z.get(a10.f40533a), a10);
                }
                return true;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                A a11 = (A) message.obj;
                if (this.f40622z.containsKey(a11.f40533a)) {
                    C2741y.C((C2741y) this.f40622z.get(a11.f40533a), a11);
                }
                return true;
            case 17:
                i();
                return true;
            case 18:
                I i12 = (I) message.obj;
                if (i12.f40553c == 0) {
                    h().a(new C2810q(i12.f40552b, Arrays.asList(i12.f40551a)));
                } else {
                    C2810q c2810q = this.f40615s;
                    if (c2810q != null) {
                        List listB = c2810q.b();
                        if (c2810q.a() != i12.f40552b || (listB != null && listB.size() >= i12.f40554d)) {
                            this.f40611D.removeMessages(17);
                            i();
                        } else {
                            this.f40615s.c(i12.f40551a);
                        }
                    }
                    if (this.f40615s == null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(i12.f40551a);
                        this.f40615s = new C2810q(i12.f40552b, arrayList);
                        Handler handler2 = this.f40611D;
                        handler2.sendMessageDelayed(handler2.obtainMessage(17), i12.f40553c);
                    }
                }
                return true;
            case 19:
                this.f40614r = false;
                return true;
            default:
                Log.w("GoogleApiManager", "Unknown message id: " + i10);
                return false;
        }
    }

    public final int k() {
        return this.f40620x.getAndIncrement();
    }

    final C2741y s(C2719b c2719b) {
        return (C2741y) this.f40622z.get(c2719b);
    }

    public final void z(p191n7.e eVar, int i10, AbstractC2731n abstractC2731n, g gVar, InterfaceC2730m interfaceC2730m) {
        j(gVar, abstractC2731n.d(), eVar);
        this.f40611D.sendMessage(this.f40611D.obtainMessage(4, new J(new S(i10, abstractC2731n, gVar, interfaceC2730m), this.f40621y.get(), eVar)));
    }
}
