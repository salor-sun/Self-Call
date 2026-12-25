package expo.modules.kotlin.views;

import android.view.View;
import com.facebook.react.bridge.Dynamic;
import p039ca.C1967b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f35024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C1967b f35025b;

    public a(String str, C1967b c1967b) {
        p026bb.n.g(str, "name");
        p026bb.n.g(c1967b, "type");
        this.f35024a = str;
        this.f35025b = c1967b;
    }

    public final String a() {
        return this.f35024a;
    }

    public final C1967b b() {
        return this.f35025b;
    }

    public abstract void c(Dynamic dynamic, View view, L9.c cVar);
}
