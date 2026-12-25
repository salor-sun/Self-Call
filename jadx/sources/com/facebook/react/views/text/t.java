package com.facebook.react.views.text;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.facebook.react.uimanager.J;
import com.facebook.react.uimanager.L;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p026bb.AbstractC1945c;

/* JADX INFO: loaded from: classes2.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f30793a = new t();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f30794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ThreadLocal f30795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ConcurrentHashMap f30796d;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f30797a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f30798b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f30799c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f30800d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f30801e;

        public final float a() {
            return this.f30801e;
        }

        public final float b() {
            return this.f30799c;
        }

        public final float c() {
            return this.f30798b;
        }

        public final boolean d() {
            return this.f30797a;
        }

        public final float e() {
            return this.f30800d;
        }

        public final void f(float f10) {
            this.f30801e = f10;
        }

        public final void g(float f10) {
            this.f30799c = f10;
        }

        public final void h(float f10) {
            this.f30798b = f10;
        }

        public final void i(boolean z10) {
            this.f30797a = z10;
        }

        public final void j(float f10) {
            this.f30800d = f10;
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final r f30802a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f30803b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f30804c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f30805d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final double f30806e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final double f30807f;

        public b(r rVar, int i10, int i11, boolean z10, double d10, double d11) {
            p026bb.n.g(rVar, "props");
            this.f30802a = rVar;
            this.f30803b = i10;
            this.f30804c = i11;
            this.f30805d = z10;
            this.f30806e = d10;
            this.f30807f = d11;
        }

        public final double a() {
            return this.f30807f;
        }

        public final int b() {
            return this.f30803b;
        }

        public final r c() {
            return this.f30802a;
        }

        public final int d() {
            return this.f30804c;
        }

        public final double e() {
            return this.f30806e;
        }

        public final boolean f() {
            return this.f30805d;
        }
    }

    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30808a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f30809b;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Layout.Alignment.ALIGN_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f30808a = iArr;
            int[] iArr2 = new int[com.facebook.yoga.p.values().length];
            try {
                iArr2[com.facebook.yoga.p.EXACTLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[com.facebook.yoga.p.AT_MOST.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f30809b = iArr2;
        }
    }

    public static final class d extends ThreadLocal {
        d() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TextPaint initialValue() {
            return new TextPaint(1);
        }
    }

    static {
        String simpleName = t.class.getSimpleName();
        p026bb.n.f(simpleName, "getSimpleName(...)");
        f30794b = simpleName;
        f30795c = new d();
        f30796d = new ConcurrentHashMap();
    }

    private t() {
    }

    private final void B(TextPaint textPaint, r rVar, Context context) {
        if (rVar.e() != -1) {
            textPaint.setTextSize(rVar.e());
        }
        if (rVar.j() == -1 && rVar.k() == -1 && rVar.h() == null) {
            return;
        }
        int iJ = rVar.j();
        int iK = rVar.k();
        String strH = rVar.h();
        AssetManager assets = context.getAssets();
        p026bb.n.f(assets, "getAssets(...)");
        Typeface typefaceA = p.a(null, iJ, iK, strH, assets);
        textPaint.setTypeface(typefaceA);
        if (rVar.j() == -1 || rVar.j() == typefaceA.getStyle()) {
            return;
        }
        int iJ2 = rVar.j() & (~typefaceA.getStyle());
        textPaint.setFakeBoldText((iJ2 & 1) != 0);
        textPaint.setTextSkewX((iJ2 & 2) != 0 ? -0.25f : 0.0f);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void a(Spannable spannable, float f10, com.facebook.yoga.p pVar, float f11, com.facebook.yoga.p pVar2, float f12, int i10, boolean z10, int i11, int i12, Layout.Alignment alignment, int i13, TextPaint textPaint) {
        Spannable spannable2 = spannable;
        TextPaint textPaint2 = textPaint;
        p026bb.n.g(spannable2, "text");
        p026bb.n.g(pVar, "widthYogaMeasureMode");
        p026bb.n.g(pVar2, "heightYogaMeasureMode");
        p026bb.n.g(alignment, "alignment");
        p026bb.n.g(textPaint2, "paint");
        t tVar = f30793a;
        BoringLayout.Metrics metricsS = tVar.s(spannable2, textPaint2);
        Layout layoutG = tVar.g(spannable2, metricsS, f10, pVar, z10, i11, i12, alignment, i13, null, -1, textPaint2);
        int iC = (int) (Float.isNaN(f12) ? J.f29976a.c(4) : f12);
        int i14 = 0;
        Class<A6.d> cls = A6.d.class;
        Iterator itA = AbstractC1945c.a((A6.d[]) spannable2.getSpans(0, spannable2.length(), cls));
        int iMax = iC;
        while (itA.hasNext()) {
            iMax = Math.max(iMax, ((A6.d) itA.next()).getSize());
        }
        int i15 = iMax;
        while (i15 > iC) {
            if ((i10 == -1 || i10 == 0 || layoutG.getLineCount() <= i10) && ((pVar2 == com.facebook.yoga.p.UNDEFINED || layoutG.getHeight() <= f11) && (spannable2.length() != 1 || layoutG.getLineWidth(i14) <= f10))) {
                return;
            }
            int iMax2 = i15 - Math.max(1, (int) J.f29976a.c(1));
            float f13 = iMax2 / iMax;
            textPaint2.setTextSize(Math.max((int) (textPaint2.getTextSize() * f13), iC));
            Iterator itA2 = AbstractC1945c.a((A6.d[]) spannable2.getSpans(i14, spannable2.length(), cls));
            while (itA2.hasNext()) {
                A6.d dVar = (A6.d) itA2.next();
                spannable2.setSpan(new A6.d(Math.max((int) (dVar.getSize() * f13), iC)), spannable2.getSpanStart(dVar), spannable2.getSpanEnd(dVar), spannable2.getSpanFlags(dVar));
                spannable2.removeSpan(dVar);
            }
            if (metricsS != null) {
                metricsS = f30793a.s(spannable2, textPaint2);
            }
            layoutG = f30793a.g(spannable2, metricsS, f10, pVar, z10, i11, i12, alignment, i13, null, -1, textPaint2);
            spannable2 = spannable;
            textPaint2 = textPaint;
            i15 = iMax2;
            iMax = iMax;
            cls = cls;
            i14 = 0;
        }
    }

    private final void b(Context context, com.facebook.react.common.mapbuffer.a aVar, SpannableStringBuilder spannableStringBuilder, List list) {
        int count = aVar.getCount();
        int i10 = 0;
        int i11 = 0;
        while (i11 < count) {
            com.facebook.react.common.mapbuffer.a aVarU = aVar.u(i11);
            int length = spannableStringBuilder.length();
            r rVarA = r.a(aVarU.u(5));
            p026bb.n.f(rVarA, "fromMapBuffer(...)");
            spannableStringBuilder.append((CharSequence) u.f30810q.a(aVarU.getString(i10), rVarA.f30774p));
            int length2 = spannableStringBuilder.length();
            int i12 = aVarU.e(1) ? aVarU.getInt(1) : -1;
            if (aVarU.e(2) && aVarU.getBoolean(2)) {
                list.add(new A6.n(spannableStringBuilder.length() - 1, spannableStringBuilder.length(), new A6.q(i12, (int) J.j(aVarU.getDouble(3)), (int) J.j(aVarU.getDouble(4)))));
            } else {
                if (length2 >= length) {
                    L.e eVar = rVarA.f30783y;
                    if (eVar == null ? rVarA.f30782x == L.d.LINK : eVar == L.e.LINK) {
                        list.add(new A6.n(length, length2, new A6.f(i12)));
                    }
                    if (rVarA.f30760b) {
                        list.add(new A6.n(length, length2, new A6.g(rVarA.f30763e)));
                    }
                    if (rVarA.f30764f) {
                        list.add(new A6.n(length, length2, new A6.e(rVarA.f30765g)));
                    }
                    if (!Float.isNaN(rVarA.p())) {
                        list.add(new A6.n(length, length2, new A6.h(rVarA.p())));
                    }
                    if (!Float.isNaN(rVarA.o())) {
                        list.add(new A6.n(length, length2, new A6.a(rVarA.o())));
                    }
                    list.add(new A6.n(length, length2, new A6.d(rVarA.f30768j)));
                    if (rVarA.f30784z != -1 || rVarA.f30754A != -1 || rVarA.f30755B != null) {
                        int i13 = rVarA.f30784z;
                        int i14 = rVarA.f30754A;
                        String str = rVarA.f30756C;
                        String str2 = rVarA.f30755B;
                        AssetManager assets = context.getAssets();
                        p026bb.n.f(assets, "getAssets(...)");
                        list.add(new A6.n(length, length2, new A6.c(i13, i14, str, str2, assets)));
                    }
                    if (rVarA.f30779u) {
                        list.add(new A6.n(length, length2, new A6.m()));
                    }
                    if (rVarA.f30780v) {
                        list.add(new A6.n(length, length2, new A6.j()));
                    }
                    if ((rVarA.f30775q != 0.0f || rVarA.f30776r != 0.0f || rVarA.f30777s != 0.0f) && Color.alpha(rVarA.f30778t) != 0) {
                        list.add(new A6.n(length, length2, new A6.o(rVarA.f30775q, rVarA.f30776r, rVarA.f30777s, rVarA.f30778t)));
                    }
                    if (!Float.isNaN(rVarA.f())) {
                        list.add(new A6.n(length, length2, new A6.b(rVarA.f())));
                    }
                    list.add(new A6.n(length, length2, new A6.k(i12)));
                }
                i11++;
                count = count;
                i10 = 0;
            }
            count = count;
            i11++;
            count = count;
            i10 = 0;
        }
    }

    private final Spannable c(Context context, com.facebook.react.common.mapbuffer.a aVar) {
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList = new ArrayList(aVar.getCount());
        int count = aVar.getCount();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i11 >= count) {
                break;
            }
            com.facebook.react.common.mapbuffer.a aVarU = aVar.u(i11);
            r rVarA = r.a(aVarU.u(5));
            p026bb.n.f(rVarA, "fromMapBuffer(...)");
            String strA = u.f30810q.a(aVarU.getString(0), rVarA.x());
            sb2.append(strA);
            int length = strA.length();
            int i12 = aVarU.e(1) ? aVarU.getInt(1) : -1;
            boolean z10 = aVarU.e(2) && aVarU.getBoolean(2);
            double d10 = Double.NaN;
            double d11 = aVarU.e(3) ? aVarU.getDouble(3) : Double.NaN;
            if (aVarU.e(4)) {
                d10 = aVarU.getDouble(4);
            }
            arrayList.add(new b(rVarA, length, i12, z10, d11, d10));
            i11++;
        }
        SpannableString spannableString = new SpannableString(sb2);
        Iterator it = arrayList.iterator();
        p026bb.n.f(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            p026bb.n.f(next, "next(...)");
            b bVar = (b) next;
            int iB = bVar.b() + i10;
            int i13 = i10 == 0 ? 18 : 34;
            if (bVar.f()) {
                spannableString.setSpan(new A6.q(bVar.d(), (int) J.j(bVar.e()), (int) J.j(bVar.a())), i10, iB, i13);
            } else {
                if (bVar.c().q() == null ? bVar.c().b() == L.d.LINK : bVar.c().q() == L.e.LINK) {
                    spannableString.setSpan(new A6.f(bVar.d()), i10, iB, i13);
                }
                if (bVar.c().z()) {
                    spannableString.setSpan(new A6.g(bVar.c().d()), i10, iB, i13);
                }
                if (bVar.c().y()) {
                    spannableString.setSpan(new A6.e(bVar.c().c()), i10, iB, i13);
                }
                if (!Float.isNaN(bVar.c().p())) {
                    spannableString.setSpan(new A6.h(bVar.c().p()), i10, iB, i13);
                }
                if (!Float.isNaN(bVar.c().o())) {
                    spannableString.setSpan(new A6.a(bVar.c().o()), i10, iB, i13);
                }
                spannableString.setSpan(new A6.d(bVar.c().f30768j), i10, iB, i13);
                if (bVar.c().j() != -1 || bVar.c().k() != -1 || bVar.c().h() != null) {
                    int iJ = bVar.c().j();
                    int iK = bVar.c().k();
                    String strI = bVar.c().i();
                    String strH = bVar.c().h();
                    AssetManager assets = context.getAssets();
                    p026bb.n.f(assets, "getAssets(...)");
                    spannableString.setSpan(new A6.c(iJ, iK, strI, strH, assets), i10, iB, i13);
                }
                if (bVar.c().B()) {
                    spannableString.setSpan(new A6.m(), i10, iB, i13);
                }
                if (bVar.c().A()) {
                    spannableString.setSpan(new A6.j(), i10, iB, i13);
                }
                if ((bVar.c().u() != 0.0f || bVar.c().v() != 0.0f || bVar.c().w() != 0.0f) && Color.alpha(bVar.c().t()) != 0) {
                    spannableString.setSpan(new A6.o(bVar.c().u(), bVar.c().v(), bVar.c().w(), bVar.c().t()), i10, iB, i13);
                }
                if (!Float.isNaN(bVar.c().f())) {
                    spannableString.setSpan(new A6.b(bVar.c().f()), i10, iB, i13);
                }
                spannableString.setSpan(new A6.k(bVar.d()), i10, iB, i13);
            }
            i10 = iB;
        }
        return spannableString;
    }

    private final float d(Layout layout, float f10, com.facebook.yoga.p pVar, int i10) {
        if (pVar != com.facebook.yoga.p.EXACTLY) {
            float lineBottom = layout.getLineBottom(i10 - 1);
            if (pVar != com.facebook.yoga.p.AT_MOST || lineBottom <= f10) {
                return lineBottom;
            }
        }
        return f10;
    }

    private final int e(Layout layout, int i10) {
        return (i10 == -1 || i10 == 0) ? layout.getLineCount() : Math.min(i10, layout.getLineCount());
    }

    private final float f(Layout layout, Spanned spanned, float f10, com.facebook.yoga.p pVar, int i10) {
        return pVar == com.facebook.yoga.p.EXACTLY ? f10 : layout.getWidth();
    }

    private final Layout g(Spannable spannable, BoringLayout.Metrics metrics, float f10, com.facebook.yoga.p pVar, boolean z10, int i10, int i11, Layout.Alignment alignment, int i12, TextUtils.TruncateAt truncateAt, int i13, TextPaint textPaint) {
        if (metrics != null && (pVar == com.facebook.yoga.p.UNDEFINED || metrics.width <= ((float) Math.floor(f10)))) {
            BoringLayout boringLayoutMake = BoringLayout.make(spannable, textPaint, pVar == com.facebook.yoga.p.EXACTLY ? (int) Math.floor(f10) : metrics.width, alignment, 1.0f, 0.0f, metrics, z10);
            p026bb.n.f(boringLayoutMake, "make(...)");
            return boringLayoutMake;
        }
        int iCeil = (int) Math.ceil(Layout.getDesiredWidth(spannable, textPaint));
        int i14 = c.f30809b[pVar.ordinal()];
        if (i14 == 1) {
            iCeil = (int) Math.floor(f10);
        } else if (i14 == 2) {
            iCeil = Math.min(iCeil, (int) Math.floor(f10));
        }
        StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(spannable, 0, spannable.length(), textPaint, iCeil).setAlignment(alignment).setLineSpacing(0.0f, 1.0f).setIncludePad(z10).setBreakStrategy(i10).setHyphenationFrequency(i11);
        p026bb.n.f(hyphenationFrequency, "setHyphenationFrequency(...)");
        if (i13 != -1 && i13 != 0) {
            hyphenationFrequency.setEllipsize(truncateAt).setMaxLines(i13);
        }
        int i15 = Build.VERSION.SDK_INT;
        if (i15 >= 26) {
            hyphenationFrequency.setJustificationMode(i12);
        }
        if (i15 >= 28) {
            hyphenationFrequency.setUseLineSpacingFromFallbacks(true);
        }
        StaticLayout staticLayoutBuild = hyphenationFrequency.build();
        p026bb.n.f(staticLayoutBuild, "build(...)");
        return staticLayoutBuild;
    }

    private final Layout h(Spannable spannable, TextPaint textPaint, com.facebook.react.common.mapbuffer.a aVar, com.facebook.react.common.mapbuffer.a aVar2, float f10, com.facebook.yoga.p pVar, float f11, com.facebook.yoga.p pVar2) {
        BoringLayout.Metrics metricsS = s(spannable, textPaint);
        int iS = r.s(aVar2.getString(2));
        boolean z10 = aVar2.e(4) ? aVar2.getBoolean(4) : true;
        int iL = r.l(aVar2.getString(5));
        boolean z11 = aVar2.e(3) ? aVar2.getBoolean(3) : false;
        int i10 = aVar2.e(0) ? aVar2.getInt(0) : -1;
        TextUtils.TruncateAt truncateAtG = aVar2.e(1) ? r.g(aVar2.getString(1)) : null;
        String strO = o(aVar);
        Layout.Alignment alignmentN = n(aVar, spannable, strO);
        int iQ = q(strO);
        if (z11) {
            a(spannable, f10, com.facebook.yoga.p.EXACTLY, f11, pVar2, aVar2.e(6) ? (float) aVar2.getDouble(6) : Float.NaN, i10, z10, iS, iL, alignmentN, iQ, textPaint);
            iL = iL;
            alignmentN = alignmentN;
            iQ = iQ;
        }
        return g(spannable, metricsS, f10, pVar, z10, iS, iL, alignmentN, iQ, truncateAtG, i10, textPaint);
    }

    private final Layout i(Context context, com.facebook.react.common.mapbuffer.a aVar, com.facebook.react.common.mapbuffer.a aVar2, float f10, com.facebook.yoga.p pVar, float f11, com.facebook.yoga.p pVar2, o oVar) {
        TextPaint textPaintZ;
        Spannable spannableM = m(context, aVar, oVar);
        if (aVar.e(3)) {
            textPaintZ = ((A6.l[]) spannableM.getSpans(0, 0, A6.l.class))[0].a();
        } else {
            r rVarA = r.a(aVar.u(4));
            p026bb.n.f(rVarA, "fromMapBuffer(...)");
            textPaintZ = z(rVarA, context);
        }
        return h(spannableM, textPaintZ, aVar, aVar2, f10, pVar, f11, pVar2);
    }

    public static final PreparedLayout j(Context context, ReadableMapBuffer readableMapBuffer, ReadableMapBuffer readableMapBuffer2, float f10, com.facebook.yoga.p pVar, float f11, com.facebook.yoga.p pVar2, o oVar) {
        p026bb.n.g(context, "context");
        p026bb.n.g(readableMapBuffer, "attributedString");
        p026bb.n.g(readableMapBuffer2, "paragraphAttributes");
        p026bb.n.g(pVar, "widthYogaMeasureMode");
        p026bb.n.g(pVar2, "heightYogaMeasureMode");
        t tVar = f30793a;
        Spannable spannableM = tVar.m(context, readableMapBuffer, oVar);
        r rVarA = r.a(readableMapBuffer.u(4));
        p026bb.n.f(rVarA, "fromMapBuffer(...)");
        Layout layoutH = tVar.h(spannableM, tVar.x(rVarA, context), readableMapBuffer, readableMapBuffer2, f10, pVar, f11, pVar2);
        int i10 = readableMapBuffer2.e(0) ? readableMapBuffer2.getInt(0) : -1;
        return new PreparedLayout(layoutH, i10, tVar.r(layoutH, readableMapBuffer2, f11, pVar2, i10));
    }

    private final Spannable k(Context context, com.facebook.react.common.mapbuffer.a aVar, o oVar) {
        if (Q5.b.e()) {
            Spannable spannableC = c(context, aVar.u(2));
            if (oVar != null) {
                oVar.onPostProcessSpannable(spannableC);
            }
            return spannableC;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayList arrayList = new ArrayList();
        b(context, aVar.u(2), spannableStringBuilder, arrayList);
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((A6.n) arrayList.get((arrayList.size() - i10) - 1)).a(spannableStringBuilder, i10);
        }
        if (oVar != null) {
            oVar.onPostProcessSpannable(spannableStringBuilder);
        }
        return spannableStringBuilder;
    }

    private final Layout.Alignment n(com.facebook.react.common.mapbuffer.a aVar, Spannable spannable, String str) {
        boolean z10 = t(aVar) != TextDirectionHeuristics.FIRSTSTRONG_LTR.isRtl(spannable, 0, spannable.length());
        Layout.Alignment alignment = z10 ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        if (str == null) {
            return alignment;
        }
        if (p026bb.n.c(str, "center")) {
            return Layout.Alignment.ALIGN_CENTER;
        }
        if (p026bb.n.c(str, "right")) {
            return z10 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
        }
        return alignment;
    }

    private final String o(com.facebook.react.common.mapbuffer.a aVar) {
        if (!aVar.e(2)) {
            return null;
        }
        com.facebook.react.common.mapbuffer.a aVarU = aVar.u(2);
        if (aVarU.getCount() != 0) {
            com.facebook.react.common.mapbuffer.a aVarU2 = aVarU.u(0).u(5);
            if (aVarU2.e(12)) {
                return aVarU2.getString(12);
            }
        }
        return null;
    }

    public static final int p(com.facebook.react.common.mapbuffer.a aVar, Spannable spannable) {
        p026bb.n.g(aVar, "attributedString");
        p026bb.n.g(spannable, "spanned");
        t tVar = f30793a;
        Layout.Alignment alignmentN = tVar.n(aVar, spannable, tVar.o(aVar));
        boolean zIsRtl = TextDirectionHeuristics.FIRSTSTRONG_LTR.isRtl(spannable, 0, spannable.length());
        int i10 = c.f30808a[alignmentN.ordinal()];
        if (i10 == 1) {
            return zIsRtl ? 5 : 3;
        }
        if (i10 == 2) {
            return zIsRtl ? 3 : 5;
        }
        if (i10 == 3) {
            return 1;
        }
        throw new Ma.n();
    }

    private final int q(String str) {
        if (Build.VERSION.SDK_INT < 26) {
            return -1;
        }
        return (str == null || !p026bb.n.c(str, "justified")) ? 0 : 1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
    
        if (r4.equals("auto") == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003b, code lost:
    
        if (r4.equals("top") == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003e, code lost:
    
        return 0.0f;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final float r(android.text.Layout r3, com.facebook.react.common.mapbuffer.ReadableMapBuffer r4, float r5, com.facebook.yoga.p r6, int r7) {
        /*
            r2 = this;
            r0 = 8
            boolean r1 = r4.e(r0)
            if (r1 == 0) goto Ld
            java.lang.String r4 = r4.getString(r0)
            goto Le
        Ld:
            r4 = 0
        Le:
            r0 = 0
            if (r4 != 0) goto L12
            return r0
        L12:
            int r1 = r3.getHeight()
            int r7 = r2.e(r3, r7)
            float r3 = r2.d(r3, r5, r6, r7)
            float r5 = (float) r1
            int r6 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r6 <= 0) goto L24
            return r0
        L24:
            int r6 = r4.hashCode()
            switch(r6) {
                case -1383228885: goto L4d;
                case -1364013995: goto L3f;
                case 115029: goto L35;
                case 3005871: goto L2c;
                default: goto L2b;
            }
        L2b:
            goto L55
        L2c:
            java.lang.String r3 = "auto"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto L3e
            goto L55
        L35:
            java.lang.String r3 = "top"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto L3e
            goto L55
        L3e:
            return r0
        L3f:
            java.lang.String r6 = "center"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L48
            goto L55
        L48:
            float r3 = r3 - r5
            r4 = 1073741824(0x40000000, float:2.0)
            float r3 = r3 / r4
            return r3
        L4d:
            java.lang.String r6 = "bottom"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L6c
        L55:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r5 = "Invalid textAlignVertical: "
            r3.append(r5)
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = "ReactNative"
            p146k4.a.I(r4, r3)
            return r0
        L6c:
            float r3 = r3 - r5
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.text.t.r(android.text.Layout, com.facebook.react.common.mapbuffer.ReadableMapBuffer, float, com.facebook.yoga.p, int):float");
    }

    private final BoringLayout.Metrics s(Spannable spannable, TextPaint textPaint) {
        return Build.VERSION.SDK_INT < 33 ? BoringLayout.isBoring(spannable, textPaint) : BoringLayout.isBoring(spannable, textPaint, TextDirectionHeuristics.FIRSTSTRONG_LTR, true, null);
    }

    public static final WritableArray u(Context context, com.facebook.react.common.mapbuffer.a aVar, com.facebook.react.common.mapbuffer.a aVar2, float f10, float f11, o oVar) {
        p026bb.n.g(context, "context");
        p026bb.n.g(aVar, "attributedString");
        p026bb.n.g(aVar2, "paragraphAttributes");
        t tVar = f30793a;
        com.facebook.yoga.p pVar = com.facebook.yoga.p.EXACTLY;
        Layout layoutI = tVar.i(context, aVar, aVar2, f10, pVar, f11, pVar, oVar);
        CharSequence text = layoutI.getText();
        p026bb.n.f(text, "getText(...)");
        return com.facebook.react.views.text.b.a(text, layoutI, context);
    }

    public static final float[] v(PreparedLayout preparedLayout, float f10, com.facebook.yoga.p pVar, float f11, com.facebook.yoga.p pVar2) {
        p026bb.n.g(preparedLayout, "preparedLayout");
        p026bb.n.g(pVar, "widthYogaMeasureMode");
        p026bb.n.g(pVar2, "heightYogaMeasureMode");
        Layout layout = preparedLayout.getLayout();
        CharSequence text = layout.getText();
        p026bb.n.e(text, "null cannot be cast to non-null type android.text.Spanned");
        Spanned spanned = (Spanned) text;
        int maximumNumberOfLines = preparedLayout.getMaximumNumberOfLines();
        t tVar = f30793a;
        int iE = tVar.e(layout, maximumNumberOfLines);
        float f12 = tVar.f(layout, spanned, f10, pVar, iE);
        float fD = tVar.d(layout, f11, pVar2, iE);
        ArrayList arrayList = new ArrayList();
        J j10 = J.f29976a;
        arrayList.add(Float.valueOf(j10.e(f12)));
        arrayList.add(Float.valueOf(j10.e(fD)));
        a aVar = new a();
        int iY = 0;
        while (iY < spanned.length()) {
            iY = tVar.y(layout, spanned, f12, iE, iY, preparedLayout.getVerticalOffset(), aVar);
            if (aVar.d()) {
                J j11 = J.f29976a;
                arrayList.add(Float.valueOf(j11.e(aVar.c())));
                arrayList.add(Float.valueOf(j11.e(aVar.b())));
                arrayList.add(Float.valueOf(j11.e(aVar.e())));
                arrayList.add(Float.valueOf(j11.e(aVar.a())));
            }
        }
        float[] fArr = new float[arrayList.size()];
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = arrayList.get(i10);
            p026bb.n.f(obj, "get(...)");
            fArr[i10] = ((Number) obj).floatValue();
        }
        return fArr;
    }

    public static final long w(Context context, com.facebook.react.common.mapbuffer.a aVar, com.facebook.react.common.mapbuffer.a aVar2, float f10, com.facebook.yoga.p pVar, float f11, com.facebook.yoga.p pVar2, o oVar, float[] fArr) {
        p026bb.n.g(context, "context");
        p026bb.n.g(aVar, "attributedString");
        p026bb.n.g(aVar2, "paragraphAttributes");
        p026bb.n.g(pVar, "widthYogaMeasureMode");
        p026bb.n.g(pVar2, "heightYogaMeasureMode");
        t tVar = f30793a;
        Layout layoutI = tVar.i(context, aVar, aVar2, f10, pVar, f11, pVar2, oVar);
        int iY = 0;
        int i10 = aVar2.e(0) ? aVar2.getInt(0) : -1;
        CharSequence text = layoutI.getText();
        p026bb.n.e(text, "null cannot be cast to non-null type android.text.Spanned");
        Spanned spanned = (Spanned) text;
        int iE = tVar.e(layoutI, i10);
        float f12 = tVar.f(layoutI, spanned, f10, pVar, iE);
        float fD = tVar.d(layoutI, f11, pVar2, iE);
        if (fArr != null) {
            a aVar3 = new a();
            int i11 = 0;
            while (iY < spanned.length()) {
                iY = f30793a.y(layoutI, spanned, f12, iE, iY, 0.0f, aVar3);
                if (aVar3.d()) {
                    J j10 = J.f29976a;
                    fArr[i11] = j10.e(aVar3.c());
                    fArr[i11 + 1] = j10.e(aVar3.b());
                    i11 += 2;
                }
            }
        }
        J j11 = J.f29976a;
        return com.facebook.yoga.q.a(j11.e(f12), j11.e(fD));
    }

    private final TextPaint x(r rVar, Context context) {
        TextPaint textPaint = new TextPaint(1);
        B(textPaint, rVar, context);
        return textPaint;
    }

    private final int y(Layout layout, Spanned spanned, float f10, int i10, int i11, float f11, a aVar) {
        float primaryHorizontal;
        int iNextSpanTransition = spanned.nextSpanTransition(i11, spanned.length(), A6.q.class);
        A6.q[] qVarArr = (A6.q[]) spanned.getSpans(i11, iNextSpanTransition, A6.q.class);
        if (qVarArr.length == 0) {
            aVar.i(false);
            return iNextSpanTransition;
        }
        A5.a.a(qVarArr.length == 1);
        A6.q qVar = qVarArr[0];
        int spanStart = spanned.getSpanStart(qVar);
        int lineForOffset = layout.getLineForOffset(spanStart);
        boolean z10 = layout.getEllipsisCount(lineForOffset) > 0;
        if (lineForOffset > i10 || (z10 && spanStart >= layout.getLineStart(lineForOffset) + layout.getEllipsisStart(lineForOffset))) {
            aVar.h(Float.NaN);
            aVar.g(Float.NaN);
        } else {
            float fC = qVar.c();
            float fA = qVar.a();
            boolean zIsRtlCharAt = layout.isRtlCharAt(spanStart);
            boolean z11 = layout.getParagraphDirection(lineForOffset) == -1;
            if (spanStart == spanned.length() - 1) {
                float lineWidth = (spanned.length() <= 0 || spanned.charAt(layout.getLineEnd(lineForOffset) - 1) != '\n') ? layout.getLineWidth(lineForOffset) : layout.getLineMax(lineForOffset);
                if (z11) {
                    primaryHorizontal = f10 - lineWidth;
                } else {
                    primaryHorizontal = layout.getLineRight(lineForOffset);
                    primaryHorizontal -= fC;
                }
            } else {
                primaryHorizontal = z11 == zIsRtlCharAt ? layout.getPrimaryHorizontal(spanStart) : layout.getSecondaryHorizontal(spanStart);
                if (z11 && !zIsRtlCharAt) {
                    primaryHorizontal = f10 - (layout.getLineRight(lineForOffset) - primaryHorizontal);
                }
                if (zIsRtlCharAt) {
                    primaryHorizontal -= fC;
                }
            }
            aVar.h(layout.getLineBaseline(lineForOffset) - fA);
            aVar.g(primaryHorizontal);
        }
        aVar.h(aVar.c() + f11);
        aVar.i(true);
        aVar.j(qVar.c());
        aVar.f(qVar.a());
        return iNextSpanTransition;
    }

    private final TextPaint z(r rVar, Context context) {
        Object obj = f30795c.get();
        if (obj == null) {
            throw new IllegalStateException("Required value was null.");
        }
        TextPaint textPaint = (TextPaint) obj;
        textPaint.setTypeface(null);
        textPaint.setTextSize(12.0f);
        textPaint.setFakeBoldText(false);
        textPaint.setTextSkewX(0.0f);
        B(textPaint, rVar, context);
        return textPaint;
    }

    public final void A(int i10, Spannable spannable) {
        p026bb.n.g(spannable, "sp");
        f30796d.put(Integer.valueOf(i10), spannable);
    }

    public final void l(int i10) {
        f30796d.remove(Integer.valueOf(i10));
    }

    public final Spannable m(Context context, com.facebook.react.common.mapbuffer.a aVar, o oVar) {
        p026bb.n.g(context, "context");
        p026bb.n.g(aVar, "attributedString");
        if (!aVar.e(3)) {
            return k(context, aVar, oVar);
        }
        Object obj = f30796d.get(Integer.valueOf(aVar.getInt(3)));
        if (obj != null) {
            return (Spannable) obj;
        }
        throw new IllegalStateException("Required value was null.");
    }

    public final boolean t(com.facebook.react.common.mapbuffer.a aVar) {
        p026bb.n.g(aVar, "attributedString");
        if (!aVar.e(2)) {
            return false;
        }
        com.facebook.react.common.mapbuffer.a aVarU = aVar.u(2);
        if (aVarU.getCount() == 0) {
            return false;
        }
        com.facebook.react.common.mapbuffer.a aVarU2 = aVarU.u(0).u(5);
        return aVarU2.e(23) && r.n(aVarU2.getString(23)) == 1;
    }
}
