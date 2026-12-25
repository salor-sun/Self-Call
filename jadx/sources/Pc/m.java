package Pc;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f13118c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f13119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f13120b = new int[10];

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public final int a(int i10) {
        return this.f13120b[i10];
    }

    public final int b() {
        if ((this.f13119a & 2) != 0) {
            return this.f13120b[1];
        }
        return -1;
    }

    public final int c() {
        if ((this.f13119a & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
            return this.f13120b[7];
        }
        return 65535;
    }

    public final int d() {
        if ((this.f13119a & 16) != 0) {
            return this.f13120b[4];
        }
        return Integer.MAX_VALUE;
    }

    public final int e(int i10) {
        return (this.f13119a & 32) != 0 ? this.f13120b[5] : i10;
    }

    public final boolean f(int i10) {
        return ((1 << i10) & this.f13119a) != 0;
    }

    public final void g(m mVar) {
        p026bb.n.g(mVar, "other");
        for (int i10 = 0; i10 < 10; i10++) {
            if (mVar.f(i10)) {
                h(i10, mVar.a(i10));
            }
        }
    }

    public final m h(int i10, int i11) {
        if (i10 >= 0) {
            int[] iArr = this.f13120b;
            if (i10 < iArr.length) {
                this.f13119a = (1 << i10) | this.f13119a;
                iArr[i10] = i11;
            }
        }
        return this;
    }

    public final int i() {
        return Integer.bitCount(this.f13119a);
    }
}
