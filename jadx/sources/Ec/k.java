package Ec;

import Cc.AbstractC0714l;
import p336xc.J;

/* JADX INFO: loaded from: classes2.dex */
final class k extends J {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final k f4834s = new k();

    private k() {
    }

    @Override // p336xc.J
    public void V0(Qa.i iVar, Runnable runnable) {
        c.f4818y.a1(runnable, true, false);
    }

    @Override // p336xc.J
    public J X0(int i10, String str) {
        AbstractC0714l.a(i10);
        return i10 >= j.f4831d ? AbstractC0714l.b(this, str) : super.X0(i10, str);
    }

    @Override // p336xc.J
    public String toString() {
        return "Dispatchers.IO";
    }
}
