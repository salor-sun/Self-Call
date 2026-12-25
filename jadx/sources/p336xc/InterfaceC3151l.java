package p336xc;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: xc.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC3151l extends K0 {

    /* JADX INFO: renamed from: xc.l$a */
    public static final class a implements InterfaceC3151l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Function1 f45371a;

        public a(Function1 function1) {
            this.f45371a = function1;
        }

        @Override // p336xc.InterfaceC3151l
        public void a(Throwable th) {
            this.f45371a.c(th);
        }

        public String toString() {
            return "CancelHandler.UserSupplied[" + S.a(this.f45371a) + '@' + S.b(this) + ']';
        }
    }

    void a(Throwable th);
}
