package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
public abstract class G4 {
    public static O0 a(D4 d10) {
        B4 b10 = new B4();
        F4 f10 = new F4(b10);
        b10.f31471b = f10;
        b10.f31470a = d10.getClass();
        try {
            b10.f31470a = d10.a(b10);
            return f10;
        } catch (Exception e10) {
            f10.b(e10);
            return f10;
        }
    }
}
