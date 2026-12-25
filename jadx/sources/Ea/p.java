package Ea;

import expo.modules.quickactions.ActionObject;

/* JADX INFO: loaded from: classes2.dex */
public final class p implements p067e9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f4633a = new p();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ActionObject f4634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Number f4635c;

    private p() {
    }

    public final ActionObject a() {
        return f4634b;
    }

    public final Number b() {
        return f4635c;
    }

    public final void c(ActionObject actionObject) {
        f4634b = actionObject;
    }

    public final void d(Number number) {
        f4635c = number;
    }

    @Override // p067e9.l
    public String getName() {
        return "QuickActions";
    }
}
