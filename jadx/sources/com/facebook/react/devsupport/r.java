package com.facebook.react.devsupport;

import android.content.Context;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class r implements S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a f29508a = new a(null);

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Override // com.facebook.react.devsupport.S
    public M5.e a(Context context, l0 l0Var, String str, boolean z10, M5.i iVar, M5.b bVar, int i10, Map map, E5.i iVar2, M5.c cVar, M5.h hVar) {
        p026bb.n.g(context, "applicationContext");
        p026bb.n.g(l0Var, "reactInstanceManagerHelper");
        if (!z10) {
            return new t0();
        }
        try {
            String str2 = "com.facebook.react.devsupport.BridgeDevSupportManager";
            p026bb.n.f(str2, "toString(...)");
            Object objNewInstance = Class.forName(str2).getConstructor(Context.class, l0.class, String.class, Boolean.TYPE, M5.i.class, M5.b.class, Integer.TYPE, Map.class, E5.i.class, M5.c.class, M5.h.class).newInstance(context, l0Var, str, Boolean.TRUE, iVar, bVar, Integer.valueOf(i10), map, iVar2, cVar, hVar);
            p026bb.n.e(objNewInstance, "null cannot be cast to non-null type com.facebook.react.devsupport.interfaces.DevSupportManager");
            return (M5.e) objNewInstance;
        } catch (Exception unused) {
            return new k0(context);
        }
    }

    @Override // com.facebook.react.devsupport.S
    public M5.e b(Context context, l0 l0Var, String str, boolean z10, M5.i iVar, M5.b bVar, int i10, Map map, E5.i iVar2, M5.c cVar, M5.h hVar, boolean z11) {
        p026bb.n.g(context, "applicationContext");
        p026bb.n.g(l0Var, "reactInstanceManagerHelper");
        if (I5.a.f7556e) {
            return new k0(context);
        }
        return z11 ? new C2047a(context, l0Var, str, z10, iVar, bVar, i10, map, iVar2, cVar, hVar) : new t0();
    }
}
