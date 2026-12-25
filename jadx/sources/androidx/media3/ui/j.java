package androidx.media3.ui;

import G1.AbstractC0879a;
import G1.Y;
import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class j extends FrameLayout implements SubtitleView.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final androidx.media3.ui.a f25406q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final WebView f25407r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private List f25408s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private T2.a f25409t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f25410u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f25411v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f25412w;

    class a extends WebView {
        a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // android.webkit.WebView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            super.onTouchEvent(motionEvent);
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            super.performClick();
            return false;
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f25414a;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            f25414a = iArr;
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25414a[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25414a[Layout.Alignment.ALIGN_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public j(Context context) {
        this(context, null);
    }

    private static int b(int i10) {
        if (i10 != 1) {
            return i10 != 2 ? 0 : -100;
        }
        return -50;
    }

    private static String c(Layout.Alignment alignment) {
        if (alignment == null) {
            return "center";
        }
        int i10 = b.f25414a[alignment.ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? "center" : "end";
        }
        return "start";
    }

    private static String d(T2.a aVar) {
        int i10 = aVar.f16664d;
        if (i10 == 1) {
            return Y.J("1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", androidx.media3.ui.b.b(aVar.f16665e));
        }
        if (i10 == 2) {
            return Y.J("0.1em 0.12em 0.15em %s", androidx.media3.ui.b.b(aVar.f16665e));
        }
        if (i10 != 3) {
            return i10 != 4 ? "unset" : Y.J("-0.05em -0.05em 0.15em %s", androidx.media3.ui.b.b(aVar.f16665e));
        }
        return Y.J("0.06em 0.08em 0.15em %s", androidx.media3.ui.b.b(aVar.f16665e));
    }

    private String e(int i10, float f10) {
        float f11 = i.f(i10, f10, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        return f11 == -3.4028235E38f ? "unset" : Y.J("%.2fpx", Float.valueOf(f11 / getContext().getResources().getDisplayMetrics().density));
    }

    private static String f(int i10) {
        if (i10 != 1) {
            return i10 != 2 ? "horizontal-tb" : "vertical-lr";
        }
        return "vertical-rl";
    }

    private static String h(F1.a aVar) {
        float f10 = aVar.f5027q;
        if (f10 == 0.0f) {
            return "";
        }
        int i10 = aVar.f5026p;
        return Y.J("%s(%.2fdeg)", (i10 == 2 || i10 == 1) ? "skewY" : "skewX", Float.valueOf(f10));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:28:0x0109  */
    /* JADX WARN: Code duplicated, block: B:31:0x0124  */
    /* JADX WARN: Code duplicated, block: B:32:0x0127  */
    /* JADX WARN: Code duplicated, block: B:35:0x013a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x013c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x013e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0145 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0148  */
    /* JADX WARN: Code duplicated, block: B:43:0x014f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x015c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0186  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:64:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:65:0x01fa  */
    private void i() {
        float f10;
        String strJ;
        int iB;
        boolean z10;
        String str;
        float f11;
        String strJ2;
        int i10;
        int i11;
        String str2;
        String str3;
        Object obj;
        String str4;
        c.b bVarA;
        Layout.Alignment alignment;
        String str5;
        boolean z11;
        StringBuilder sb2 = new StringBuilder();
        float f12 = 1.2f;
        sb2.append(Y.J("<body><div style='-webkit-user-select:none;position:fixed;top:0;bottom:0;left:0;right:0;color:%s;font-size:%s;line-height:%.2f;text-shadow:%s;'>", androidx.media3.ui.b.b(this.f25409t.f16661a), e(this.f25411v, this.f25410u), Float.valueOf(1.2f), d(this.f25409t)));
        HashMap map = new HashMap();
        map.put(androidx.media3.ui.b.a("default_bg"), Y.J("background-color:%s;", androidx.media3.ui.b.b(this.f25409t.f16662b)));
        int i12 = 0;
        while (i12 < this.f25408s.size()) {
            F1.a aVar = (F1.a) this.f25408s.get(i12);
            float f13 = aVar.f5018h;
            float f14 = f13 != -3.4028235E38f ? f13 * 100.0f : 50.0f;
            int iB2 = b(aVar.f5019i);
            float f15 = aVar.f5015e;
            float f16 = f12;
            if (f15 != -3.4028235E38f) {
                if (aVar.f5016f != 1) {
                    String strJ3 = Y.J("%.2f%%", Float.valueOf(f15 * 100.0f));
                    iB = aVar.f5026p == 1 ? -b(aVar.f5017g) : b(aVar.f5017g);
                    f10 = -3.4028235E38f;
                    str = strJ3;
                    z10 = false;
                } else {
                    f10 = -3.4028235E38f;
                    if (f15 >= 0.0f) {
                        strJ = Y.J("%.2fem", Float.valueOf(f15 * f16));
                        z10 = false;
                        iB = 0;
                    } else {
                        strJ = Y.J("%.2fem", Float.valueOf(((-f15) - 1.0f) * f16));
                        iB = 0;
                        z10 = true;
                    }
                }
                f11 = aVar.f5020j;
                if (f11 != f10) {
                    strJ2 = Y.J("%.2f%%", Float.valueOf(f11 * 100.0f));
                } else {
                    strJ2 = "fit-content";
                }
                String str6 = strJ2;
                String strC = c(aVar.f5012b);
                String strF = f(aVar.f5026p);
                String strE = e(aVar.f5024n, aVar.f5025o);
                if (aVar.f5022l) {
                    i10 = aVar.f5023m;
                } else {
                    i10 = this.f25409t.f16663c;
                }
                String strB = androidx.media3.ui.b.b(i10);
                i11 = aVar.f5026p;
                str2 = "right";
                if (i11 != 1) {
                    if (z10) {
                        str2 = "left";
                    }
                    str3 = str2;
                    obj = "top";
                } else if (i11 != 2) {
                    str3 = z10 ? "bottom" : "top";
                    obj = "left";
                } else {
                    if (!z10) {
                        str2 = "left";
                    }
                    str3 = str2;
                    obj = "top";
                }
                if (i11 != 2 || i11 == 1) {
                    str4 = Snapshot.HEIGHT;
                    int i13 = iB;
                    iB = iB2;
                    iB2 = i13;
                } else {
                    str4 = Snapshot.WIDTH;
                }
                String str7 = str4;
                bVarA = c.a(aVar.f5011a, getContext().getResources().getDisplayMetrics().density);
                for (String str8 : map.keySet()) {
                    str5 = (String) map.put(str8, (String) map.get(str8));
                    if (str5 != null || str5.equals(map.get(str8))) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    AbstractC0879a.g(z11);
                }
                sb2.append(Y.J("<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", Integer.valueOf(i12), obj, Float.valueOf(f14), str3, str, str7, str6, strC, strF, strE, strB, Integer.valueOf(iB2), Integer.valueOf(iB), h(aVar)));
                sb2.append(Y.J("<span class='%s'>", "default_bg"));
                alignment = aVar.f5013c;
                if (alignment != null) {
                    sb2.append(Y.J("<span style='display:inline-block; text-align:%s;'>", c(alignment)));
                    sb2.append(bVarA.f25360a);
                    sb2.append("</span>");
                } else {
                    sb2.append(bVarA.f25360a);
                }
                sb2.append("</span>");
                sb2.append("</div>");
                i12++;
                f12 = f16;
            } else {
                f10 = -3.4028235E38f;
                strJ = Y.J("%.2f%%", Float.valueOf((1.0f - this.f25412w) * 100.0f));
                iB = -100;
                z10 = false;
            }
            str = strJ;
            f11 = aVar.f5020j;
            if (f11 != f10) {
                strJ2 = Y.J("%.2f%%", Float.valueOf(f11 * 100.0f));
            } else {
                strJ2 = "fit-content";
            }
            String str9 = strJ2;
            String strC2 = c(aVar.f5012b);
            String strF2 = f(aVar.f5026p);
            String strE2 = e(aVar.f5024n, aVar.f5025o);
            if (aVar.f5022l) {
                i10 = aVar.f5023m;
            } else {
                i10 = this.f25409t.f16663c;
            }
            String strB2 = androidx.media3.ui.b.b(i10);
            i11 = aVar.f5026p;
            str2 = "right";
            if (i11 != 1) {
                if (z10) {
                    str2 = "left";
                }
                str3 = str2;
                obj = "top";
            } else if (i11 != 2) {
                str3 = z10 ? "bottom" : "top";
                obj = "left";
            } else {
                if (!z10) {
                    str2 = "left";
                }
                str3 = str2;
                obj = "top";
            }
            if (i11 != 2) {
                str4 = Snapshot.HEIGHT;
                int i14 = iB;
                iB = iB2;
                iB2 = i14;
            } else {
                str4 = Snapshot.HEIGHT;
                int i15 = iB;
                iB = iB2;
                iB2 = i15;
            }
            String str10 = str4;
            bVarA = c.a(aVar.f5011a, getContext().getResources().getDisplayMetrics().density);
            while (r10.hasNext()) {
                str5 = (String) map.put(str8, (String) map.get(str8));
                if (str5 != null) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                AbstractC0879a.g(z11);
            }
            sb2.append(Y.J("<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", Integer.valueOf(i12), obj, Float.valueOf(f14), str3, str, str10, str9, strC2, strF2, strE2, strB2, Integer.valueOf(iB2), Integer.valueOf(iB), h(aVar)));
            sb2.append(Y.J("<span class='%s'>", "default_bg"));
            alignment = aVar.f5013c;
            if (alignment != null) {
                sb2.append(Y.J("<span style='display:inline-block; text-align:%s;'>", c(alignment)));
                sb2.append(bVarA.f25360a);
                sb2.append("</span>");
            } else {
                sb2.append(bVarA.f25360a);
            }
            sb2.append("</span>");
            sb2.append("</div>");
            i12++;
            f12 = f16;
        }
        sb2.append("</div></body></html>");
        StringBuilder sb3 = new StringBuilder();
        sb3.append("<html><head><style>");
        for (String str11 : map.keySet()) {
            sb3.append(str11);
            sb3.append("{");
            sb3.append((String) map.get(str11));
            sb3.append("}");
        }
        sb3.append("</style></head>");
        sb2.insert(0, (CharSequence) sb3);
        this.f25407r.loadData(Base64.encodeToString(sb2.toString().getBytes(StandardCharsets.UTF_8), 1), "text/html", "base64");
    }

    @Override // androidx.media3.ui.SubtitleView.a
    public void a(List list, T2.a aVar, float f10, int i10, float f11) {
        this.f25409t = aVar;
        this.f25410u = f10;
        this.f25411v = i10;
        this.f25412w = f11;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            F1.a aVar2 = (F1.a) list.get(i11);
            if (aVar2.f5014d != null) {
                arrayList.add(aVar2);
            } else {
                arrayList2.add(aVar2);
            }
        }
        if (!this.f25408s.isEmpty() || !arrayList2.isEmpty()) {
            this.f25408s = arrayList2;
            i();
        }
        this.f25406q.a(arrayList, aVar, f10, i10, f11);
        invalidate();
    }

    public void g() {
        this.f25407r.destroy();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (!z10 || this.f25408s.isEmpty()) {
            return;
        }
        i();
    }

    public j(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f25408s = Collections.EMPTY_LIST;
        this.f25409t = T2.a.f16660g;
        this.f25410u = 0.0533f;
        this.f25411v = 0;
        this.f25412w = 0.08f;
        androidx.media3.ui.a aVar = new androidx.media3.ui.a(context, attributeSet);
        this.f25406q = aVar;
        a aVar2 = new a(context, attributeSet);
        this.f25407r = aVar2;
        aVar2.setBackgroundColor(0);
        addView(aVar);
        addView(aVar2);
    }
}
