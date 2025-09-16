package net.fxgear.fitnshop;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import net.fxgear.GlobalDefine;

public class IntroLayout extends RelativeLayout implements Animation.AnimationListener {

    /* renamed from: a  reason: collision with root package name */
    private final String f847a = "IntroLayout";

    /* renamed from: b  reason: collision with root package name */
    private final int f848b = -723724;
    private final float c = 0.6f;
    private final int d = 1000;
    private final float e = 1.0f;
    private final float f = GlobalDefine.DEFAULT_AUTO_FILTER_VALUE;
    private long g = 1000;
    /* access modifiers changed from: private */
    public AlphaAnimation h;
    private a i;
    private final int j = 99;
    private Handler k = new Handler() {
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message != null && message.what == 99) {
                Log.d("IntroLayout", "mAnimationHandler - MSG_ALPHA_FADE_OUT_ANIMATION");
                IntroLayout.this.startAnimation(IntroLayout.this.h);
            }
        }
    };

    public interface a {
        void a();

        void b();
    }

    public void onAnimationRepeat(Animation animation) {
    }

    public IntroLayout(Context context) {
        super(context);
        a(context);
    }

    public IntroLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    private void a(Context context) {
        View inflate = inflate(getContext(), 2131296305, this);
        if (h.f1164b.l()) {
            inflate.setBackgroundColor(-723724);
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getSize(point);
            ImageView imageView = (ImageView) inflate.findViewById(2131165367);
            Drawable a2 = android.support.v4.b.a.a(context, 2131099863);
            float f2 = ((float) point.x) * 0.6f;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) f2, (int) ((((float) a2.getIntrinsicHeight()) * f2) / ((float) a2.getIntrinsicWidth())));
            layoutParams.addRule(13);
            imageView.setLayoutParams(layoutParams);
            imageView.setBackground(a2);
        }
        this.h = new AlphaAnimation(1.0f, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE);
        this.h.setDuration(1000);
        this.h.setAnimationListener(this);
        this.h.setFillAfter(true);
    }

    public void a(long j2) {
        Log.d("IntroLayout", "SetDisplayTime : " + j2);
        this.g = j2;
    }

    public void b(long j2) {
        Log.d("IntroLayout", "SetFadeOutTime : " + j2);
        this.h.setDuration(j2);
    }

    public void a(a aVar) {
        this.i = aVar;
    }

    public void a() {
        Log.d("IntroLayout", "StartAnimation");
        this.k.sendEmptyMessageDelayed(99, this.g);
    }

    public void onAnimationStart(Animation animation) {
        if (this.i != null) {
            this.i.a();
        }
    }

    public void onAnimationEnd(Animation animation) {
        Log.d("IntroLayout", "onAnimationEnd");
        if (animation != null && animation.equals(this.h)) {
            setVisibility(8);
            if (this.i != null) {
                this.i.b();
            }
        }
    }
}
