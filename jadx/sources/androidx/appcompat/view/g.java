package androidx.appcompat.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.widget.O;
import androidx.appcompat.widget.h0;
import androidx.core.view.AbstractC1736b;
import androidx.core.view.AbstractC1781y;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p099h.j;

/* JADX INFO: loaded from: classes.dex */
public class g extends MenuInflater {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Class[] f20420e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final Class[] f20421f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object[] f20422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object[] f20423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Context f20424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f20425d;

    private static class a implements MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Class[] f20426c = {MenuItem.class};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f20427a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Method f20428b;

        public a(Object obj, String str) {
            this.f20427a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f20428b = cls.getMethod(str, f20426c);
            } catch (Exception e10) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e10);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f20428b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f20428b.invoke(this.f20427a, menuItem)).booleanValue();
                }
                this.f20428b.invoke(this.f20427a, menuItem);
                return true;
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    private class b {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        AbstractC1736b f20429A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private CharSequence f20430B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private CharSequence f20431C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private ColorStateList f20432D = null;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        private PorterDuff.Mode f20433E = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Menu f20435a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f20436b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f20437c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f20438d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f20439e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f20440f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f20441g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f20442h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f20443i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f20444j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private CharSequence f20445k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private CharSequence f20446l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f20447m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private char f20448n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f20449o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private char f20450p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f20451q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f20452r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f20453s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f20454t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private boolean f20455u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f20456v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f20457w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private String f20458x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private String f20459y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private String f20460z;

        public b(Menu menu) {
            this.f20435a = menu;
            h();
        }

        private char c(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        private Object e(String str, Class[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, g.this.f20424c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return constructor.newInstance(objArr);
            } catch (Exception e10) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e10);
                return null;
            }
        }

        private void i(MenuItem menuItem) {
            boolean z10 = false;
            menuItem.setChecked(this.f20453s).setVisible(this.f20454t).setEnabled(this.f20455u).setCheckable(this.f20452r >= 1).setTitleCondensed(this.f20446l).setIcon(this.f20447m);
            int i10 = this.f20456v;
            if (i10 >= 0) {
                menuItem.setShowAsAction(i10);
            }
            if (this.f20460z != null) {
                if (g.this.f20424c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new a(g.this.b(), this.f20460z));
            }
            if (this.f20452r >= 2) {
                if (menuItem instanceof androidx.appcompat.view.menu.g) {
                    ((androidx.appcompat.view.menu.g) menuItem).t(true);
                } else if (menuItem instanceof p169m.c) {
                    ((p169m.c) menuItem).h(true);
                }
            }
            String str = this.f20458x;
            if (str != null) {
                menuItem.setActionView((View) e(str, g.f20420e, g.this.f20422a));
                z10 = true;
            }
            int i11 = this.f20457w;
            if (i11 > 0) {
                if (z10) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i11);
                }
            }
            AbstractC1736b abstractC1736b = this.f20429A;
            if (abstractC1736b != null) {
                AbstractC1781y.a(menuItem, abstractC1736b);
            }
            AbstractC1781y.c(menuItem, this.f20430B);
            AbstractC1781y.g(menuItem, this.f20431C);
            AbstractC1781y.b(menuItem, this.f20448n, this.f20449o);
            AbstractC1781y.f(menuItem, this.f20450p, this.f20451q);
            PorterDuff.Mode mode = this.f20433E;
            if (mode != null) {
                AbstractC1781y.e(menuItem, mode);
            }
            ColorStateList colorStateList = this.f20432D;
            if (colorStateList != null) {
                AbstractC1781y.d(menuItem, colorStateList);
            }
        }

        public void a() {
            this.f20442h = true;
            i(this.f20435a.add(this.f20436b, this.f20443i, this.f20444j, this.f20445k));
        }

        public SubMenu b() {
            this.f20442h = true;
            SubMenu subMenuAddSubMenu = this.f20435a.addSubMenu(this.f20436b, this.f20443i, this.f20444j, this.f20445k);
            i(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        public boolean d() {
            return this.f20442h;
        }

        public void f(AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = g.this.f20424c.obtainStyledAttributes(attributeSet, j.f36474o1);
            this.f20436b = typedArrayObtainStyledAttributes.getResourceId(j.f36484q1, 0);
            this.f20437c = typedArrayObtainStyledAttributes.getInt(j.f36494s1, 0);
            this.f20438d = typedArrayObtainStyledAttributes.getInt(j.f36499t1, 0);
            this.f20439e = typedArrayObtainStyledAttributes.getInt(j.f36504u1, 0);
            this.f20440f = typedArrayObtainStyledAttributes.getBoolean(j.f36489r1, true);
            this.f20441g = typedArrayObtainStyledAttributes.getBoolean(j.f36479p1, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        public void g(AttributeSet attributeSet) {
            h0 h0VarU = h0.u(g.this.f20424c, attributeSet, j.f36509v1);
            this.f20443i = h0VarU.n(j.f36524y1, 0);
            this.f20444j = (h0VarU.k(j.f36287B1, this.f20437c) & (-65536)) | (h0VarU.k(j.f36292C1, this.f20438d) & 65535);
            this.f20445k = h0VarU.p(j.f36297D1);
            this.f20446l = h0VarU.p(j.f36302E1);
            this.f20447m = h0VarU.n(j.f36514w1, 0);
            this.f20448n = c(h0VarU.o(j.f36307F1));
            this.f20449o = h0VarU.k(j.f36342M1, 4096);
            this.f20450p = c(h0VarU.o(j.f36312G1));
            this.f20451q = h0VarU.k(j.f36362Q1, 4096);
            if (h0VarU.s(j.f36317H1)) {
                this.f20452r = h0VarU.a(j.f36317H1, false) ? 1 : 0;
            } else {
                this.f20452r = this.f20439e;
            }
            this.f20453s = h0VarU.a(j.f36529z1, false);
            this.f20454t = h0VarU.a(j.f36282A1, this.f20440f);
            this.f20455u = h0VarU.a(j.f36519x1, this.f20441g);
            this.f20456v = h0VarU.k(j.f36367R1, -1);
            this.f20460z = h0VarU.o(j.f36322I1);
            this.f20457w = h0VarU.n(j.f36327J1, 0);
            this.f20458x = h0VarU.o(j.f36337L1);
            String strO = h0VarU.o(j.f36332K1);
            this.f20459y = strO;
            boolean z10 = strO != null;
            if (z10 && this.f20457w == 0 && this.f20458x == null) {
                this.f20429A = (AbstractC1736b) e(strO, g.f20421f, g.this.f20423b);
            } else {
                if (z10) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.f20429A = null;
            }
            this.f20430B = h0VarU.p(j.f36347N1);
            this.f20431C = h0VarU.p(j.f36372S1);
            if (h0VarU.s(j.f36357P1)) {
                this.f20433E = O.e(h0VarU.k(j.f36357P1, -1), this.f20433E);
            } else {
                this.f20433E = null;
            }
            if (h0VarU.s(j.f36352O1)) {
                this.f20432D = h0VarU.c(j.f36352O1);
            } else {
                this.f20432D = null;
            }
            h0VarU.x();
            this.f20442h = false;
        }

        public void h() {
            this.f20436b = 0;
            this.f20437c = 0;
            this.f20438d = 0;
            this.f20439e = 0;
            this.f20440f = true;
            this.f20441g = true;
        }
    }

    static {
        Class[] clsArr = {Context.class};
        f20420e = clsArr;
        f20421f = clsArr;
    }

    public g(Context context) {
        super(context);
        this.f20424c = context;
        Object[] objArr = {context};
        this.f20422a = objArr;
        this.f20423b = objArr;
    }

    private Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    private void c(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        b bVar = new b(menu);
        int eventType = xmlPullParser.getEventType();
        do {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("menu")) {
                    eventType = xmlPullParser.next();
                    break;
                }
                throw new RuntimeException("Expecting menu, got " + name);
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        boolean z10 = false;
        boolean z11 = false;
        String str = null;
        while (!z10) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != 2) {
                if (eventType == 3) {
                    String name2 = xmlPullParser.getName();
                    if (z11 && name2.equals(str)) {
                        z11 = false;
                        str = null;
                    } else if (name2.equals("group")) {
                        bVar.h();
                    } else if (name2.equals("item")) {
                        if (!bVar.d()) {
                            AbstractC1736b abstractC1736b = bVar.f20429A;
                            if (abstractC1736b == null || !abstractC1736b.a()) {
                                bVar.a();
                            } else {
                                bVar.b();
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z10 = true;
                    }
                }
            } else if (!z11) {
                String name3 = xmlPullParser.getName();
                if (name3.equals("group")) {
                    bVar.f(attributeSet);
                } else if (name3.equals("item")) {
                    bVar.g(attributeSet);
                } else if (name3.equals("menu")) {
                    c(xmlPullParser, attributeSet, bVar.b());
                } else {
                    str = name3;
                    z11 = true;
                }
            }
            eventType = xmlPullParser.next();
        }
    }

    Object b() {
        if (this.f20425d == null) {
            this.f20425d = a(this.f20424c);
        }
        return this.f20425d;
    }

    @Override // android.view.MenuInflater
    public void inflate(int i10, Menu menu) {
        if (!(menu instanceof Z0.a)) {
            super.inflate(i10, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z10 = false;
        try {
            try {
                layout = this.f20424c.getResources().getLayout(i10);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof androidx.appcompat.view.menu.e) {
                    androidx.appcompat.view.menu.e eVar = (androidx.appcompat.view.menu.e) menu;
                    if (eVar.H()) {
                        eVar.i0();
                        z10 = true;
                    }
                }
                c(layout, attributeSetAsAttributeSet, menu);
                if (z10) {
                    ((androidx.appcompat.view.menu.e) menu).h0();
                }
                if (layout != null) {
                    layout.close();
                }
            } catch (IOException e10) {
                throw new InflateException("Error inflating menu XML", e10);
            } catch (XmlPullParserException e11) {
                throw new InflateException("Error inflating menu XML", e11);
            }
        } catch (Throwable th) {
            if (z10) {
                ((androidx.appcompat.view.menu.e) menu).h0();
            }
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
