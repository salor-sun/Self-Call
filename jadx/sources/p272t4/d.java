package p272t4;

import p132j4.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    class a implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Throwable f43223a;

        a(Throwable th) {
            this.f43223a = th;
        }

        @Override // p132j4.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c get() {
            return d.b(this.f43223a);
        }
    }

    public static n a(Throwable th) {
        return new a(th);
    }

    public static c b(Throwable th) {
        i iVarX = i.x();
        iVarX.p(th);
        return iVarX;
    }
}
