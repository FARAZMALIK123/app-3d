package net.fxgear.fitnshop;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import net.fxgear.fitnshop.d.l;

public class WebActivity extends Activity {

    /* renamed from: a  reason: collision with root package name */
    private final String f852a = WebActivity.class.getSimpleName();

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(2131296261);
        Intent intent = getIntent();
        String stringExtra = (intent == null || !intent.hasExtra("extra_url")) ? "" : intent.getStringExtra("extra_url");
        a();
        l lVar = new l(stringExtra, false);
        FragmentTransaction beginTransaction = getFragmentManager().beginTransaction();
        beginTransaction.setTransition(0);
        beginTransaction.add(2131165347, lVar, lVar.a());
        beginTransaction.commit();
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        h.b((Activity) this);
    }

    private void a() {
        Log.d(this.f852a, "ClearFragmentStack");
        FragmentManager fragmentManager = getFragmentManager();
        FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
        int backStackEntryCount = fragmentManager.getBackStackEntryCount();
        if (backStackEntryCount > 0) {
            String str = this.f852a;
            Log.e(str, "Remaing stack size(before) : " + backStackEntryCount);
            for (int i = 0; i < backStackEntryCount; i++) {
                Fragment findFragmentByTag = fragmentManager.findFragmentByTag(fragmentManager.getBackStackEntryAt(0).getName());
                String str2 = this.f852a;
                Log.e(str2, "Remove remaing stackFragment : " + findFragmentByTag.getTag());
                fragmentManager.popBackStackImmediate();
                beginTransaction.remove(findFragmentByTag);
            }
            String str3 = this.f852a;
            Log.e(str3, "Remaing stack size(after) : " + fragmentManager.getBackStackEntryCount());
        }
        beginTransaction.commit();
    }
}
