package net.fxgear.fitnshop.d;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Fragment;
import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.view.Display;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import java.util.ArrayList;
import net.fxgear.GlobalDefine;
import net.fxgear.fitnshop.ApplicationClass;

/* compiled from: BaseFragment */
public abstract class BaseFragment extends Fragment {

    /* renamed from: a  reason: collision with root package name */
    protected int f973a = 0;

    /* renamed from: b  reason: collision with root package name */
    protected Context f974b = ApplicationClass.f763a;
    protected View c;
    private final String d = "BaseFragment";
    private int e;

    public abstract String a();

    public abstract boolean b();

    public abstract void c();

    public abstract void d();

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Display defaultDisplay = getActivity().getWindowManager().getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        this.e = point.x;
    }

    public void onDestroy() {
        this.c = null;
        super.onDestroy();
    }

    public void a(int i) {
        this.f973a = i;
    }

    /* access modifiers changed from: protected */
    public Animator b(int i) {
        ObjectAnimator objectAnimator;
        switch (i) {
            case 1:
                objectAnimator = ObjectAnimator.ofFloat(this, "translationX", new float[]{(float) this.e, 0.0f});
                break;
            case 2:
                objectAnimator = ObjectAnimator.ofFloat(this, "translationX", new float[]{0.0f, (float) (-this.e)});
                break;
            case 3:
                objectAnimator = ObjectAnimator.ofFloat(this, "translationX", new float[]{(float) (-this.e), 0.0f});
                break;
            case 4:
                objectAnimator = ObjectAnimator.ofFloat(this, "translationX", new float[]{0.0f, (float) this.e});
                break;
            default:
                objectAnimator = null;
                break;
        }
        if (objectAnimator == null) {
            return null;
        }
        objectAnimator.setDuration(400);
        objectAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        ArrayList arrayList = new ArrayList();
        arrayList.add(objectAnimator);
        if (i == 2) {
            arrayList.add(ObjectAnimator.ofFloat(this, "translationX", new float[]{GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE}).setDuration(0));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(arrayList);
        return animatorSet;
    }
}
