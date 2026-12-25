package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class N2 extends S2 {
    N2() {
        super(null);
    }

    @Override // com.google.android.gms.internal.play_billing.S2
    public final void a() {
        if (!l()) {
            if (c() > 0) {
                ((O2) h(0)).a();
                throw null;
            }
            Iterator it = d().iterator();
            if (it.hasNext()) {
                android.support.v4.media.session.b.a(((Map.Entry) it.next()).getKey());
                throw null;
            }
        }
        super.a();
    }
}
