package L9;

import Ma.D;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.View;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.uimanager.C2121q0;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import kotlin.Lazy;
import p336xc.C3134c0;
import p336xc.M;
import p336xc.N;
import p336xc.O;
import p336xc.Q0;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements Y9.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p024b9.b f8592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x f8593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v f8594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f8595d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p350yc.f f8596e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final N f8597f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final N f8598g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final N f8599h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private WeakReference f8600i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final N9.a f8601j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final N9.p f8602k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Lazy f8603l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Lazy f8604m;

    public c(r rVar, p024b9.b bVar, WeakReference weakReference) {
        p026bb.n.g(rVar, "modulesProvider");
        p026bb.n.g(bVar, "legacyModuleRegistry");
        p026bb.n.g(weakReference, "reactContextHolder");
        this.f8592a = bVar;
        this.f8593b = new x(this, weakReference);
        v vVar = new v(this);
        this.f8594c = vVar;
        HandlerThread handlerThread = new HandlerThread("expo.modules.AsyncFunctionQueue");
        handlerThread.start();
        p350yc.f fVarC = p350yc.g.c(new Handler(handlerThread.getLooper()), null, 1, null);
        this.f8596e = fVarC;
        this.f8597f = O.a(C3134c0.b().R0(Q0.b(null, 1, null)).R0(new M("expo.modules.BackgroundCoroutineScope")));
        this.f8598g = O.a(fVarC.R0(Q0.b(null, 1, null)).R0(new M("expo.modules.AsyncFunctionQueue")));
        this.f8599h = O.a(C3134c0.c().R0(Q0.b(null, 1, null)).R0(new M("expo.modules.MainQueue")));
        N9.a aVar = new N9.a(this);
        this.f8601j = aVar;
        this.f8602k = new N9.p(aVar);
        Object obj = weakReference.get();
        if (obj == null) {
            throw new IllegalArgumentException("The app context should be created with valid react context.");
        }
        ReactApplicationContext reactApplicationContext = (ReactApplicationContext) obj;
        reactApplicationContext.addLifecycleEventListener(vVar);
        reactApplicationContext.addActivityEventListener(vVar);
        z().I(new Q9.f());
        z().I(new Q9.d());
        bVar.e(new Q9.c());
        bVar.e(new Q9.a(reactApplicationContext));
        z().H(rVar);
        e.a().c("✅ AppContext was initialized");
        this.f8603l = Ma.j.b(new p012ab.a() { // from class: L9.a
            @Override // p012ab.a
            public final Object invoke() {
                return c.f(this.f8590q);
            }
        });
        this.f8604m = Ma.j.b(new p012ab.a() { // from class: L9.b
            @Override // p012ab.a
            public final Object invoke() {
                return c.C(this.f8591q);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p095g9.d C(c cVar) {
        Object next;
        Iterator it = cVar.f8593b.h().x().values().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((p) next).g() instanceof Q9.d));
        p pVar = (p) next;
        W9.c cVarG = pVar != null ? pVar.g() : null;
        if (!(cVarG instanceof Q9.d)) {
            cVarG = null;
        }
        Q9.d dVar = (Q9.d) cVarG;
        if (dVar != null) {
            return dVar.getLogger();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Q9.d f(c cVar) {
        Object next;
        W9.c cVarG;
        Iterator it = cVar.f8593b.h().x().values().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            cVarG = ((p) next).g();
        } while (!(cVarG != null ? cVarG instanceof Q9.d : true));
        p pVar = (p) next;
        W9.c cVarG2 = pVar != null ? pVar.g() : null;
        return (Q9.d) (cVarG2 instanceof Q9.d ? cVarG2 : null);
    }

    private final H9.a k() {
        Object objB;
        try {
            objB = s().b(H9.a.class);
        } catch (Exception unused) {
            objB = null;
        }
        return (H9.a) objB;
    }

    public final Activity A() throws T9.h {
        Activity currentActivity;
        p067e9.a aVarI = i();
        if (aVarI == null || (currentActivity = aVarI.a()) == null) {
            Context contextY = y();
            ReactApplicationContext reactApplicationContext = contextY instanceof ReactApplicationContext ? (ReactApplicationContext) contextY : null;
            currentActivity = reactApplicationContext != null ? reactApplicationContext.getCurrentActivity() : null;
        }
        if (currentActivity != null) {
            return currentActivity;
        }
        throw new T9.h();
    }

    public final void B() {
        this.f8593b.j();
    }

    public final void D(Activity activity, int i10, int i11, Intent intent) {
        p026bb.n.g(activity, "activity");
        this.f8601j.f(i10, i11, intent);
        this.f8593b.h().E(S9.f.ON_ACTIVITY_RESULT, activity, new S9.k(i10, i11, intent));
    }

    public final void E() {
        p018b3.a.c("[ExpoModulesCore] AppContext.onCreate");
        try {
            r().h().F();
            D d10 = D.f10906a;
        } finally {
            p018b3.a.f();
        }
    }

    public final void F() {
        p018b3.a.c("[ExpoModulesCore] AppContext.onDestroy");
        try {
            ReactApplicationContext reactApplicationContext = (ReactApplicationContext) r().g().get();
            if (reactApplicationContext != null) {
                reactApplicationContext.removeLifecycleEventListener(this.f8594c);
            }
            r().h().B(S9.f.MODULE_DESTROY);
            r().h().o();
            O.c(v(), new p053d9.c(null, 1, null));
            O.c(u(), new p053d9.c(null, 1, null));
            O.c(l(), new p053d9.c(null, 1, null));
            r().a();
            e.a().c("✅ AppContext was destroyed");
            D d10 = D.f10906a;
        } finally {
            p018b3.a.f();
        }
    }

    public final void G() {
        Activity activityA = a();
        if (activityA != null) {
            if (!(activityA instanceof androidx.appcompat.app.c)) {
                Activity activityA2 = a();
                throw new IllegalStateException(("Current Activity is of incorrect class, expected AppCompatActivity, received " + (activityA2 != null ? activityA2.getLocalClassName() : null)).toString());
            }
            this.f8601j.g((androidx.appcompat.app.c) activityA);
        }
        this.f8593b.h().B(S9.f.ACTIVITY_DESTROYS);
        this.f8595d = true;
    }

    public final void H() {
        this.f8593b.h().B(S9.f.ACTIVITY_ENTERS_BACKGROUND);
    }

    public final void I() {
        Activity activityA = a();
        if (activityA == null) {
            return;
        }
        if (activityA instanceof androidx.appcompat.app.c) {
            if (this.f8595d) {
                this.f8595d = false;
                this.f8593b.h().J();
            }
            this.f8601j.h((androidx.appcompat.app.c) activityA);
            this.f8593b.h().B(S9.f.ACTIVITY_ENTERS_FOREGROUND);
            return;
        }
        Activity activityA2 = a();
        throw new IllegalStateException(("Current Activity is of incorrect class, expected AppCompatActivity, received " + (activityA2 != null ? activityA2.getLocalClassName() : null)).toString());
    }

    public final void J(Intent intent) {
        this.f8593b.h().C(S9.f.ON_NEW_INTENT, intent);
    }

    public final void K() {
        this.f8593b.h().B(S9.f.ON_USER_LEAVES_ACTIVITY);
    }

    public final void L(WeakReference weakReference) {
        this.f8600i = weakReference;
    }

    @Override // Y9.b
    public Activity a() {
        Activity activityA;
        p067e9.a aVarI = i();
        if (aVarI != null && (activityA = aVarI.a()) != null) {
            return activityA;
        }
        Context contextY = y();
        ReactApplicationContext reactApplicationContext = contextY instanceof ReactApplicationContext ? (ReactApplicationContext) contextY : null;
        if (reactApplicationContext != null) {
            return reactApplicationContext.getCurrentActivity();
        }
        return null;
    }

    public final void e() throws T9.g {
        y yVar = y.f8652a;
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            return;
        }
        String name = Thread.currentThread().getName();
        p026bb.n.f(name, "getName(...)");
        String name2 = Looper.getMainLooper().getThread().getName();
        p026bb.n.f(name2, "getName(...)");
        throw new T9.g(name, name2);
    }

    public final S9.b g(W9.c cVar) {
        Object objB;
        p026bb.n.g(cVar, "module");
        try {
            objB = s().b(p081f9.a.class);
        } catch (Exception unused) {
            objB = null;
        }
        p081f9.a aVar = (p081f9.a) objB;
        if (aVar == null) {
            return null;
        }
        p pVarQ = this.f8593b.h().q(cVar);
        if (pVarQ != null) {
            return new S9.i(pVarQ, aVar, this.f8593b.g());
        }
        throw new IllegalArgumentException("Cannot create an event emitter for the module that isn't present in the module registry.");
    }

    public final View h(int i10) {
        ReactApplicationContext reactApplicationContext = (ReactApplicationContext) this.f8593b.g().get();
        if (reactApplicationContext == null) {
            return null;
        }
        UIManager uIManagerI = C2121q0.i(reactApplicationContext, i10);
        View viewResolveView = uIManagerI != null ? uIManagerI.resolveView(i10) : null;
        if (viewResolveView != null) {
            return viewResolveView;
        }
        return null;
    }

    public final p067e9.a i() {
        Object objB;
        try {
            objB = s().b(p067e9.a.class);
        } catch (Exception unused) {
            objB = null;
        }
        return (p067e9.a) objB;
    }

    public final N9.p j() {
        return this.f8602k;
    }

    public final N l() {
        return this.f8597f;
    }

    public final File m() throws p053d9.g {
        File fileA;
        H9.a aVarK = k();
        if (aVarK == null || (fileA = aVarK.a()) == null) {
            throw new p053d9.g("expo.modules.interfaces.filesystem.AppDirectories");
        }
        return fileA;
    }

    public final S9.b n() {
        Object objB;
        try {
            objB = s().b(p081f9.a.class);
        } catch (Exception unused) {
            objB = null;
        }
        p081f9.a aVar = (p081f9.a) objB;
        if (aVar == null) {
            return null;
        }
        return new S9.h(aVar, this.f8593b.g());
    }

    public final G9.a o() {
        Object objB;
        try {
            objB = s().b(G9.a.class);
        } catch (Exception unused) {
            objB = null;
        }
        return (G9.a) objB;
    }

    public final Q9.d p() {
        return (Q9.d) this.f8603l.getValue();
    }

    public final H9.b q() {
        Object objB;
        try {
            objB = s().b(H9.b.class);
        } catch (Exception unused) {
            objB = null;
        }
        return (H9.b) objB;
    }

    public final x r() {
        return this.f8593b;
    }

    public final p024b9.b s() {
        return this.f8592a;
    }

    public final WeakReference t() {
        return this.f8600i;
    }

    public final N u() {
        return this.f8599h;
    }

    public final N v() {
        return this.f8598g;
    }

    public final I9.a w() {
        Object objB;
        try {
            objB = s().b(I9.a.class);
        } catch (Exception unused) {
            objB = null;
        }
        return (I9.a) objB;
    }

    public final File x() throws p053d9.g {
        File fileB;
        H9.a aVarK = k();
        if (aVarK == null || (fileB = aVarK.b()) == null) {
            throw new p053d9.g("expo.modules.interfaces.filesystem.AppDirectories");
        }
        return fileB;
    }

    public final Context y() {
        return (ReactApplicationContext) this.f8593b.g().get();
    }

    public final q z() {
        return this.f8593b.h();
    }
}
