package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C2234o0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final C2234o0 f31733b = new C2234o0(new a("Failure occurred while trying to finish a future."));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Throwable f31734a;

    /* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.o0$a */
    class a extends Throwable {
        a(String str) {
            super("Failure occurred while trying to finish a future.");
        }

        @Override // java.lang.Throwable
        public final Throwable fillInStackTrace() {
            return this;
        }
    }

    C2234o0(Throwable th) {
        th.getClass();
        this.f31734a = th;
    }
}
