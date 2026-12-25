package com.facebook.react.devsupport;

import android.content.Context;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.react.devsupport.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2047a extends O {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2047a(Context context, l0 l0Var, String str, boolean z10, M5.i iVar, M5.b bVar, int i10, Map map, E5.i iVar2, M5.c cVar, M5.h hVar) {
        super(context, l0Var, str, z10, iVar, bVar, i10, map, iVar2, cVar, hVar);
        p026bb.n.g(context, "applicationContext");
        p026bb.n.g(l0Var, "reactInstanceManagerHelper");
    }

    @Override // com.facebook.react.devsupport.O
    protected String j0() {
        return "Bridgeless";
    }

    @Override // M5.e
    public void x() {
        UiThreadUtil.assertOnUiThread();
        o();
        i0().d("BridgelessDevSupportManager.handleReloadJS()");
    }
}
