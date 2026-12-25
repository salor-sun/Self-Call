package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
class o implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final q f24015q;

    class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ v f24016q;

        a(v vVar) {
            this.f24016q = vVar;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            i iVarK = this.f24016q.k();
            this.f24016q.m();
            F.r((ViewGroup) iVarK.f23938Y.getParent(), o.this.f24015q).n();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    o(q qVar) {
        this.f24015q = qVar;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        v vVarT;
        if (FragmentContainerView.class.getName().equals(str)) {
            return new FragmentContainerView(context, attributeSet, this.f24015q);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p269t1.c.f43187a);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(p269t1.c.f43188b);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(p269t1.c.f43189c, -1);
        String string = typedArrayObtainStyledAttributes.getString(p269t1.c.f43190d);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue == null || !m.b(context.getClassLoader(), attributeValue)) {
            return null;
        }
        int id = view != null ? view.getId() : 0;
        if (id == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        i iVarG0 = resourceId != -1 ? this.f24015q.g0(resourceId) : null;
        if (iVarG0 == null && string != null) {
            iVarG0 = this.f24015q.h0(string);
        }
        if (iVarG0 == null && id != -1) {
            iVarG0 = this.f24015q.g0(id);
        }
        if (iVarG0 == null) {
            iVarG0 = this.f24015q.s0().a(context.getClassLoader(), attributeValue);
            iVarG0.f23918E = true;
            iVarG0.f23927N = resourceId != 0 ? resourceId : id;
            iVarG0.f23928O = id;
            iVarG0.f23929P = string;
            iVarG0.f23919F = true;
            q qVar = this.f24015q;
            iVarG0.f23923J = qVar;
            iVarG0.f23924K = qVar.u0();
            iVarG0.Q0(this.f24015q.u0().q(), attributeSet, iVarG0.f23958r);
            vVarT = this.f24015q.h(iVarG0);
            if (q.H0(2)) {
                Log.v("FragmentManager", "Fragment " + iVarG0 + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        } else {
            if (iVarG0.f23919F) {
                throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
            }
            iVarG0.f23919F = true;
            q qVar2 = this.f24015q;
            iVarG0.f23923J = qVar2;
            iVarG0.f23924K = qVar2.u0();
            iVarG0.Q0(this.f24015q.u0().q(), attributeSet, iVarG0.f23958r);
            vVarT = this.f24015q.t(iVarG0);
            if (q.H0(2)) {
                Log.v("FragmentManager", "Retained Fragment " + iVarG0 + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        }
        ViewGroup viewGroup = (ViewGroup) view;
        p297v1.c.g(iVarG0, viewGroup);
        iVarG0.f23937X = viewGroup;
        vVarT.m();
        vVarT.j();
        View view2 = iVarG0.f23938Y;
        if (view2 == null) {
            throw new IllegalStateException("Fragment " + attributeValue + " did not create a view.");
        }
        if (resourceId != 0) {
            view2.setId(resourceId);
        }
        if (iVarG0.f23938Y.getTag() == null) {
            iVarG0.f23938Y.setTag(string);
        }
        iVarG0.f23938Y.addOnAttachStateChangeListener(new a(vVarT));
        return iVarG0.f23938Y;
    }
}
