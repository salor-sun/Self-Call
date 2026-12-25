package Q0;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f13301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f13302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f13303d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    P0.i f13306g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashSet f13300a = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13304e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f13305f = -1;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f13307a;

        static {
            int[] iArr = new int[b.values().length];
            f13307a = iArr;
            try {
                iArr[b.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13307a[b.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13307a[b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13307a[b.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13307a[b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13307a[b.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13307a[b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f13307a[b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f13307a[b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public enum b {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public d(e eVar, b bVar) {
        this.f13301b = eVar;
        this.f13302c = bVar;
    }

    public boolean a(d dVar, int i10) {
        return b(dVar, i10, -1, false);
    }

    public boolean b(d dVar, int i10, int i11, boolean z10) {
        if (dVar == null) {
            l();
            return true;
        }
        if (!z10 && !k(dVar)) {
            return false;
        }
        this.f13303d = dVar;
        if (dVar.f13300a == null) {
            dVar.f13300a = new HashSet();
        }
        this.f13303d.f13300a.add(this);
        if (i10 > 0) {
            this.f13304e = i10;
        } else {
            this.f13304e = 0;
        }
        this.f13305f = i11;
        return true;
    }

    public int c() {
        d dVar;
        if (this.f13301b.O() == 8) {
            return 0;
        }
        return (this.f13305f <= -1 || (dVar = this.f13303d) == null || dVar.f13301b.O() != 8) ? this.f13304e : this.f13305f;
    }

    public final d d() {
        switch (a.f13307a[this.f13302c.ordinal()]) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
            case 2:
                return this.f13301b.f13322D;
            case 3:
                return this.f13301b.f13320B;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                return this.f13301b.f13323E;
            case 5:
                return this.f13301b.f13321C;
            default:
                throw new AssertionError(this.f13302c.name());
        }
    }

    public e e() {
        return this.f13301b;
    }

    public P0.i f() {
        return this.f13306g;
    }

    public d g() {
        return this.f13303d;
    }

    public b h() {
        return this.f13302c;
    }

    public boolean i() {
        HashSet hashSet = this.f13300a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((d) it.next()).d().j()) {
                return true;
            }
        }
        return false;
    }

    public boolean j() {
        return this.f13303d != null;
    }

    public boolean k(d dVar) {
        if (dVar == null) {
            return false;
        }
        b bVarH = dVar.h();
        b bVar = this.f13302c;
        if (bVarH == bVar) {
            return bVar != b.BASELINE || (dVar.e().S() && e().S());
        }
        switch (a.f13307a[bVar.ordinal()]) {
            case 1:
                return (bVarH == b.BASELINE || bVarH == b.CENTER_X || bVarH == b.CENTER_Y) ? false : true;
            case 2:
            case 3:
                boolean z10 = bVarH == b.LEFT || bVarH == b.RIGHT;
                if (dVar.e() instanceof h) {
                    return z10 || bVarH == b.CENTER_X;
                }
                return z10;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 5:
                boolean z11 = bVarH == b.TOP || bVarH == b.BOTTOM;
                if (dVar.e() instanceof h) {
                    return z11 || bVarH == b.CENTER_Y;
                }
                return z11;
            case 6:
            case 7:
            case 8:
            case 9:
                return false;
            default:
                throw new AssertionError(this.f13302c.name());
        }
    }

    public void l() {
        HashSet hashSet;
        d dVar = this.f13303d;
        if (dVar != null && (hashSet = dVar.f13300a) != null) {
            hashSet.remove(this);
        }
        this.f13303d = null;
        this.f13304e = 0;
        this.f13305f = -1;
    }

    public void m(P0.c cVar) {
        P0.i iVar = this.f13306g;
        if (iVar == null) {
            this.f13306g = new P0.i(P0.i.a.UNRESTRICTED, null);
        } else {
            iVar.d();
        }
    }

    public void n(int i10) {
        if (j()) {
            this.f13305f = i10;
        }
    }

    public String toString() {
        return this.f13301b.r() + ":" + this.f13302c.toString();
    }
}
