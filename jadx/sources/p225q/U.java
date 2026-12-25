package p225q;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p026bb.p;
import p111hb.f;
import p111hb.g;
import p239r.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f41685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41686b;

    static final class a extends p implements Function1 {
        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence c(Object obj) {
            return obj == U.this ? "(this)" : String.valueOf(obj);
        }
    }

    public /* synthetic */ U(int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10);
    }

    public static /* synthetic */ String i(U u10, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, Function1 function1, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinToString");
        }
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i11 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i11 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i11 & 8) != 0) {
            i10 = -1;
        }
        if ((i11 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i11 & 32) != 0) {
            function1 = null;
        }
        CharSequence charSequence5 = charSequence4;
        Function1 function2 = function1;
        return u10.h(charSequence, charSequence2, charSequence3, i10, charSequence5, function2);
    }

    public final boolean a(Object obj) {
        return e(obj) >= 0;
    }

    public final Object b() {
        if (f()) {
            d.d("ObjectList is empty.");
        }
        return this.f41685a[0];
    }

    public final Object c(int i10) {
        if (i10 < 0 || i10 >= this.f41686b) {
            j(i10);
        }
        return this.f41685a[i10];
    }

    public final int d() {
        return this.f41686b;
    }

    public final int e(Object obj) {
        int i10 = 0;
        if (obj == null) {
            Object[] objArr = this.f41685a;
            int i11 = this.f41686b;
            while (i10 < i11) {
                if (objArr[i10] == null) {
                    return i10;
                }
                i10++;
            }
            return -1;
        }
        Object[] objArr2 = this.f41685a;
        int i12 = this.f41686b;
        while (i10 < i12) {
            if (obj.equals(objArr2[i10])) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public boolean equals(Object obj) {
        if (obj instanceof U) {
            U u10 = (U) obj;
            int i10 = u10.f41686b;
            int i11 = this.f41686b;
            if (i10 == i11) {
                Object[] objArr = this.f41685a;
                Object[] objArr2 = u10.f41685a;
                f fVarQ = g.q(0, i11);
                int iN = fVarQ.n();
                int iO = fVarQ.o();
                if (iN > iO) {
                    return true;
                }
                while (n.c(objArr[iN], objArr2[iN])) {
                    if (iN == iO) {
                        return true;
                    }
                    iN++;
                }
                return false;
            }
        }
        return false;
    }

    public final boolean f() {
        return this.f41686b == 0;
    }

    public final boolean g() {
        return this.f41686b != 0;
    }

    public final String h(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, Function1 function1) {
        n.g(charSequence, "separator");
        n.g(charSequence2, "prefix");
        n.g(charSequence3, "postfix");
        n.g(charSequence4, "truncated");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(charSequence2);
        Object[] objArr = this.f41685a;
        int i11 = this.f41686b;
        for (int i12 = 0; i12 < i11; i12++) {
            Object obj = objArr[i12];
            if (i12 == i10) {
                sb2.append(charSequence4);
                String string = sb2.toString();
                n.f(string, "toString(...)");
                return string;
            }
            if (i12 != 0) {
                sb2.append(charSequence);
            }
            if (function1 == null) {
                sb2.append(obj);
            } else {
                sb2.append((CharSequence) function1.c(obj));
            }
        }
        sb2.append(charSequence3);
        String string2 = sb2.toString();
        n.f(string2, "toString(...)");
        return string2;
    }

    public int hashCode() {
        Object[] objArr = this.f41685a;
        int i10 = this.f41686b;
        int iHashCode = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = objArr[i11];
            iHashCode += (obj != null ? obj.hashCode() : 0) * 31;
        }
        return iHashCode;
    }

    public final void j(int i10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Index ");
        sb2.append(i10);
        sb2.append(" must be in 0..");
        sb2.append(this.f41686b - 1);
        d.c(sb2.toString());
    }

    public String toString() {
        return i(this, null, "[", "]", 0, null, new a(), 25, null);
    }

    private U(int i10) {
        this.f41685a = i10 == 0 ? V.f41688a : new Object[i10];
    }
}
