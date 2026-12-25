package com.lalstef.p042selfcall.panicgesture;

import L9.s;
import Ma.D;
import Ma.v;
import Na.O;
import U9.r;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.Build;
import com.facebook.react.bridge.BaseJavaModule;
import com.swmansion.reanimated.BuildConfig;
import java.util.Map;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.E;
import p026bb.n;
import p039ca.C1967b;
import p039ca.C1969d;
import p039ca.P;
import p039ca.X;
import p039ca.Y;
import p039ca.a0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00052\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/lalstef/selfcall/panicgesture/a;", "LW9/c;", "<init>", "()V", "LW9/e;", "d", "()LW9/e;", "a", "panic-gesture_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class a extends W9.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final C0434a f33212d = new C0434a(null);

    /* JADX INFO: renamed from: com.lalstef.selfcall.panicgesture.a$a, reason: collision with other inner class name */
    private static final class C0434a {
        public /* synthetic */ C0434a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0434a() {
        }
    }

    static final class b implements Function1 {
        b() {
        }

        public final void a(boolean z10) {
            a.this.j("onArmedChanged", O.f(v.a("armed", Boolean.valueOf(z10))));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a(((Boolean) obj).booleanValue());
            return D.f10906a;
        }
    }

    static final class c implements Consumer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s f33214a;

        c(s sVar) {
            this.f33214a = sVar;
        }

        @Override // java.util.function.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Integer num) {
            s sVar = this.f33214a;
            n.d(num);
            sVar.c(num.intValue());
        }
    }

    public static final class d implements Function2 {
        public d() {
        }

        public final void a(Object[] objArr, s sVar) {
            n.g(objArr, "<unused var>");
            n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
            Context contextY = a.this.a().y();
            if (contextY == null || Build.VERSION.SDK_INT < 33) {
                sVar.c(-1);
                return;
            }
            try {
                p304v8.b.a(contextY.getSystemService(p304v8.a.a())).requestAddTileService(new ComponentName(contextY, (Class<?>) PanicTileService.class), contextY.getString(p304v8.i.f44625g), Icon.createWithResource(contextY, p304v8.h.f44618a), contextY.getMainExecutor(), new c(sVar));
            } catch (Throwable unused) {
                sVar.c(-1);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((Object[]) obj, (s) obj2);
            return D.f10906a;
        }
    }

    public static final class e implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final e f33216q = new e();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return E.m(s.class);
        }
    }

    public static final class f implements Function1 {
        public f() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "<destruct>");
            s sVar = (s) objArr[0];
            Context contextY = a.this.a().y();
            if (contextY == null || Build.VERSION.SDK_INT < 33) {
                sVar.c(-1);
            } else {
                try {
                    p304v8.b.a(contextY.getSystemService(p304v8.a.a())).requestAddTileService(new ComponentName(contextY, (Class<?>) PanicTileService.class), contextY.getString(p304v8.i.f44625g), Icon.createWithResource(contextY, p304v8.h.f44618a), contextY.getMainExecutor(), new c(sVar));
                } catch (Throwable unused) {
                    sVar.c(-1);
                }
            }
            return D.f10906a;
        }
    }

    public static final class g implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final g f33218q = new g();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return E.m(Boolean.TYPE);
        }
    }

    public static final class h implements Function1 {
        public h() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "<destruct>");
            boolean zBooleanValue = ((Boolean) objArr[0]).booleanValue();
            Context contextY = a.this.a().y();
            if (contextY == null) {
                return null;
            }
            PanicGestureService.INSTANCE.h(contextY, zBooleanValue);
            return null;
        }
    }

    public static final class i implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            return Boolean.valueOf(PanicGestureService.INSTANCE.c());
        }
    }

    public static final class j implements Function1 {
        public j() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            Context contextY = a.this.a().y();
            if (contextY == null) {
                return null;
            }
            V0.b.m(contextY, new Intent(contextY, (Class<?>) PanicGestureService.class));
            return null;
        }
    }

    public static final class k implements Function1 {
        public k() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            Context contextY = a.this.a().y();
            if (contextY == null) {
                return null;
            }
            contextY.startService(new Intent(contextY, (Class<?>) PanicGestureService.class).setAction("com.lalstef.selfcall.panicgesture.DISARM"));
            return null;
        }
    }

    public static final class l implements p012ab.a {
        public l() {
        }

        public final void a() {
            PanicGestureService.INSTANCE.g(a.this.new b());
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return D.f10906a;
        }
    }

    public static final class m implements p012ab.a {
        public final void a() {
            PanicGestureService.INSTANCE.g(null);
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return D.f10906a;
        }
    }

    @Override // W9.c
    public W9.e d() {
        U9.a nVar;
        U9.a fVar;
        p018b3.a.c("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            W9.d dVar = new W9.d(this);
            dVar.u("PanicGesture");
            dVar.g("onArmedChanged");
            Map mapY = dVar.y();
            S9.f fVar2 = S9.f.MODULE_CREATE;
            mapY.put(fVar2, new S9.a(fVar2, new l()));
            Map mapY2 = dVar.y();
            S9.f fVar3 = S9.f.MODULE_DESTROY;
            mapY2.put(fVar3, new S9.a(fVar3, new m()));
            C1967b[] c1967bArr = new C1967b[0];
            Y y10 = Y.f27864a;
            X x10 = (X) y10.a().get(E.b(Object.class));
            if (x10 == null) {
                x10 = new X(E.b(Object.class));
                y10.a().put(E.b(Object.class), x10);
            }
            dVar.s().put("isArmed", new r("isArmed", c1967bArr, x10, new i()));
            a0 a0VarP = dVar.p();
            C1969d c1969d = C1969d.f27873a;
            p125ib.d dVarB = E.b(Boolean.class);
            Boolean bool = Boolean.FALSE;
            C1967b c1967b = (C1967b) c1969d.a().get(new Pair(dVarB, bool));
            if (c1967b == null) {
                c1967b = new C1967b(new P(E.b(Boolean.class), false, g.f33218q), a0VarP);
            }
            C1967b[] c1967bArr2 = {c1967b};
            X x11 = (X) y10.a().get(E.b(Void.class));
            if (x11 == null) {
                x11 = new X(E.b(Void.class));
                y10.a().put(E.b(Void.class), x11);
            }
            dVar.s().put("setConfigured", new r("setConfigured", c1967bArr2, x11, new h()));
            C1967b[] c1967bArr3 = new C1967b[0];
            X x12 = (X) y10.a().get(E.b(Object.class));
            if (x12 == null) {
                x12 = new X(E.b(Object.class));
                y10.a().put(E.b(Object.class), x12);
            }
            dVar.s().put("arm", new r("arm", c1967bArr3, x12, new j()));
            C1967b[] c1967bArr4 = new C1967b[0];
            X x13 = (X) y10.a().get(E.b(Object.class));
            if (x13 == null) {
                x13 = new X(E.b(Object.class));
                y10.a().put(E.b(Object.class), x13);
            }
            dVar.s().put("disarm", new r("disarm", c1967bArr4, x13, new k()));
            if (n.c(s.class, s.class)) {
                fVar = new U9.f("requestAddTile", new C1967b[0], new d());
            } else {
                a0 a0VarP2 = dVar.p();
                C1967b c1967b2 = (C1967b) c1969d.a().get(new Pair(E.b(s.class), bool));
                if (c1967b2 == null) {
                    c1967b2 = new C1967b(new P(E.b(s.class), false, e.f33216q), a0VarP2);
                }
                C1967b[] c1967bArr5 = {c1967b2};
                f fVar4 = new f();
                if (n.c(D.class, Integer.TYPE)) {
                    nVar = new U9.l("requestAddTile", c1967bArr5, fVar4);
                } else if (n.c(D.class, Boolean.TYPE)) {
                    nVar = new U9.h("requestAddTile", c1967bArr5, fVar4);
                } else if (n.c(D.class, Double.TYPE)) {
                    nVar = new U9.i("requestAddTile", c1967bArr5, fVar4);
                } else if (n.c(D.class, Float.TYPE)) {
                    nVar = new U9.j("requestAddTile", c1967bArr5, fVar4);
                } else {
                    nVar = n.c(D.class, String.class) ? new U9.n("requestAddTile", c1967bArr5, fVar4) : new U9.s("requestAddTile", c1967bArr5, fVar4);
                }
                fVar = nVar;
            }
            dVar.n().put("requestAddTile", fVar);
            return dVar.w();
        } finally {
            p018b3.a.f();
        }
    }
}
