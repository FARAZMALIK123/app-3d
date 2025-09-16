package net.fxgear.fitnshop;

import android.app.Application;
import android.content.Context;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import net.fxgear.fitnshop.e.b;
import net.fxgear.fitnshop.e.f;

public class ApplicationClass extends Application {

    /* renamed from: a  reason: collision with root package name */
    public static Context f763a;

    /* renamed from: b  reason: collision with root package name */
    private final String f764b = ApplicationClass.class.getSimpleName();
    private final int c = 2;
    private int d = 0;
    private LinkedHashMap<String, ArrayList<b.a.C0035a>> e;

    public void onCreate() {
        super.onCreate();
        f763a = getApplicationContext();
        h.a(f763a);
        h.a();
        f.a(f763a, h.f1164b.u);
    }

    public void a(LinkedHashMap<String, ArrayList<b.a.C0035a>> linkedHashMap) {
        this.e = linkedHashMap;
    }

    public LinkedHashMap<String, ArrayList<b.a.C0035a>> a() {
        return this.e;
    }
}
