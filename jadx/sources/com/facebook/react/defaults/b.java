package com.facebook.react.defaults;

import com.facebook.react.AbstractActivityC2084q;
import com.facebook.react.C2087u;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends C2087u {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f29337f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AbstractActivityC2084q abstractActivityC2084q, String str, boolean z10) {
        super(abstractActivityC2084q, str);
        n.g(abstractActivityC2084q, "activity");
        n.g(str, "mainComponentName");
        this.f29337f = z10;
    }

    @Override // com.facebook.react.C2087u
    protected boolean isFabricEnabled() {
        return this.f29337f;
    }
}
