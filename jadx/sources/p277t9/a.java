package p277t9;

import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends p053d9.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String str) {
        super("This device doesn't support the selected haptic type: " + str);
        n.g(str, "type");
    }
}
