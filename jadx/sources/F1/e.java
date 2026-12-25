package F1;

import G1.AbstractC0886h;
import G1.Y;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import p023b8.AbstractC1937u;
import p023b8.K;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final K f5047c = K.c().d(new p009a8.e() { // from class: F1.b
        @Override // p009a8.e
        public final Object apply(Object obj) {
            return Integer.valueOf(((a) obj).f5028r);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f5048d = new e(AbstractC1937u.F(), 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f5049e = Y.G0(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f5050f = Y.G0(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC1937u f5051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5052b;

    public e(List list, long j10) {
        this.f5051a = AbstractC1937u.N(f5047c, list);
        this.f5052b = j10;
    }

    private static AbstractC1937u b(List list) {
        AbstractC1937u.a aVarS = AbstractC1937u.s();
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (((a) list.get(i10)).f5014d == null) {
                aVarS.a((a) list.get(i10));
            }
        }
        return aVarS.k();
    }

    public static e c(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f5049e);
        return new e(parcelableArrayList == null ? AbstractC1937u.F() : AbstractC0886h.d(new d(), parcelableArrayList), bundle.getLong(f5050f));
    }

    public Bundle d() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(f5049e, AbstractC0886h.h(b(this.f5051a), new p009a8.e() { // from class: F1.c
            @Override // p009a8.e
            public final Object apply(Object obj) {
                return ((a) obj).c();
            }
        }));
        bundle.putLong(f5050f, this.f5052b);
        return bundle;
    }
}
