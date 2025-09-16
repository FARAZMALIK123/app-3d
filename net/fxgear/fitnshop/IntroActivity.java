package net.fxgear.fitnshop;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import java.util.Set;
import net.fxgear.fitnshop.IntroLayout;

public class IntroActivity extends Activity implements IntroLayout.a {

    /* renamed from: a  reason: collision with root package name */
    private final String f846a = "IntroActivity";

    public void a() {
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(2131296260);
        IntroLayout introLayout = (IntroLayout) findViewById(2131165429);
        introLayout.a((IntroLayout.a) this);
        Intent intent = getIntent();
        i.c("IntroActivity", "[L] onCreate()+ " + intent);
        Set<String> categories = intent.getCategories();
        if (categories == null || !categories.contains("android.intent.category.LAUNCHER")) {
            intent.setAction("android.intent.action.MAIN");
            intent.setClass(this, FitNShopMainActivity.class);
            intent.setFlags(268468224);
            startActivity(intent);
            finish();
            return;
        }
        introLayout.a(1000);
        introLayout.b(1000);
        introLayout.a();
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        Log.e("IntroActivity", "[L] Intro onDestroy()+ ");
    }

    public void b() {
        Intent intent = new Intent(this, FitNShopMainActivity.class);
        intent.setFlags(268468224);
        startActivity(intent);
        finish();
    }
}
