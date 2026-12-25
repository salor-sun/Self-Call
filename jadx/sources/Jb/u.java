package Jb;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;

/* JADX INFO: loaded from: classes2.dex */
final class u implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f8025a = new u();

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8026a;

        static {
            int[] iArr = new int[p209ob.l.values().length];
            try {
                iArr[p209ob.l.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p209ob.l.CHAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p209ob.l.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[p209ob.l.SHORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[p209ob.l.INT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[p209ob.l.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[p209ob.l.LONG.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[p209ob.l.DOUBLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f8026a = iArr;
        }
    }

    private u() {
    }

    @Override // Jb.t
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public s c(s sVar) {
        p026bb.n.g(sVar, "possiblyPrimitiveType");
        if (!(sVar instanceof s.d)) {
            return sVar;
        }
        s.d dVar = (s.d) sVar;
        if (dVar.i() == null) {
            return sVar;
        }
        String strF = Zb.d.c(dVar.i().m()).f();
        p026bb.n.f(strF, "getInternalName(...)");
        return e(strF);
    }

    @Override // Jb.t
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public s a(String str) {
        Zb.e eVar;
        p026bb.n.g(str, "representation");
        str.length();
        char cCharAt = str.charAt(0);
        Zb.e[] eVarArrValues = Zb.e.values();
        int length = eVarArrValues.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                eVar = null;
                break;
            }
            eVar = eVarArrValues[i10];
            if (eVar.h().charAt(0) == cCharAt) {
                break;
            }
            i10++;
        }
        if (eVar != null) {
            return new s.d(eVar);
        }
        if (cCharAt == 'V') {
            return new s.d(null);
        }
        if (cCharAt == '[') {
            String strSubstring = str.substring(1);
            p026bb.n.f(strSubstring, "substring(...)");
            return new s.a(a(strSubstring));
        }
        if (cCharAt == 'L') {
            p308vc.q.W(str, ';', false, 2, null);
        }
        String strSubstring2 = str.substring(1, str.length() - 1);
        p026bb.n.f(strSubstring2, "substring(...)");
        return new s.c(strSubstring2);
    }

    @Override // Jb.t
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public s.c e(String str) {
        p026bb.n.g(str, "internalName");
        return new s.c(str);
    }

    @Override // Jb.t
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public s b(p209ob.l lVar) {
        p026bb.n.g(lVar, "primitiveType");
        switch (a.f8026a[lVar.ordinal()]) {
            case 1:
                return s.f8013a.a();
            case 2:
                return s.f8013a.c();
            case 3:
                return s.f8013a.b();
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                return s.f8013a.h();
            case 5:
                return s.f8013a.f();
            case 6:
                return s.f8013a.e();
            case 7:
                return s.f8013a.g();
            case 8:
                return s.f8013a.d();
            default:
                throw new Ma.n();
        }
    }

    @Override // Jb.t
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public s f() {
        return e("java/lang/Class");
    }

    @Override // Jb.t
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public String d(s sVar) {
        String strH;
        p026bb.n.g(sVar, "type");
        if (sVar instanceof s.a) {
            return '[' + d(((s.a) sVar).i());
        }
        if (sVar instanceof s.d) {
            Zb.e eVarI = ((s.d) sVar).i();
            return (eVarI == null || (strH = eVarI.h()) == null) ? "V" : strH;
        }
        if (!(sVar instanceof s.c)) {
            throw new Ma.n();
        }
        return 'L' + ((s.c) sVar).i() + ';';
    }
}
