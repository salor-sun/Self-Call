package F;

import G.InterfaceC0838m;
import p001a0.AbstractC1629b0;
import p001a0.Z;

/* JADX INFO: loaded from: classes.dex */
public interface n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f4923a = a.f4924a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f4924a = new a();

        private a() {
        }

        public final f a(long j10, boolean z10) {
            if (z10) {
                return ((double) AbstractC1629b0.f(j10)) > 0.5d ? o.f4926b : o.f4927c;
            }
            return o.f4928d;
        }

        public final long b(long j10, boolean z10) {
            return (z10 || ((double) AbstractC1629b0.f(j10)) >= 0.5d) ? j10 : Z.f19739b.f();
        }
    }

    f a(InterfaceC0838m interfaceC0838m, int i10);

    long b(InterfaceC0838m interfaceC0838m, int i10);
}
