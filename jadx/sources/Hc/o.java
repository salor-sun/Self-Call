package Hc;

import Wc.C1576k;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f7092a = new o();

    private o() {
    }

    public static final String a(String str, String str2, Charset charset) {
        p026bb.n.g(str, "username");
        p026bb.n.g(str2, "password");
        p026bb.n.g(charset, "charset");
        return "Basic " + C1576k.f18363t.f(str + ':' + str2, charset).f();
    }
}
