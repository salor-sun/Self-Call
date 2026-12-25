package p019b4;

import android.util.Log;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f f26506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private u f26507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f26508c;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f26509a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f26510b;

        static {
            int[] iArr = new int[j.values().length];
            f26510b = iArr;
            try {
                iArr[j.first_child.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26510b[j.last_child.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f26510b[j.only_child.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f26510b[j.first_of_type.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f26510b[j.last_of_type.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f26510b[j.only_of_type.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f26510b[j.root.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f26510b[j.empty.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f26510b[j.nth_child.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f26510b[j.nth_last_child.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f26510b[j.nth_of_type.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f26510b[j.nth_last_of_type.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f26510b[j.not.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f26510b[j.target.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f26510b[j.lang.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f26510b[j.link.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f26510b[j.visited.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f26510b[j.hover.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f26510b[j.active.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f26510b[j.focus.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f26510b[j.enabled.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f26510b[j.disabled.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f26510b[j.checked.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f26510b[j.indeterminate.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            int[] iArr2 = new int[c.values().length];
            f26509a = iArr2;
            try {
                iArr2[c.EQUALS.ordinal()] = 1;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f26509a[c.INCLUDES.ordinal()] = 2;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f26509a[c.DASHMATCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: renamed from: b4.b$b, reason: collision with other inner class name */
    private static class C0360b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f26511a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final c f26512b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f26513c;

        C0360b(String str, c cVar, String str2) {
            this.f26511a = str;
            this.f26512b = cVar;
            this.f26513c = str2;
        }
    }

    private enum c {
        EXISTS,
        EQUALS,
        INCLUDES,
        DASHMATCH
    }

    private static class d extends b4.k.i {

        private static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f26519a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f26520b;

            a(int i10, int i11) {
                this.f26519a = i10;
                this.f26520b = i11;
            }
        }

        d(String str) {
            super(str.replaceAll("(?s)/\\*.*?\\*/", ""));
        }

        private int C(int i10) {
            if (i10 >= 48 && i10 <= 57) {
                return i10 - 48;
            }
            if (i10 >= 65 && i10 <= 70) {
                return i10 - 55;
            }
            if (i10 < 97 || i10 > 102) {
                return -1;
            }
            return i10 - 87;
        }

        private a D() {
            p019b4.c cVarC;
            a aVar;
            if (h()) {
                return null;
            }
            int i10 = this.f27048b;
            if (!f('(')) {
                return null;
            }
            A();
            int i11 = 1;
            if (g("odd")) {
                aVar = new a(2, 1);
            } else {
                if (g("even")) {
                    aVar = new a(2, 0);
                } else {
                    int i12 = (!f('+') && f('-')) ? -1 : 1;
                    p019b4.c cVarC2 = p019b4.c.c(this.f27047a, this.f27048b, this.f27049c, false);
                    if (cVarC2 != null) {
                        this.f27048b = cVarC2.a();
                    }
                    if (f('n') || f('N')) {
                        if (cVarC2 == null) {
                            cVarC2 = new p019b4.c(1L, this.f27048b);
                        }
                        A();
                        boolean zF = f('+');
                        if (!zF && (zF = f('-'))) {
                            i11 = -1;
                        }
                        if (zF) {
                            A();
                            cVarC = p019b4.c.c(this.f27047a, this.f27048b, this.f27049c, false);
                            if (cVarC == null) {
                                this.f27048b = i10;
                                return null;
                            }
                            this.f27048b = cVarC.a();
                            int i13 = i11;
                            i11 = i12;
                            i12 = i13;
                        } else {
                            int i14 = i11;
                            i11 = i12;
                            i12 = i14;
                            cVarC = null;
                        }
                    } else {
                        cVarC = cVarC2;
                        cVarC2 = null;
                    }
                    aVar = new a(cVarC2 == null ? 0 : i11 * cVarC2.d(), cVarC != null ? i12 * cVarC.d() : 0);
                }
            }
            A();
            if (f(')')) {
                return aVar;
            }
            this.f27048b = i10;
            return null;
        }

        private String E() {
            if (h()) {
                return null;
            }
            String strQ = q();
            return strQ != null ? strQ : H();
        }

        private List G() {
            if (h()) {
                return null;
            }
            int i10 = this.f27048b;
            if (!f('(')) {
                return null;
            }
            A();
            ArrayList arrayList = null;
            do {
                String strH = H();
                if (strH == null) {
                    this.f27048b = i10;
                    return null;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(strH);
                A();
            } while (z());
            if (f(')')) {
                return arrayList;
            }
            this.f27048b = i10;
            return null;
        }

        private List K() {
            List list;
            List list2;
            if (h()) {
                return null;
            }
            int i10 = this.f27048b;
            if (!f('(')) {
                return null;
            }
            A();
            List listL = L();
            if (listL == null) {
                this.f27048b = i10;
                return null;
            }
            if (!f(')')) {
                this.f27048b = i10;
                return null;
            }
            Iterator it = listL.iterator();
            while (it.hasNext() && (list = ((s) it.next()).f26578a) != null) {
                Iterator it2 = list.iterator();
                while (it2.hasNext() && (list2 = ((t) it2.next()).f26583d) != null) {
                    Iterator it3 = list2.iterator();
                    while (it3.hasNext()) {
                        if (((g) it3.next()) instanceof k) {
                            return null;
                        }
                    }
                }
            }
            return listL;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public List L() {
            a aVar = null;
            if (h()) {
                return null;
            }
            ArrayList arrayList = new ArrayList(1);
            s sVar = new s(aVar);
            while (!h() && M(sVar)) {
                if (z()) {
                    arrayList.add(sVar);
                    sVar = new s(aVar);
                }
            }
            if (!sVar.f()) {
                arrayList.add(sVar);
            }
            return arrayList;
        }

        private void O(s sVar, t tVar) throws p019b4.a {
            g gVar;
            g hVar;
            g gVar2;
            String strH = H();
            if (strH == null) {
                throw new p019b4.a("Invalid pseudo class");
            }
            j jVarA = j.a(strH);
            a aVar = null;
            switch (a.f26510b[jVarA.ordinal()]) {
                case 1:
                    g hVar2 = new h(0, 1, true, false, null);
                    sVar.b();
                    gVar2 = hVar2;
                    gVar = gVar2;
                    tVar.b(gVar);
                    return;
                case 2:
                    g hVar3 = new h(0, 1, false, false, null);
                    sVar.b();
                    gVar = hVar3;
                    tVar.b(gVar);
                    return;
                case 3:
                    g mVar = new m(false, null);
                    sVar.b();
                    gVar = mVar;
                    tVar.b(gVar);
                    return;
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    hVar = new h(0, 1, true, true, tVar.f26581b);
                    sVar.b();
                    gVar = hVar;
                    tVar.b(gVar);
                    return;
                case 5:
                    g hVar4 = new h(0, 1, false, true, tVar.f26581b);
                    sVar.b();
                    gVar = hVar4;
                    tVar.b(gVar);
                    return;
                case 6:
                    g mVar2 = new m(true, tVar.f26581b);
                    sVar.b();
                    gVar = mVar2;
                    tVar.b(gVar);
                    return;
                case 7:
                    g nVar = new n(aVar);
                    sVar.b();
                    gVar = nVar;
                    tVar.b(gVar);
                    return;
                case 8:
                    g iVar = new i(aVar);
                    sVar.b();
                    gVar = iVar;
                    tVar.b(gVar);
                    return;
                case 9:
                case 10:
                case 11:
                case 12:
                    boolean z10 = jVarA == j.nth_child || jVarA == j.nth_of_type;
                    boolean z11 = jVarA == j.nth_of_type || jVarA == j.nth_last_of_type;
                    a aVarD = D();
                    if (aVarD == null) {
                        throw new p019b4.a("Invalid or missing parameter section for pseudo class: " + strH);
                    }
                    hVar = new h(aVarD.f26519a, aVarD.f26520b, z10, z11, tVar.f26581b);
                    sVar.b();
                    gVar = hVar;
                    tVar.b(gVar);
                    return;
                case 13:
                    List listK = K();
                    if (listK == null) {
                        throw new p019b4.a("Invalid or missing parameter section for pseudo class: " + strH);
                    }
                    k kVar = new k(listK);
                    sVar.f26579b = kVar.b();
                    gVar2 = kVar;
                    gVar = gVar2;
                    tVar.b(gVar);
                    return;
                case 14:
                    g oVar = new o(aVar);
                    sVar.b();
                    gVar = oVar;
                    tVar.b(gVar);
                    return;
                case 15:
                    G();
                    g lVar = new l(strH);
                    sVar.b();
                    gVar = lVar;
                    tVar.b(gVar);
                    return;
                case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                    g lVar2 = new l(strH);
                    sVar.b();
                    gVar = lVar2;
                    tVar.b(gVar);
                    return;
                default:
                    throw new p019b4.a("Unsupported pseudo class: " + strH);
            }
        }

        private int P() {
            int i10;
            if (h()) {
                return this.f27048b;
            }
            int i11 = this.f27048b;
            int iCharAt = this.f27047a.charAt(i11);
            if (iCharAt == 45) {
                iCharAt = a();
            }
            if ((iCharAt < 65 || iCharAt > 90) && ((iCharAt < 97 || iCharAt > 122) && iCharAt != 95)) {
                i10 = i11;
            } else {
                int iA = a();
                while (true) {
                    if ((iA < 65 || iA > 90) && ((iA < 97 || iA > 122) && !((iA >= 48 && iA <= 57) || iA == 45 || iA == 95))) {
                        break;
                    }
                    iA = a();
                }
                i10 = this.f27048b;
            }
            this.f27048b = i11;
            return i10;
        }

        String F() {
            int iC;
            if (h()) {
                return null;
            }
            char cCharAt = this.f27047a.charAt(this.f27048b);
            if (cCharAt != '\'' && cCharAt != '\"') {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            this.f27048b++;
            int iIntValue = l().intValue();
            while (iIntValue != -1 && iIntValue != cCharAt) {
                if (iIntValue == 92) {
                    iIntValue = l().intValue();
                    if (iIntValue != -1) {
                        if (iIntValue == 10 || iIntValue == 13 || iIntValue == 12) {
                            iIntValue = l().intValue();
                        } else {
                            int iC2 = C(iIntValue);
                            if (iC2 != -1) {
                                for (int i10 = 1; i10 <= 5 && (iC = C((iIntValue = l().intValue()))) != -1; i10++) {
                                    iC2 = (iC2 * 16) + iC;
                                }
                                sb2.append((char) iC2);
                            }
                        }
                    }
                }
                sb2.append((char) iIntValue);
                iIntValue = l().intValue();
            }
            return sb2.toString();
        }

        String H() {
            int iP = P();
            int i10 = this.f27048b;
            if (iP == i10) {
                return null;
            }
            String strSubstring = this.f27047a.substring(i10, iP);
            this.f27048b = iP;
            return strSubstring;
        }

        String I() {
            char cCharAt;
            int iC;
            StringBuilder sb2 = new StringBuilder();
            while (!h() && (cCharAt = this.f27047a.charAt(this.f27048b)) != '\'' && cCharAt != '\"' && cCharAt != '(' && cCharAt != ')' && !k(cCharAt) && !Character.isISOControl((int) cCharAt)) {
                this.f27048b++;
                if (cCharAt == '\\') {
                    if (!h()) {
                        String str = this.f27047a;
                        int i10 = this.f27048b;
                        this.f27048b = i10 + 1;
                        cCharAt = str.charAt(i10);
                        if (cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\f') {
                            int iC2 = C(cCharAt);
                            if (iC2 != -1) {
                                for (int i11 = 1; i11 <= 5 && !h() && (iC = C(this.f27047a.charAt(this.f27048b))) != -1; i11++) {
                                    this.f27048b++;
                                    iC2 = (iC2 * 16) + iC;
                                }
                                sb2.append((char) iC2);
                            }
                        }
                    }
                }
                sb2.append(cCharAt);
            }
            if (sb2.length() == 0) {
                return null;
            }
            return sb2.toString();
        }

        String J() {
            if (h()) {
                return null;
            }
            int i10 = this.f27048b;
            int iCharAt = this.f27047a.charAt(i10);
            int i11 = i10;
            while (iCharAt != -1 && iCharAt != 59 && iCharAt != 125 && iCharAt != 33 && !j(iCharAt)) {
                if (!k(iCharAt)) {
                    i11 = this.f27048b + 1;
                }
                iCharAt = a();
            }
            if (this.f27048b > i10) {
                return this.f27047a.substring(i10, i11);
            }
            this.f27048b = i10;
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x002d  */
        boolean M(s sVar) throws p019b4.a {
            e eVar;
            t tVar;
            c cVar;
            String strE;
            if (h()) {
                return false;
            }
            int i10 = this.f27048b;
            if (sVar.f()) {
                eVar = null;
            } else if (f('>')) {
                eVar = e.CHILD;
                A();
            } else if (f('+')) {
                eVar = e.FOLLOWS;
                A();
            } else {
                eVar = null;
            }
            if (f('*')) {
                tVar = new t(eVar, null);
            } else {
                String strH = H();
                if (strH != null) {
                    t tVar2 = new t(eVar, strH);
                    sVar.c();
                    tVar = tVar2;
                } else {
                    tVar = null;
                }
            }
            while (!h()) {
                if (!f('.')) {
                    if (!f('#')) {
                        if (!f('[')) {
                            if (!f(':')) {
                                break;
                            }
                            if (tVar == null) {
                                tVar = new t(eVar, null);
                            }
                            O(sVar, tVar);
                        } else {
                            if (tVar == null) {
                                tVar = new t(eVar, null);
                            }
                            A();
                            String strH2 = H();
                            if (strH2 == null) {
                                throw new p019b4.a("Invalid attribute simpleSelectors");
                            }
                            A();
                            if (f('=')) {
                                cVar = c.EQUALS;
                            } else if (g("~=")) {
                                cVar = c.INCLUDES;
                            } else {
                                cVar = g("|=") ? c.DASHMATCH : null;
                            }
                            if (cVar != null) {
                                A();
                                strE = E();
                                if (strE == null) {
                                    throw new p019b4.a("Invalid attribute simpleSelectors");
                                }
                                A();
                            } else {
                                strE = null;
                            }
                            if (!f(']')) {
                                throw new p019b4.a("Invalid attribute simpleSelectors");
                            }
                            if (cVar == null) {
                                cVar = c.EXISTS;
                            }
                            tVar.a(strH2, cVar, strE);
                            sVar.b();
                        }
                    } else {
                        if (tVar == null) {
                            tVar = new t(eVar, null);
                        }
                        String strH3 = H();
                        if (strH3 == null) {
                            throw new p019b4.a("Invalid \"#id\" simpleSelectors");
                        }
                        tVar.a("id", c.EQUALS, strH3);
                        sVar.d();
                    }
                } else {
                    if (tVar == null) {
                        tVar = new t(eVar, null);
                    }
                    String strH4 = H();
                    if (strH4 == null) {
                        throw new p019b4.a("Invalid \".class\" simpleSelectors");
                    }
                    tVar.a("class", c.EQUALS, strH4);
                    sVar.b();
                }
            }
            if (tVar != null) {
                sVar.a(tVar);
                return true;
            }
            this.f27048b = i10;
            return false;
        }

        String N() {
            if (h()) {
                return null;
            }
            int i10 = this.f27048b;
            if (!g("url(")) {
                return null;
            }
            A();
            String strF = F();
            if (strF == null) {
                strF = I();
            }
            if (strF == null) {
                this.f27048b = i10;
                return null;
            }
            A();
            if (h() || g(")")) {
                return strF;
            }
            this.f27048b = i10;
            return null;
        }
    }

    private enum e {
        DESCENDANT,
        CHILD,
        FOLLOWS
    }

    enum f {
        all,
        aural,
        braille,
        embossed,
        handheld,
        print,
        projection,
        screen,
        speech,
        tty,
        tv
    }

    private interface g {
        boolean a(q qVar, b4.g.L l10);
    }

    private static class h implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f26537a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f26538b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f26539c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f26540d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f26541e;

        h(int i10, int i11, boolean z10, boolean z11, String str) {
            this.f26537a = i10;
            this.f26538b = i11;
            this.f26539c = z10;
            this.f26540d = z11;
            this.f26541e = str;
        }

        @Override // b4.b.g
        public boolean a(q qVar, b4.g.L l10) {
            int i10;
            int i11;
            String strO = (this.f26540d && this.f26541e == null) ? l10.o() : this.f26541e;
            b4.g.J j10 = l10.f26738b;
            if (j10 != null) {
                Iterator it = j10.e().iterator();
                i10 = 0;
                i11 = 0;
                while (it.hasNext()) {
                    b4.g.L l11 = (b4.g.L) ((b4.g.N) it.next());
                    if (l11 == l10) {
                        i10 = i11;
                    }
                    if (strO == null || l11.o().equals(strO)) {
                        i11++;
                    }
                }
            } else {
                i10 = 0;
                i11 = 1;
            }
            int i12 = this.f26539c ? i10 + 1 : i11 - i10;
            int i13 = this.f26537a;
            if (i13 == 0) {
                return i12 == this.f26538b;
            }
            int i14 = this.f26538b;
            return (i12 - i14) % i13 == 0 && (Integer.signum(i12 - i14) == 0 || Integer.signum(i12 - this.f26538b) == Integer.signum(this.f26537a));
        }

        public String toString() {
            String str = this.f26539c ? "" : "last-";
            return this.f26540d ? String.format("nth-%schild(%dn%+d of type <%s>)", str, Integer.valueOf(this.f26537a), Integer.valueOf(this.f26538b), this.f26541e) : String.format("nth-%schild(%dn%+d)", str, Integer.valueOf(this.f26537a), Integer.valueOf(this.f26538b));
        }
    }

    private static class i implements g {
        private i() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // b4.b.g
        public boolean a(q qVar, b4.g.L l10) {
            return !(l10 instanceof b4.g.J) || ((b4.g.J) l10).e().size() == 0;
        }

        public String toString() {
            return "empty";
        }

        /* synthetic */ i(a aVar) {
            this();
        }
    }

    private enum j {
        target,
        root,
        nth_child,
        nth_last_child,
        nth_of_type,
        nth_last_of_type,
        first_child,
        last_child,
        first_of_type,
        last_of_type,
        only_child,
        only_of_type,
        empty,
        not,
        lang,
        link,
        visited,
        hover,
        active,
        focus,
        enabled,
        disabled,
        checked,
        indeterminate,
        UNSUPPORTED;


        /* JADX INFO: renamed from: P, reason: collision with root package name */
        private static final Map f26557P = new HashMap();

        static {
            for (j jVar : values()) {
                if (jVar != UNSUPPORTED) {
                    f26557P.put(jVar.name().replace('_', '-'), jVar);
                }
            }
        }

        public static j a(String str) {
            j jVar = (j) f26557P.get(str);
            return jVar != null ? jVar : UNSUPPORTED;
        }
    }

    private static class k implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List f26569a;

        k(List list) {
            this.f26569a = list;
        }

        @Override // b4.b.g
        public boolean a(q qVar, b4.g.L l10) {
            Iterator it = this.f26569a.iterator();
            while (it.hasNext()) {
                if (b.l(qVar, (s) it.next(), l10)) {
                    return false;
                }
            }
            return true;
        }

        int b() {
            Iterator it = this.f26569a.iterator();
            int i10 = Integer.MIN_VALUE;
            while (it.hasNext()) {
                int i11 = ((s) it.next()).f26579b;
                if (i11 > i10) {
                    i10 = i11;
                }
            }
            return i10;
        }

        public String toString() {
            return "not(" + this.f26569a + ")";
        }
    }

    private static class l implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f26570a;

        l(String str) {
            this.f26570a = str;
        }

        @Override // b4.b.g
        public boolean a(q qVar, b4.g.L l10) {
            return false;
        }

        public String toString() {
            return this.f26570a;
        }
    }

    private static class m implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f26571a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f26572b;

        public m(boolean z10, String str) {
            this.f26571a = z10;
            this.f26572b = str;
        }

        @Override // b4.b.g
        public boolean a(q qVar, b4.g.L l10) {
            int i10;
            String strO = (this.f26571a && this.f26572b == null) ? l10.o() : this.f26572b;
            b4.g.J j10 = l10.f26738b;
            if (j10 != null) {
                Iterator it = j10.e().iterator();
                i10 = 0;
                while (it.hasNext()) {
                    b4.g.L l11 = (b4.g.L) ((b4.g.N) it.next());
                    if (strO == null || l11.o().equals(strO)) {
                        i10++;
                    }
                }
            } else {
                i10 = 1;
            }
            return i10 == 1;
        }

        public String toString() {
            return this.f26571a ? String.format("only-of-type <%s>", this.f26572b) : String.format("only-child", new Object[0]);
        }
    }

    private static class n implements g {
        private n() {
        }

        @Override // b4.b.g
        public boolean a(q qVar, b4.g.L l10) {
            return l10.f26738b == null;
        }

        public String toString() {
            return "root";
        }

        /* synthetic */ n(a aVar) {
            this();
        }
    }

    private static class o implements g {
        private o() {
        }

        @Override // b4.b.g
        public boolean a(q qVar, b4.g.L l10) {
            return qVar != null && l10 == qVar.f26576a;
        }

        public String toString() {
            return "target";
        }

        /* synthetic */ o(a aVar) {
            this();
        }
    }

    static class p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        s f26573a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        b4.g.E f26574b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        u f26575c;

        p(s sVar, b4.g.E e10, u uVar) {
            this.f26573a = sVar;
            this.f26574b = e10;
            this.f26575c = uVar;
        }

        public String toString() {
            return String.valueOf(this.f26573a) + " {...} (src=" + this.f26575c + ")";
        }
    }

    static class q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        b4.g.L f26576a;

        q() {
        }

        public String toString() {
            b4.g.L l10 = this.f26576a;
            return l10 != null ? String.format("<%s id=\"%s\">", l10.o(), this.f26576a.f26728c) : "";
        }
    }

    static class r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List f26577a = null;

        r() {
        }

        void a(p pVar) {
            if (this.f26577a == null) {
                this.f26577a = new ArrayList();
            }
            for (int i10 = 0; i10 < this.f26577a.size(); i10++) {
                if (((p) this.f26577a.get(i10)).f26573a.f26579b > pVar.f26573a.f26579b) {
                    this.f26577a.add(i10, pVar);
                    return;
                }
            }
            this.f26577a.add(pVar);
        }

        void b(r rVar) {
            if (rVar.f26577a == null) {
                return;
            }
            if (this.f26577a == null) {
                this.f26577a = new ArrayList(rVar.f26577a.size());
            }
            Iterator it = rVar.f26577a.iterator();
            while (it.hasNext()) {
                a((p) it.next());
            }
        }

        List c() {
            return this.f26577a;
        }

        boolean d() {
            List list = this.f26577a;
            return list == null || list.isEmpty();
        }

        void e(u uVar) {
            List list = this.f26577a;
            if (list == null) {
                return;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((p) it.next()).f26575c == uVar) {
                    it.remove();
                }
            }
        }

        int f() {
            List list = this.f26577a;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        public String toString() {
            if (this.f26577a == null) {
                return "";
            }
            StringBuilder sb2 = new StringBuilder();
            Iterator it = this.f26577a.iterator();
            while (it.hasNext()) {
                sb2.append(((p) it.next()).toString());
                sb2.append('\n');
            }
            return sb2.toString();
        }
    }

    private static class t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        e f26580a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f26581b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        List f26582c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        List f26583d = null;

        t(e eVar, String str) {
            this.f26580a = null;
            this.f26581b = null;
            this.f26580a = eVar == null ? e.DESCENDANT : eVar;
            this.f26581b = str;
        }

        void a(String str, c cVar, String str2) {
            if (this.f26582c == null) {
                this.f26582c = new ArrayList();
            }
            this.f26582c.add(new C0360b(str, cVar, str2));
        }

        void b(g gVar) {
            if (this.f26583d == null) {
                this.f26583d = new ArrayList();
            }
            this.f26583d.add(gVar);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            e eVar = this.f26580a;
            if (eVar == e.CHILD) {
                sb2.append("> ");
            } else if (eVar == e.FOLLOWS) {
                sb2.append("+ ");
            }
            String str = this.f26581b;
            if (str == null) {
                str = "*";
            }
            sb2.append(str);
            List<C0360b> list = this.f26582c;
            if (list != null) {
                for (C0360b c0360b : list) {
                    sb2.append('[');
                    sb2.append(c0360b.f26511a);
                    int i10 = a.f26509a[c0360b.f26512b.ordinal()];
                    if (i10 == 1) {
                        sb2.append('=');
                        sb2.append(c0360b.f26513c);
                    } else if (i10 == 2) {
                        sb2.append("~=");
                        sb2.append(c0360b.f26513c);
                    } else if (i10 == 3) {
                        sb2.append("|=");
                        sb2.append(c0360b.f26513c);
                    }
                    sb2.append(']');
                }
            }
            List<g> list2 = this.f26583d;
            if (list2 != null) {
                for (g gVar : list2) {
                    sb2.append(':');
                    sb2.append(gVar);
                }
            }
            return sb2.toString();
        }
    }

    enum u {
        Document,
        RenderOptions
    }

    b(u uVar) {
        this(f.screen, uVar);
    }

    private static int a(List list, int i10, b4.g.L l10) {
        int i11 = 0;
        if (i10 < 0) {
            return 0;
        }
        Object obj = list.get(i10);
        b4.g.J j10 = l10.f26738b;
        if (obj != j10) {
            return -1;
        }
        Iterator it = j10.e().iterator();
        while (it.hasNext()) {
            if (((b4.g.N) it.next()) == l10) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    static boolean b(String str, f fVar) {
        d dVar = new d(str);
        dVar.A();
        return c(h(dVar), fVar);
    }

    private static boolean c(List list, f fVar) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            f fVar2 = (f) it.next();
            if (fVar2 == f.all || fVar2 == fVar) {
                return true;
            }
        }
        return false;
    }

    private void e(r rVar, d dVar) throws p019b4.a {
        String strH = dVar.H();
        dVar.A();
        if (strH == null) {
            throw new p019b4.a("Invalid '@' rule");
        }
        if (!this.f26508c && strH.equals("media")) {
            List listH = h(dVar);
            if (!dVar.f('{')) {
                throw new p019b4.a("Invalid @media rule: missing rule set");
            }
            dVar.A();
            if (c(listH, this.f26506a)) {
                this.f26508c = true;
                rVar.b(j(dVar));
                this.f26508c = false;
            } else {
                j(dVar);
            }
            if (!dVar.h() && !dVar.f('}')) {
                throw new p019b4.a("Invalid @media rule: expected '}' at end of rule set");
            }
        } else if (this.f26508c || !strH.equals("import")) {
            p("Ignoring @%s rule", strH);
            o(dVar);
        } else {
            String strN = dVar.N();
            if (strN == null) {
                strN = dVar.F();
            }
            if (strN == null) {
                throw new p019b4.a("Invalid @import rule: expected string or url()");
            }
            dVar.A();
            h(dVar);
            if (!dVar.h() && !dVar.f(';')) {
                throw new p019b4.a("Invalid @media rule: expected '}' at end of rule set");
            }
            p019b4.g.k();
        }
        dVar.A();
    }

    public static List f(String str) {
        d dVar = new d(str);
        ArrayList arrayList = null;
        while (!dVar.h()) {
            String strR = dVar.r();
            if (strR != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(strR);
                dVar.A();
            }
        }
        return arrayList;
    }

    private b4.g.E g(d dVar) throws p019b4.a {
        b4.g.E e10 = new b4.g.E();
        do {
            String strH = dVar.H();
            dVar.A();
            if (!dVar.f(':')) {
                throw new p019b4.a("Expected ':'");
            }
            dVar.A();
            String strJ = dVar.J();
            if (strJ == null) {
                throw new p019b4.a("Expected property value");
            }
            dVar.A();
            if (dVar.f('!')) {
                dVar.A();
                if (!dVar.g("important")) {
                    throw new p019b4.a("Malformed rule set: found unexpected '!'");
                }
                dVar.A();
            }
            dVar.f(';');
            p019b4.k.S0(e10, strH, strJ);
            dVar.A();
            if (dVar.h()) {
                break;
            }
        } while (!dVar.f('}'));
        return e10;
    }

    private static List h(d dVar) {
        String strW;
        ArrayList arrayList = new ArrayList();
        while (!dVar.h() && (strW = dVar.w()) != null) {
            try {
                arrayList.add(f.valueOf(strW));
            } catch (IllegalArgumentException unused) {
            }
            if (!dVar.z()) {
                break;
            }
        }
        return arrayList;
    }

    private boolean i(r rVar, d dVar) throws p019b4.a {
        List listL = dVar.L();
        if (listL == null || listL.isEmpty()) {
            return false;
        }
        if (!dVar.f('{')) {
            throw new p019b4.a("Malformed rule block: expected '{'");
        }
        dVar.A();
        b4.g.E eG = g(dVar);
        dVar.A();
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            rVar.a(new p((s) it.next(), eG, this.f26507b));
        }
        return true;
    }

    private r j(d dVar) {
        r rVar = new r();
        while (!dVar.h()) {
            try {
                if (!dVar.g("<!--") && !dVar.g("-->")) {
                    if (!dVar.f('@')) {
                        if (!i(rVar, dVar)) {
                            break;
                        }
                    } else {
                        e(rVar, dVar);
                    }
                }
            } catch (p019b4.a e10) {
                Log.e("CSSParser", "CSS parser terminated early due to error: " + e10.getMessage());
                return rVar;
            }
        }
        return rVar;
    }

    private static boolean k(q qVar, s sVar, int i10, List list, int i11, b4.g.L l10) {
        t tVarE = sVar.e(i10);
        if (!n(qVar, tVarE, list, i11, l10)) {
            return false;
        }
        e eVar = tVarE.f26580a;
        if (eVar == e.DESCENDANT) {
            if (i10 == 0) {
                return true;
            }
            while (i11 >= 0) {
                if (m(qVar, sVar, i10 - 1, list, i11)) {
                    return true;
                }
                i11--;
            }
            return false;
        }
        if (eVar == e.CHILD) {
            return m(qVar, sVar, i10 - 1, list, i11);
        }
        int iA = a(list, i11, l10);
        if (iA <= 0) {
            return false;
        }
        return k(qVar, sVar, i10 - 1, list, i11, (b4.g.L) l10.f26738b.e().get(iA - 1));
    }

    static boolean l(q qVar, s sVar, b4.g.L l10) {
        ArrayList arrayList = new ArrayList();
        for (Object obj = l10.f26738b; obj != null; obj = ((b4.g.N) obj).f26738b) {
            arrayList.add(0, obj);
        }
        int size = arrayList.size() - 1;
        return sVar.g() == 1 ? n(qVar, sVar.e(0), arrayList, size, l10) : k(qVar, sVar, sVar.g() - 1, arrayList, size, l10);
    }

    private static boolean m(q qVar, s sVar, int i10, List list, int i11) {
        t tVarE = sVar.e(i10);
        b4.g.L l10 = (b4.g.L) list.get(i11);
        if (!n(qVar, tVarE, list, i11, l10)) {
            return false;
        }
        e eVar = tVarE.f26580a;
        if (eVar == e.DESCENDANT) {
            if (i10 == 0) {
                return true;
            }
            while (i11 > 0) {
                i11--;
                if (m(qVar, sVar, i10 - 1, list, i11)) {
                    return true;
                }
            }
            return false;
        }
        if (eVar == e.CHILD) {
            return m(qVar, sVar, i10 - 1, list, i11 - 1);
        }
        int iA = a(list, i11, l10);
        if (iA <= 0) {
            return false;
        }
        return k(qVar, sVar, i10 - 1, list, i11, (b4.g.L) l10.f26738b.e().get(iA - 1));
    }

    private static boolean n(q qVar, t tVar, List list, int i10, b4.g.L l10) {
        List list2;
        String str = tVar.f26581b;
        if (str != null && !str.equals(l10.o().toLowerCase(Locale.US))) {
            return false;
        }
        List<C0360b> list3 = tVar.f26582c;
        if (list3 != null) {
            for (C0360b c0360b : list3) {
                String str2 = c0360b.f26511a;
                str2.getClass();
                if (str2.equals("id")) {
                    if (!c0360b.f26513c.equals(l10.f26728c)) {
                        return false;
                    }
                } else if (!str2.equals("class") || (list2 = l10.f26732g) == null || !list2.contains(c0360b.f26513c)) {
                    return false;
                }
            }
        }
        List list4 = tVar.f26583d;
        if (list4 == null) {
            return true;
        }
        Iterator it = list4.iterator();
        while (it.hasNext()) {
            if (!((g) it.next()).a(qVar, l10)) {
                return false;
            }
        }
        return true;
    }

    private void o(d dVar) {
        int i10 = 0;
        while (!dVar.h()) {
            int iIntValue = dVar.l().intValue();
            if (iIntValue == 59 && i10 == 0) {
                return;
            }
            if (iIntValue == 123) {
                i10++;
            } else if (iIntValue == 125 && i10 > 0 && (i10 = i10 - 1) == 0) {
                return;
            }
        }
    }

    private static void p(String str, Object... objArr) {
        Log.w("CSSParser", String.format(str, objArr));
    }

    r d(String str) {
        d dVar = new d(str);
        dVar.A();
        return j(dVar);
    }

    b(f fVar, u uVar) {
        this.f26508c = false;
        this.f26506a = fVar;
        this.f26507b = uVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        List f26578a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f26579b;

        private s() {
            this.f26578a = null;
            this.f26579b = 0;
        }

        void a(t tVar) {
            if (this.f26578a == null) {
                this.f26578a = new ArrayList();
            }
            this.f26578a.add(tVar);
        }

        void b() {
            this.f26579b += 1000;
        }

        void c() {
            this.f26579b++;
        }

        void d() {
            this.f26579b += 1000000;
        }

        t e(int i10) {
            return (t) this.f26578a.get(i10);
        }

        boolean f() {
            List list = this.f26578a;
            return list == null || list.isEmpty();
        }

        int g() {
            List list = this.f26578a;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            Iterator it = this.f26578a.iterator();
            while (it.hasNext()) {
                sb2.append((t) it.next());
                sb2.append(' ');
            }
            sb2.append('[');
            sb2.append(this.f26579b);
            sb2.append(']');
            return sb2.toString();
        }

        /* synthetic */ s(a aVar) {
            this();
        }
    }
}
