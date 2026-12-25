package p313w3;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p061e3.v;
import p159l3.d;

/* JADX INFO: renamed from: w3.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ComponentCallbacks2C3090a implements A, ComponentCallbacks2 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final C0609a f44899t = new C0609a(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final WeakReference f44900q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Context f44901r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f44902s;

    /* JADX INFO: renamed from: w3.a$a, reason: collision with other inner class name */
    private static final class C0609a {
        public /* synthetic */ C0609a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0609a() {
        }
    }

    public ComponentCallbacks2C3090a(v vVar) {
        this.f44900q = new WeakReference(vVar);
    }

    @Override // p313w3.A
    public synchronized void a() {
        try {
            v vVar = (v) this.f44900q.get();
            if (vVar == null) {
                b();
            } else if (this.f44901r == null) {
                Context contextA = vVar.h().a();
                this.f44901r = contextA;
                contextA.registerComponentCallbacks(this);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void b() {
        try {
            if (this.f44902s) {
                return;
            }
            this.f44902s = true;
            Context context = this.f44901r;
            if (context != null) {
                context.unregisterComponentCallbacks(this);
            }
            this.f44900q.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ComponentCallbacks
    public synchronized void onConfigurationChanged(Configuration configuration) {
        if (((v) this.f44900q.get()) == null) {
            b();
        }
    }

    @Override // android.content.ComponentCallbacks
    public synchronized void onLowMemory() {
        onTrimMemory(80);
    }

    @Override // android.content.ComponentCallbacks2
    public synchronized void onTrimMemory(int i10) {
        d dVarD;
        try {
            v vVar = (v) this.f44900q.get();
            if (vVar != null) {
                vVar.h().f();
                if (i10 >= 40) {
                    d dVarD2 = vVar.d();
                    if (dVarD2 != null) {
                        dVarD2.clear();
                    }
                } else if (i10 >= 10 && (dVarD = vVar.d()) != null) {
                    dVarD.d(dVarD.a() / ((long) 2));
                }
            } else {
                b();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
