package net.fxgear.fitnshop;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.RelativeLayout;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import net.fxgear.GlobalDefine;
import net.fxgear.a.a;
import net.fxgear.fitnshop.FNSMainMenu;
import net.fxgear.fitnshop.a.c;
import net.fxgear.fitnshop.a.d;
import net.fxgear.fitnshop.a.e;
import net.fxgear.fitnshop.c.b;
import net.fxgear.fitnshop.c.d;
import net.fxgear.fitnshop.d.g;
import net.fxgear.fitnshop.d.h;
import net.fxgear.fitnshop.d.j;
import net.fxgear.fitnshop.d.k;
import net.fxgear.fitnshop.d.l;
import net.fxgear.fitnshop.d.m;
import net.fxgear.fitnshop.e.b;
import net.fxgear.fitnshop.e.d;
import net.fxgear.fitnshop.e.f;
import net.fxgear.fittingmodenative.c;
import org.json.JSONException;
import org.json.JSONObject;

public class FitNShopMainActivity extends Activity implements View.OnClickListener {
    /* access modifiers changed from: private */
    public d A;
    /* access modifiers changed from: private */
    public boolean B = false;
    /* access modifiers changed from: private */
    public c.d C = null;
    private net.fxgear.fitnshop.a.d D = null;
    private Animation.AnimationListener E = new Animation.AnimationListener() {
        public void onAnimationRepeat(Animation animation) {
        }

        public void onAnimationStart(Animation animation) {
        }

        public void onAnimationEnd(Animation animation) {
            if (animation != null && animation.equals(FitNShopMainActivity.this.h)) {
                FitNShopMainActivity.this.b(true);
            }
        }
    };
    private FNSMainMenu.b F = new FNSMainMenu.b() {
        public boolean a() {
            if (FitNShopMainActivity.this.o() || !FitNShopMainActivity.this.a()) {
                return false;
            }
            AnonymousClass1 r0 = new Runnable() {
                public void run() {
                    FitNShopMainActivity.this.n();
                }
            };
            f.a("SIDE_HOME_CLI", "");
            FitNShopMainActivity.this.a((Runnable) r0);
            return true;
        }

        public boolean a(final int i) {
            if (FitNShopMainActivity.this.o() || !FitNShopMainActivity.this.a()) {
                return false;
            }
            AnonymousClass2 r0 = null;
            if (i < FitNShopMainActivity.this.u.size()) {
                r0 = new Runnable() {
                    public void run() {
                        b.a aVar = (b.a) FitNShopMainActivity.this.u.get(i);
                        if (aVar == null || aVar.d().length != h.d.length) {
                            if (FitNShopMainActivity.this.q == null || FitNShopMainActivity.this.q.getStatus() == AsyncTask.Status.FINISHED) {
                                b unused = FitNShopMainActivity.this.q = new b(i);
                                FitNShopMainActivity.this.q.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
                                return;
                            }
                            Log.e(FitNShopMainActivity.this.f802a, "Task running.");
                        } else if (FitNShopMainActivity.this.b(aVar)) {
                            f.a("SIDE_CLI_PRDVIEW_DONE", "");
                        }
                    }
                };
            }
            f.a("SIDE_BRAND_CLI", "");
            FitNShopMainActivity.this.a((Runnable) r0);
            return true;
        }

        public boolean b() {
            if (!FitNShopMainActivity.this.o() && FitNShopMainActivity.this.a()) {
                boolean z = true;
                if (Build.VERSION.SDK_INT >= 23 && android.support.v4.b.a.a(FitNShopMainActivity.this.getApplicationContext(), "android.permission.CAMERA") == -1) {
                    z = false;
                }
                if (z) {
                    AnonymousClass3 r0 = new Runnable() {
                        public void run() {
                            FitNShopMainActivity.this.a("add_video", (String) null, "FNSMainMenu");
                        }
                    };
                    f.a("SIDE_MIRROR_CLI", "");
                    FitNShopMainActivity.this.a((Runnable) r0);
                } else {
                    net.fxgear.fitnshop.c.b bVar = new net.fxgear.fitnshop.c.b(FitNShopMainActivity.this, 2);
                    bVar.a((String) null);
                    bVar.b(FitNShopMainActivity.this.getResources().getString(a.g.camera_access_required));
                    bVar.c(FitNShopMainActivity.this.getResources().getString(2131361829));
                    bVar.d(FitNShopMainActivity.this.getResources().getString(2131361832));
                    bVar.a((b.a) new b.a() {
                        public void a(net.fxgear.fitnshop.c.b bVar) {
                            bVar.dismiss();
                        }

                        public void b(net.fxgear.fitnshop.c.b bVar) {
                            android.support.v4.a.a.a(FitNShopMainActivity.this, new String[]{"android.permission.CAMERA"}, 0);
                            bVar.dismiss();
                        }
                    });
                    bVar.show();
                }
            }
            return false;
        }

        public void d() {
            Log.d(FitNShopMainActivity.this.f802a, "OnReachBottom()+");
            if (h.d(FitNShopMainActivity.this.getApplicationContext()) && FitNShopMainActivity.this.t > FitNShopMainActivity.this.u.size()) {
                FitNShopMainActivity.this.a(false);
            }
        }

        public boolean c() {
            if (FitNShopMainActivity.this.o() || !FitNShopMainActivity.this.a()) {
                return false;
            }
            FitNShopMainActivity.this.a((Runnable) new Runnable() {
                public void run() {
                    String string = FitNShopMainActivity.this.getResources().getString(2131361945);
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("title", string);
                    } catch (JSONException e) {
                        Log.e(FitNShopMainActivity.this.f802a, "[ERROR] :: JSONException, failed to put title");
                        e.printStackTrace();
                    }
                    FitNShopMainActivity.this.a((net.fxgear.fitnshop.d.b) new h(0, jSONObject.toString()), 0);
                }
            });
            return true;
        }

        public void e() {
            if (!FitNShopMainActivity.this.o() && FitNShopMainActivity.this.a()) {
                FitNShopMainActivity.this.a((Runnable) new Runnable() {
                    public void run() {
                    }
                });
            }
        }
    };
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final String f802a = FitNShopMainActivity.class.getSimpleName();

    /* renamed from: b  reason: collision with root package name */
    private final int f803b = 0;
    private final int c = 1;
    private final String d = "market://details?id=";
    private final long e = 400;
    private TranslateAnimation f;
    private TranslateAnimation g;
    /* access modifiers changed from: private */
    public TranslateAnimation h;
    private AlphaAnimation i;
    private AlphaAnimation j;
    private float k;
    private net.fxgear.fitnshop.a.f l;
    /* access modifiers changed from: private */
    public FNSMainMenu m;
    private View n;
    /* access modifiers changed from: private */
    public RelativeLayout o;
    /* access modifiers changed from: private */
    public d.e p;
    /* access modifiers changed from: private */
    public b q;
    private net.fxgear.fitnshop.c.b r;
    private net.fxgear.fitnshop.c.a s;
    /* access modifiers changed from: private */
    public int t;
    /* access modifiers changed from: private */
    public ArrayList<b.a> u;
    private ArrayList<a> v;
    private int w = 0;
    private String x = GlobalDefine.GENDER_WOMAN_STRING;
    /* access modifiers changed from: private */
    public boolean y = true;
    /* access modifiers changed from: private */
    public d.c z;

    public class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f837a;

        /* renamed from: b  reason: collision with root package name */
        public final String f838b;

        public a(String str, String str2) {
            this.f837a = str;
            this.f838b = str2;
        }
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        final net.fxgear.fitnshop.d.b bVar;
        super.onCreate(bundle);
        Log.i(this.f802a, "onCreate()+");
        j();
        h.f1163a = false;
        setContentView(2131296258);
        if (Build.VERSION.SDK_INT >= 23 && android.support.v4.b.a.a(getApplicationContext(), "android.permission.WRITE_EXTERNAL_STORAGE") == -1) {
            android.support.v4.a.a.a(this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 1);
        }
        i();
        if (!h.f1164b.d()) {
            k();
        }
        this.C = c.a((Context) this, (c.b) new c.b() {
            public void a() {
            }

            public void a(boolean z) {
                boolean unused = FitNShopMainActivity.this.B = z;
                c.d unused2 = FitNShopMainActivity.this.C = null;
            }
        });
        long a2 = h.a(e.a((Context) this, "fs_image"));
        if (10485760 > a2) {
            String a3 = h.a(10485760 - a2);
            net.fxgear.fitnshop.c.b bVar2 = new net.fxgear.fitnshop.c.b(this, 1);
            bVar2.a(getResources().getString(2131361835));
            bVar2.b(String.format(getResources().getString(2131361831), new Object[]{a3}));
            bVar2.c(getResources().getString(2131361832));
            bVar2.setCancelable(false);
            bVar2.a((b.a) new b.a() {
                public void b(net.fxgear.fitnshop.c.b bVar) {
                }

                public void a(net.fxgear.fitnshop.c.b bVar) {
                    bVar.dismiss();
                    FitNShopMainActivity.this.finish();
                }
            });
            bVar2.show();
        }
        d.b bVar3 = new d.b();
        bVar3.c = 30;
        bVar3.d = (long) Math.round(((float) Runtime.getRuntime().maxMemory()) * 0.15f);
        bVar3.f899b = new c.a();
        bVar3.f899b.f886a = "FNS_NATIVE_DISK_CACHE";
        bVar3.f899b.f887b = 10485760;
        this.D = new net.fxgear.fitnshop.a.d(this, "FNS_NATIVE", bVar3);
        e.a aVar = new e.a(this, "fs_image");
        aVar.a(0.25f);
        this.l = new net.fxgear.fitnshop.a.f(getApplicationContext(), Integer.MAX_VALUE);
        this.l.a(getFragmentManager(), aVar);
        if (h.f1164b.k()) {
            bVar = new m();
        } else if (h.f1164b.c()) {
            bVar = new net.fxgear.fitnshop.d.c(this.D, (b.a) null);
        } else if (h.f1164b.b()) {
            bVar = new g(this.l);
        } else {
            bVar = new net.fxgear.fitnshop.d.f(this.l);
        }
        a(bVar, 1);
        if (h.d(this)) {
            a(false);
        } else {
            this.o.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                public void onGlobalLayout() {
                    FitNShopMainActivity.this.o.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    bVar.d();
                }
            });
        }
    }

    private void i() {
        this.u = new ArrayList<>();
        this.v = new ArrayList<>();
        this.v.add(new a(GlobalDefine.GENDER_WOMAN_STRING, getResources().getString(2131361892)));
        this.v.add(new a(GlobalDefine.GENDER_MAN_STRING, getResources().getString(2131361890)));
        this.v.add(new a("girl", getResources().getString(2131361889)));
        this.v.add(new a("boy", getResources().getString(2131361888)));
        this.k = getResources().getDimension(2131034465);
        this.f = new TranslateAnimation(GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, this.k, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE);
        this.f.setInterpolator(new AccelerateDecelerateInterpolator());
        this.f.setDuration(400);
        this.f.setFillAfter(true);
        this.g = new TranslateAnimation(this.k, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE);
        this.g.setInterpolator(new AccelerateDecelerateInterpolator());
        this.g.setDuration(400);
        this.g.setFillAfter(true);
        this.h = new TranslateAnimation(-this.k, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE);
        this.h.setInterpolator(new AccelerateDecelerateInterpolator());
        this.h.setDuration(400);
        this.h.setAnimationListener(this.E);
        this.i = new AlphaAnimation(GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, 1.0f);
        this.i.setDuration(400);
        this.j = new AlphaAnimation(1.0f, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE);
        this.j.setDuration(400);
        this.o = (RelativeLayout) findViewById(2131165347);
        this.m = (FNSMainMenu) findViewById(2131165430);
        this.n = findViewById(2131165431);
        this.m.a(this.F);
        this.n.setOnClickListener(this);
        b(false);
    }

    private void j() {
        GlobalDefine.SetServerInfo(h.f1164b.n, h.f1164b.t, h.f1164b.u, h.f1164b.y, h.f1164b.p, h.f1164b.r, h.f1164b.s);
    }

    private void k() {
        net.fxgear.fitnshop.e.d.a(getApplicationContext(), (d.f) new d.f() {
            public void a() {
            }

            public void a(int i, Object obj) {
                if (i != -2) {
                    String b2 = FitNShopMainActivity.this.f802a;
                    Log.e(b2, "ERROR :: CheckApplicationVersion(), resultCode : " + i);
                } else if (obj != null && (obj instanceof d.b.a)) {
                    try {
                        boolean z = false;
                        PackageInfo packageInfo = FitNShopMainActivity.this.getPackageManager().getPackageInfo(FitNShopMainActivity.this.getPackageName(), 0);
                        d.b.a aVar = (d.b.a) obj;
                        if (aVar != null && packageInfo.versionCode < aVar.d) {
                            FitNShopMainActivity fitNShopMainActivity = FitNShopMainActivity.this;
                            if (packageInfo.versionCode < aVar.e) {
                                z = true;
                            }
                            fitNShopMainActivity.a(z, aVar.c);
                        }
                    } catch (PackageManager.NameNotFoundException e) {
                        e.printStackTrace();
                    }
                }
            }
        });
    }

    /* access modifiers changed from: private */
    public void a(boolean z2, final String str) {
        int i2 = z2 ? 1 : 2;
        Resources resources = getResources();
        net.fxgear.fitnshop.c.b bVar = new net.fxgear.fitnshop.c.b(this, i2);
        bVar.a(resources.getString(2131361826));
        bVar.b(resources.getString(2131361825));
        bVar.c(resources.getString(2131361957));
        bVar.d(resources.getString(2131361958));
        bVar.a((b.a) new b.a() {
            public void a(net.fxgear.fitnshop.c.b bVar) {
                String str = str;
                if (str == null) {
                    str = "market://details?id=" + FitNShopMainActivity.this.getPackageName();
                }
                FitNShopMainActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            }

            public void b(net.fxgear.fitnshop.c.b bVar) {
                bVar.dismiss();
            }
        });
        bVar.setCancelable(false);
        bVar.show();
    }

    public void a(boolean z2) {
        Log.i(this.f802a, "RequestBrandList()+");
        if (!h.d(getApplicationContext())) {
            Fragment m2 = m();
            if (m2 instanceof net.fxgear.fitnshop.d.b) {
                ((net.fxgear.fitnshop.d.b) m2).d();
            }
        } else if (this.y) {
            l();
        } else if (!h.f1164b.k()) {
            if (this.p != null) {
                this.p.a();
                this.p = null;
            }
            d.e.a aVar = new d.e.a();
            if (h.f1164b.b() || h.f1164b.c()) {
                if (this.u.isEmpty()) {
                    aVar.e = 0;
                    aVar.f = 20;
                } else {
                    aVar.e = this.u.size() - 1;
                    aVar.f = 20;
                }
            } else if (z2) {
                aVar.f1139a = 0;
                aVar.f1140b = 20;
                aVar.c = 0;
                aVar.d = 20;
            } else if (this.u.isEmpty()) {
                aVar.f1139a = 0;
                aVar.f1140b = 20;
                aVar.c = 0;
                aVar.d = 20;
                aVar.e = 0;
                aVar.f = 20;
            } else {
                aVar.e = this.u.size() - 1;
                aVar.f = 20;
            }
            this.p = net.fxgear.fitnshop.e.d.a(this, aVar, new d.f() {
                public void a() {
                    FitNShopMainActivity.this.q();
                }

                /* JADX WARNING: Removed duplicated region for block: B:22:0x005e  */
                /* JADX WARNING: Removed duplicated region for block: B:62:0x017b  */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public void a(int r10, java.lang.Object r11) {
                    /*
                        r9 = this;
                        net.fxgear.fitnshop.FitNShopMainActivity r0 = net.fxgear.fitnshop.FitNShopMainActivity.this
                        r0.r()
                        r0 = 0
                        r1 = 1
                        r2 = -2
                        if (r10 != r2) goto L_0x0199
                        if (r11 == 0) goto L_0x018d
                        boolean r10 = r11 instanceof net.fxgear.fitnshop.e.d.e.b
                        if (r10 == 0) goto L_0x018d
                        net.fxgear.fitnshop.e.d$e$b r11 = (net.fxgear.fitnshop.e.d.e.b) r11
                        net.fxgear.fitnshop.e.a r10 = r11.f1142b
                        net.fxgear.fitnshop.e.b r2 = r11.c
                        r3 = 0
                        if (r10 == 0) goto L_0x0029
                        net.fxgear.fitnshop.FitNShopMainActivity r4 = net.fxgear.fitnshop.FitNShopMainActivity.this
                        android.app.Fragment r4 = r4.m()
                        boolean r5 = r4 instanceof net.fxgear.fitnshop.d.f
                        if (r5 == 0) goto L_0x004e
                        net.fxgear.fitnshop.d.f r4 = (net.fxgear.fitnshop.d.f) r4
                        r4.a((net.fxgear.fitnshop.e.a) r10)
                        goto L_0x004e
                    L_0x0029:
                        net.fxgear.fitnshop.g r10 = net.fxgear.fitnshop.h.f1164b
                        boolean r10 = r10.b()
                        if (r10 == 0) goto L_0x0041
                        net.fxgear.fitnshop.FitNShopMainActivity r10 = net.fxgear.fitnshop.FitNShopMainActivity.this
                        android.app.Fragment r10 = r10.m()
                        boolean r4 = r10 instanceof net.fxgear.fitnshop.d.g
                        if (r4 == 0) goto L_0x004e
                        net.fxgear.fitnshop.d.g r10 = (net.fxgear.fitnshop.d.g) r10
                        r10.e()
                        goto L_0x004e
                    L_0x0041:
                        net.fxgear.fitnshop.e.d$e$a r10 = r11.f1141a
                        int r10 = r10.d
                        if (r10 > 0) goto L_0x0050
                        net.fxgear.fitnshop.e.d$e$a r10 = r11.f1141a
                        int r10 = r10.f1140b
                        if (r10 <= 0) goto L_0x004e
                        goto L_0x0050
                    L_0x004e:
                        r10 = 0
                        goto L_0x005c
                    L_0x0050:
                        net.fxgear.fitnshop.FitNShopMainActivity r10 = net.fxgear.fitnshop.FitNShopMainActivity.this
                        java.lang.String r10 = r10.f802a
                        java.lang.String r4 = "AD item response data error."
                        android.util.Log.e(r10, r4)
                        r10 = 1
                    L_0x005c:
                        if (r2 == 0) goto L_0x017b
                        java.util.ArrayList r4 = new java.util.ArrayList
                        r4.<init>()
                        net.fxgear.fitnshop.g r5 = net.fxgear.fitnshop.h.f1164b
                        boolean r5 = r5.l
                        if (r5 == 0) goto L_0x00d7
                        net.fxgear.fitnshop.FitNShopMainActivity r5 = net.fxgear.fitnshop.FitNShopMainActivity.this
                        net.fxgear.fitnshop.ApplicationClass r5 = r5.s()
                        java.util.LinkedHashMap<java.lang.String, java.util.ArrayList<net.fxgear.fitnshop.e.b$a$a>> r6 = r11.d
                        r5.a(r6)
                        net.fxgear.fitnshop.e.b$a[] r2 = r2.d
                        if (r2 == 0) goto L_0x00ca
                    L_0x0078:
                        int r1 = r2.length
                        if (r3 >= r1) goto L_0x0089
                        r1 = r2[r3]
                        int r5 = r1.b()
                        int r6 = net.fxgear.fitnshop.h.c
                        if (r5 != r6) goto L_0x0086
                        goto L_0x008a
                    L_0x0086:
                        int r3 = r3 + 1
                        goto L_0x0078
                    L_0x0089:
                        r1 = r0
                    L_0x008a:
                        if (r1 == 0) goto L_0x00c7
                        java.util.LinkedHashMap<java.lang.String, java.util.ArrayList<net.fxgear.fitnshop.e.b$a$a>> r11 = r11.d
                        r1.a((java.util.LinkedHashMap<java.lang.String, java.util.ArrayList<net.fxgear.fitnshop.e.b.a.C0035a>>) r11)
                        net.fxgear.fitnshop.FitNShopMainActivity r11 = net.fxgear.fitnshop.FitNShopMainActivity.this
                        java.util.ArrayList r11 = r11.u
                        if (r11 == 0) goto L_0x00b8
                        net.fxgear.fitnshop.FitNShopMainActivity r11 = net.fxgear.fitnshop.FitNShopMainActivity.this
                        java.util.ArrayList r11 = r11.u
                        r11.add(r1)
                        java.lang.String r11 = r1.c()
                        r4.add(r11)
                        net.fxgear.fitnshop.FitNShopMainActivity r11 = net.fxgear.fitnshop.FitNShopMainActivity.this
                        net.fxgear.fitnshop.FitNShopMainActivity r2 = net.fxgear.fitnshop.FitNShopMainActivity.this
                        java.util.ArrayList r2 = r2.u
                        int r2 = r2.size()
                        int unused = r11.t = r2
                    L_0x00b8:
                        net.fxgear.fitnshop.FitNShopMainActivity r11 = net.fxgear.fitnshop.FitNShopMainActivity.this
                        android.app.Fragment r11 = r11.m()
                        boolean r2 = r11 instanceof net.fxgear.fitnshop.d.c
                        if (r2 == 0) goto L_0x00c7
                        net.fxgear.fitnshop.d.c r11 = (net.fxgear.fitnshop.d.c) r11
                        r11.a((net.fxgear.fitnshop.e.b.a) r1)
                    L_0x00c7:
                        r1 = r10
                        goto L_0x01a4
                    L_0x00ca:
                        net.fxgear.fitnshop.FitNShopMainActivity r10 = net.fxgear.fitnshop.FitNShopMainActivity.this
                        java.lang.String r10 = r10.f802a
                        java.lang.String r11 = "ERROR :: brand item response data error."
                        android.util.Log.e(r10, r11)
                        goto L_0x01a4
                    L_0x00d7:
                        net.fxgear.fitnshop.FitNShopMainActivity r5 = net.fxgear.fitnshop.FitNShopMainActivity.this
                        int r6 = r2.c
                        int unused = r5.t = r6
                        net.fxgear.fitnshop.FitNShopMainActivity r5 = net.fxgear.fitnshop.FitNShopMainActivity.this
                        java.util.ArrayList r5 = r5.u
                        if (r5 == 0) goto L_0x0126
                        net.fxgear.fitnshop.FitNShopMainActivity r5 = net.fxgear.fitnshop.FitNShopMainActivity.this
                        java.util.ArrayList r5 = r5.u
                        boolean r5 = r5.isEmpty()
                        if (r5 == 0) goto L_0x0126
                        net.fxgear.fitnshop.FitNShopMainActivity r5 = net.fxgear.fitnshop.FitNShopMainActivity.this
                        net.fxgear.fitnshop.ApplicationClass r5 = r5.s()
                        java.util.LinkedHashMap<java.lang.String, java.util.ArrayList<net.fxgear.fitnshop.e.b$a$a>> r6 = r11.d
                        r5.a(r6)
                        net.fxgear.fitnshop.e.b$a r5 = new net.fxgear.fitnshop.e.b$a
                        r6 = -1
                        net.fxgear.fitnshop.FitNShopMainActivity r7 = net.fxgear.fitnshop.FitNShopMainActivity.this
                        android.content.res.Resources r7 = r7.getResources()
                        r8 = 2131361823(0x7f0a001f, float:1.834341E38)
                        java.lang.String r7 = r7.getString(r8)
                        r5.<init>(r6, r7)
                        java.util.LinkedHashMap<java.lang.String, java.util.ArrayList<net.fxgear.fitnshop.e.b$a$a>> r11 = r11.d
                        r5.a((java.util.LinkedHashMap<java.lang.String, java.util.ArrayList<net.fxgear.fitnshop.e.b.a.C0035a>>) r11)
                        net.fxgear.fitnshop.FitNShopMainActivity r11 = net.fxgear.fitnshop.FitNShopMainActivity.this
                        java.util.ArrayList r11 = r11.u
                        r11.add(r5)
                        java.lang.String r11 = r5.c()
                        r4.add(r11)
                        goto L_0x0127
                    L_0x0126:
                        r5 = r0
                    L_0x0127:
                        net.fxgear.fitnshop.e.b$a[] r11 = r2.d
                        if (r11 == 0) goto L_0x016f
                    L_0x012b:
                        int r1 = r11.length
                        if (r3 >= r1) goto L_0x0143
                        r1 = r11[r3]
                        net.fxgear.fitnshop.FitNShopMainActivity r2 = net.fxgear.fitnshop.FitNShopMainActivity.this
                        java.util.ArrayList r2 = r2.u
                        r2.add(r1)
                        java.lang.String r1 = r1.c()
                        r4.add(r1)
                        int r3 = r3 + 1
                        goto L_0x012b
                    L_0x0143:
                        net.fxgear.fitnshop.FitNShopMainActivity r11 = net.fxgear.fitnshop.FitNShopMainActivity.this
                        net.fxgear.fitnshop.FNSMainMenu r11 = r11.m
                        if (r11 == 0) goto L_0x0154
                        net.fxgear.fitnshop.FitNShopMainActivity r11 = net.fxgear.fitnshop.FitNShopMainActivity.this
                        net.fxgear.fitnshop.FNSMainMenu r11 = r11.m
                        r11.a((java.util.ArrayList<java.lang.String>) r4)
                    L_0x0154:
                        net.fxgear.fitnshop.g r11 = net.fxgear.fitnshop.h.f1164b
                        boolean r11 = r11.c()
                        if (r11 == 0) goto L_0x00c7
                        if (r5 == 0) goto L_0x00c7
                        net.fxgear.fitnshop.FitNShopMainActivity r11 = net.fxgear.fitnshop.FitNShopMainActivity.this
                        android.app.Fragment r11 = r11.m()
                        boolean r1 = r11 instanceof net.fxgear.fitnshop.d.c
                        if (r1 == 0) goto L_0x00c7
                        net.fxgear.fitnshop.d.c r11 = (net.fxgear.fitnshop.d.c) r11
                        r11.a((net.fxgear.fitnshop.e.b.a) r5)
                        goto L_0x00c7
                    L_0x016f:
                        net.fxgear.fitnshop.FitNShopMainActivity r10 = net.fxgear.fitnshop.FitNShopMainActivity.this
                        java.lang.String r10 = r10.f802a
                        java.lang.String r11 = "ERROR :: brand item response data error."
                        android.util.Log.e(r10, r11)
                        goto L_0x01a4
                    L_0x017b:
                        net.fxgear.fitnshop.e.d$e$a r11 = r11.f1141a
                        int r11 = r11.f
                        if (r11 <= 0) goto L_0x00c7
                        net.fxgear.fitnshop.FitNShopMainActivity r10 = net.fxgear.fitnshop.FitNShopMainActivity.this
                        java.lang.String r10 = r10.f802a
                        java.lang.String r11 = "ERROR :: brand item response data error."
                        android.util.Log.e(r10, r11)
                        goto L_0x01a4
                    L_0x018d:
                        net.fxgear.fitnshop.FitNShopMainActivity r10 = net.fxgear.fitnshop.FitNShopMainActivity.this
                        java.lang.String r10 = r10.f802a
                        java.lang.String r11 = "ERROR :: invalid data error."
                        android.util.Log.e(r10, r11)
                        goto L_0x01a4
                    L_0x0199:
                        net.fxgear.fitnshop.FitNShopMainActivity r10 = net.fxgear.fitnshop.FitNShopMainActivity.this
                        java.lang.String r10 = r10.f802a
                        java.lang.String r11 = "ERROR :: Network error"
                        android.util.Log.e(r10, r11)
                    L_0x01a4:
                        if (r1 == 0) goto L_0x01b5
                        net.fxgear.fitnshop.FitNShopMainActivity r10 = net.fxgear.fitnshop.FitNShopMainActivity.this
                        android.app.Fragment r10 = r10.m()
                        boolean r11 = r10 instanceof net.fxgear.fitnshop.d.b
                        if (r11 == 0) goto L_0x01b5
                        net.fxgear.fitnshop.d.b r10 = (net.fxgear.fitnshop.d.b) r10
                        r10.d()
                    L_0x01b5:
                        net.fxgear.fitnshop.FitNShopMainActivity r10 = net.fxgear.fitnshop.FitNShopMainActivity.this
                        net.fxgear.fitnshop.e.d.e unused = r10.p = r0
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: net.fxgear.fitnshop.FitNShopMainActivity.AnonymousClass15.a(int, java.lang.Object):void");
                }
            });
        }
    }

    private void l() {
        Log.i(this.f802a, "CheckAvailableClothes()+");
        if (this.z != null) {
            this.z.a();
            this.z = null;
        }
        String[] a2 = d.a(getApplicationContext()).a();
        if (a2 != null) {
            this.z = net.fxgear.fitnshop.e.d.a(a2, (d.f) new d.f() {
                public void a() {
                    FitNShopMainActivity.this.q();
                }

                public void a(int i, Object obj) {
                    Fragment e;
                    FitNShopMainActivity.this.r();
                    d.c unused = FitNShopMainActivity.this.z = null;
                    boolean z = true;
                    if (i == -2) {
                        if (obj != null) {
                            if (obj instanceof String[]) {
                                String[] strArr = (String[]) obj;
                                for (String a2 : strArr) {
                                    d.a(FitNShopMainActivity.this.getApplicationContext()).a(a2);
                                }
                                if (strArr.length > 0 && (e = FitNShopMainActivity.this.m()) != null && (e instanceof net.fxgear.fitnshop.d.b)) {
                                    Log.d(FitNShopMainActivity.this.f802a, "Refresh fragment.");
                                    ((net.fxgear.fitnshop.d.b) e).c();
                                }
                            } else {
                                Log.e(FitNShopMainActivity.this.f802a, "ERROR :: invalid data error.");
                            }
                        }
                        z = false;
                    } else {
                        Log.e(FitNShopMainActivity.this.f802a, "ERROR :: Network error");
                    }
                    if (z) {
                        Fragment e2 = FitNShopMainActivity.this.m();
                        if (e2 instanceof net.fxgear.fitnshop.d.b) {
                            ((net.fxgear.fitnshop.d.b) e2).d();
                            return;
                        }
                        return;
                    }
                    boolean unused2 = FitNShopMainActivity.this.y = false;
                    FitNShopMainActivity.this.a(false);
                }
            });
            return;
        }
        this.y = false;
        a(false);
    }

    /* access modifiers changed from: private */
    public Fragment m() {
        return getFragmentManager().findFragmentById(2131165347);
    }

    /* access modifiers changed from: private */
    public void n() {
        Log.d(this.f802a, "ClearFragmentStack");
        FragmentManager fragmentManager = getFragmentManager();
        FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
        int backStackEntryCount = fragmentManager.getBackStackEntryCount();
        if (backStackEntryCount > 0) {
            String str = this.f802a;
            Log.e(str, "Remaing stack size(before) : " + backStackEntryCount);
            for (int i2 = 0; i2 < backStackEntryCount; i2++) {
                Fragment findFragmentByTag = fragmentManager.findFragmentByTag(fragmentManager.getBackStackEntryAt(0).getName());
                String str2 = this.f802a;
                Log.e(str2, "Remove remaing stackFragment : " + findFragmentByTag.getTag());
                fragmentManager.popBackStackImmediate();
                beginTransaction.remove(findFragmentByTag);
            }
            String str3 = this.f802a;
            Log.e(str3, "Remaing stack size(after) : " + fragmentManager.getBackStackEntryCount());
        }
        beginTransaction.commit();
    }

    /* access modifiers changed from: private */
    public void a(net.fxgear.fitnshop.d.b bVar, int i2) {
        String str = this.f802a;
        Log.d(str, "AddFragment()+, fragmentFlag: " + i2);
        if (bVar != null) {
            String a2 = bVar.a();
            if (i2 != 0) {
                n();
                FragmentTransaction beginTransaction = getFragmentManager().beginTransaction();
                beginTransaction.setTransition(0);
                beginTransaction.add(2131165347, bVar, a2);
                beginTransaction.commit();
                return;
            }
            FragmentTransaction beginTransaction2 = getFragmentManager().beginTransaction();
            beginTransaction2.setTransition(0);
            Fragment m2 = m();
            if (m2 != null) {
                beginTransaction2.hide(m2);
            }
            beginTransaction2.add(2131165347, bVar, a2);
            beginTransaction2.addToBackStack(a2);
            beginTransaction2.commit();
        }
    }

    public boolean a() {
        return this.m.getVisibility() != 8;
    }

    /* access modifiers changed from: private */
    public boolean o() {
        return this.m.getAnimation() != null;
    }

    /* access modifiers changed from: private */
    public void b(boolean z2) {
        String str = this.f802a;
        Log.d(str, "SetEnableMainMenu()+, enable : " + z2);
        if (z2) {
            this.m.setVisibility(0);
            this.n.setVisibility(0);
        } else {
            this.m.setVisibility(8);
            this.n.setVisibility(8);
        }
        this.m.setClickable(z2);
    }

    private void p() {
        Log.d(this.f802a, "OpenMenuWithAnimation()+");
        this.m.setVisibility(0);
        this.n.setVisibility(0);
        this.m.startAnimation(this.h);
        this.o.startAnimation(this.f);
        this.n.startAnimation(this.i);
    }

    private void b(Runnable runnable) {
        Log.d(this.f802a, "CloseMenuWithAnimation()+");
        this.m.startAnimation(c(runnable));
        this.o.startAnimation(this.g);
        this.n.startAnimation(this.j);
    }

    private Animation c(final Runnable runnable) {
        final TranslateAnimation translateAnimation = new TranslateAnimation(GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, -this.k, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE);
        translateAnimation.setInterpolator(new AccelerateDecelerateInterpolator());
        translateAnimation.setDuration(400);
        translateAnimation.setAnimationListener(new Animation.AnimationListener() {
            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
            }

            public void onAnimationEnd(Animation animation) {
                if (animation.equals(translateAnimation)) {
                    FitNShopMainActivity.this.b(false);
                    if (runnable != null) {
                        runnable.run();
                    }
                }
            }
        });
        return translateAnimation;
    }

    public void b() {
        if (!o()) {
            p();
            f.a("MENUBTN_CLI", "");
        }
    }

    public void a(Runnable runnable) {
        if (!o()) {
            b(runnable);
        }
    }

    public void c() {
        if (this.m != null) {
            this.m.a();
        }
    }

    public void a(String str) {
        if (this.m != null) {
            this.m.a(str);
        }
    }

    public void b(String str) {
        Log.d(this.f802a, "CloseFragment()+");
        if (str != null) {
            FragmentManager fragmentManager = getFragmentManager();
            FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
            int backStackEntryCount = fragmentManager.getBackStackEntryCount();
            if (backStackEntryCount > 0) {
                Fragment findFragmentByTag = fragmentManager.findFragmentByTag(fragmentManager.getBackStackEntryAt(backStackEntryCount - 1).getName());
                if ((findFragmentByTag instanceof net.fxgear.fitnshop.d.b) && str.equals(((net.fxgear.fitnshop.d.b) findFragmentByTag).a())) {
                    fragmentManager.popBackStackImmediate();
                    beginTransaction.remove(findFragmentByTag);
                }
            }
            beginTransaction.commit();
        }
    }

    public void a(String str, String str2, String str3) {
        a(str, this.x, str2, str3);
    }

    public void a(String str, String str2, String str3, String str4) {
        Intent intent = new Intent(this, FittingModeActivity.class);
        intent.putExtra("extra_mode", str);
        intent.putExtra("extra_product_uuid", str3);
        intent.putExtra("extra_character", str2);
        intent.putExtra("extra_from", str4);
        a(intent);
    }

    private void a(Intent intent) {
        Log.i(this.f802a, "CheckFittingModeUpdateAndGoToFittingMode()+");
        if (!h.d(getApplicationContext())) {
            c(intent);
        } else if (this.C != null && this.C.getStatus() != AsyncTask.Status.FINISHED) {
            Log.e(this.f802a, "Already running Fitting mode update check.");
        } else if (this.B) {
            b(intent);
        } else {
            startActivity(intent);
        }
    }

    /* access modifiers changed from: private */
    public void b(final Intent intent) {
        if (!h.d(getApplicationContext())) {
            c(intent);
        } else if (this.A != null) {
            Log.i(this.f802a, "Already running Fitting Initializer Dialog.");
        } else {
            this.A = new net.fxgear.fitnshop.c.d(this);
            this.A.a((d.a) new d.a() {
                public void a() {
                    FitNShopMainActivity.this.c(true);
                }

                public void a(GlobalDefine.Result result) {
                    FitNShopMainActivity.this.c(false);
                    if (result.resultCode == -1) {
                        boolean unused = FitNShopMainActivity.this.B = false;
                        FitNShopMainActivity.this.startActivity(intent);
                    } else {
                        FitNShopMainActivity.this.a(result, intent);
                    }
                    FitNShopMainActivity.this.A.a((d.a) null);
                    net.fxgear.fitnshop.c.d unused2 = FitNShopMainActivity.this.A = null;
                }
            });
            this.A.a();
        }
    }

    private void c(final Intent intent) {
        String string;
        String string2;
        String string3;
        String string4;
        b.a r4;
        if (net.fxgear.fittingmodenative.c.a((Context) this)) {
            string = getResources().getString(2131361834);
            string2 = getResources().getString(2131361964);
            string3 = getResources().getString(2131361966);
            string4 = getResources().getString(a.g.fitting_mode_offline);
            r4 = new b.a() {
                public void a(net.fxgear.fitnshop.c.b bVar) {
                    if (bVar != null) {
                        bVar.dismiss();
                    }
                    FitNShopMainActivity.this.b(intent);
                }

                public void b(net.fxgear.fitnshop.c.b bVar) {
                    if (bVar != null) {
                        bVar.dismiss();
                    }
                    FitNShopMainActivity.this.startActivity(intent);
                }
            };
        } else {
            string = getResources().getString(2131361834);
            string2 = getResources().getString(2131361963);
            string3 = getResources().getString(2131361966);
            string4 = getResources().getString(2131361962);
            r4 = new b.a() {
                public void a(net.fxgear.fitnshop.c.b bVar) {
                    if (bVar != null) {
                        bVar.dismiss();
                    }
                    FitNShopMainActivity.this.b(intent);
                }

                public void b(net.fxgear.fitnshop.c.b bVar) {
                    if (bVar != null) {
                        bVar.dismiss();
                    }
                }
            };
        }
        a(string, string2, 2, string3, string4, r4);
    }

    /* access modifiers changed from: private */
    public void a(GlobalDefine.Result result, final Intent intent) {
        AnonymousClass4 r11;
        String str;
        String str2;
        int i2;
        String str3;
        String str4;
        String string;
        String format;
        String string2;
        b.a r1;
        Resources resources = getResources();
        int i3 = result.resultCode;
        if (i3 != -2) {
            if (i3 != 4) {
                if (i3 != 10) {
                    switch (i3) {
                        case GlobalDefine.RESULT_CODE_ERROR_MALFORMEDURL:
                        case 14:
                            break;
                        default:
                            string = "Unknown";
                            format = "Error code : " + result.resultCode;
                            string2 = resources.getString(a.g.confirm);
                            r1 = new b.a() {
                                public void a(net.fxgear.fitnshop.c.b bVar) {
                                    if (bVar != null) {
                                        bVar.dismiss();
                                    }
                                }

                                public void b(net.fxgear.fitnshop.c.b bVar) {
                                    if (bVar != null) {
                                        bVar.dismiss();
                                    }
                                }
                            };
                            break;
                    }
                }
                c(intent);
                return;
            }
            long j2 = 0;
            if (result.resultExtra != null && (result.resultExtra instanceof Long)) {
                j2 = ((Long) result.resultExtra).longValue();
            }
            String a2 = h.a(j2);
            string = resources.getString(2131361954);
            format = String.format(resources.getString(2131361953), new Object[]{a2});
            string2 = resources.getString(a.g.confirm);
            r1 = new b.a() {
                public void a(net.fxgear.fitnshop.c.b bVar) {
                    if (bVar != null) {
                        bVar.dismiss();
                    }
                }

                public void b(net.fxgear.fitnshop.c.b bVar) {
                    if (bVar != null) {
                        bVar.dismiss();
                    }
                }
            };
            str3 = format;
            str4 = string;
            str2 = string2;
            r11 = r1;
            str = null;
            i2 = 1;
        } else {
            String string3 = getResources().getString(2131361959);
            String string4 = resources.getString(2131361966);
            str4 = string3;
            str = resources.getString(2131361962);
            str2 = string4;
            r11 = new b.a() {
                public void a(net.fxgear.fitnshop.c.b bVar) {
                    if (bVar != null) {
                        bVar.dismiss();
                    }
                    FitNShopMainActivity.this.b(intent);
                }

                public void b(net.fxgear.fitnshop.c.b bVar) {
                    if (bVar != null) {
                        bVar.dismiss();
                    }
                }
            };
            str3 = null;
            i2 = 2;
        }
        a(str4, str3, i2, str2, str, r11);
    }

    /* access modifiers changed from: private */
    public void c(boolean z2) {
        if (z2) {
            getWindow().addFlags(2097152);
        } else {
            getWindow().clearFlags(2097152);
        }
    }

    public Fragment c(String str) {
        Fragment fragment = null;
        if (str == null) {
            return null;
        }
        FragmentManager fragmentManager = getFragmentManager();
        int backStackEntryCount = fragmentManager.getBackStackEntryCount();
        if (backStackEntryCount > 0) {
            int i2 = backStackEntryCount - 1;
            while (true) {
                if (i2 < 0) {
                    break;
                }
                String name = fragmentManager.getBackStackEntryAt(i2).getName();
                Fragment findFragmentByTag = fragmentManager.findFragmentByTag(name);
                if ((findFragmentByTag instanceof net.fxgear.fitnshop.d.b) && name.equals(str)) {
                    fragment = findFragmentByTag;
                    break;
                }
                i2--;
            }
        }
        return fragment == null ? fragmentManager.findFragmentByTag(str) : fragment;
    }

    public boolean a(b.a aVar) {
        i.a(this.f802a, "OpenClothesList()+, item");
        if (aVar == null) {
            Log.e(this.f802a, "Not found brandID.");
            aVar = this.u.get(0);
        }
        net.fxgear.fitnshop.d.c cVar = new net.fxgear.fitnshop.d.c(this.D, aVar);
        cVar.a(1);
        a((net.fxgear.fitnshop.d.b) cVar, 0);
        return true;
    }

    public void a(int i2, String str) {
        a((net.fxgear.fitnshop.d.b) new h(i2, str), 0);
    }

    public b.a a(int i2) {
        String str = this.f802a;
        i.a(str, "GetBrandItem()+, brandID : " + i2);
        if (this.u != null) {
            Iterator<b.a> it = this.u.iterator();
            while (it.hasNext()) {
                b.a next = it.next();
                if (next.b() == i2) {
                    return next;
                }
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public boolean b(b.a aVar) {
        Fragment m2 = m();
        if (m2 instanceof net.fxgear.fitnshop.d.c) {
            ((net.fxgear.fitnshop.d.c) m2).a(aVar);
        } else {
            if (m2 instanceof net.fxgear.fitnshop.d.f) {
                ((net.fxgear.fitnshop.d.f) m2).a(0);
                net.fxgear.fitnshop.d.c cVar = new net.fxgear.fitnshop.d.c(this.D, aVar);
                cVar.a(0);
                a((net.fxgear.fitnshop.d.b) cVar, 0);
            }
            if (m2 instanceof g) {
                ((g) m2).a(0);
                net.fxgear.fitnshop.d.c cVar2 = new net.fxgear.fitnshop.d.c(this.D, aVar);
                cVar2.a(0);
                a((net.fxgear.fitnshop.d.b) cVar2, 0);
            } else {
                FragmentManager fragmentManager = getFragmentManager();
                FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
                int backStackEntryCount = fragmentManager.getBackStackEntryCount();
                if (backStackEntryCount > 0) {
                    int i2 = backStackEntryCount - 1;
                    while (true) {
                        if (i2 < 0) {
                            break;
                        }
                        Fragment findFragmentByTag = fragmentManager.findFragmentByTag(fragmentManager.getBackStackEntryAt(i2).getName());
                        if (findFragmentByTag instanceof net.fxgear.fitnshop.d.c) {
                            ((net.fxgear.fitnshop.d.c) findFragmentByTag).a(aVar);
                            break;
                        }
                        fragmentManager.popBackStackImmediate();
                        beginTransaction.remove(findFragmentByTag);
                        i2--;
                    }
                }
                beginTransaction.commit();
            }
        }
        return true;
    }

    public boolean a(final String str, final boolean z2) {
        if (h.d(getApplicationContext())) {
            a((net.fxgear.fitnshop.d.b) new l(str, z2), 0);
            return true;
        }
        a((b.a) new b.a() {
            public void a(net.fxgear.fitnshop.c.b bVar) {
                bVar.dismiss();
                FitNShopMainActivity.this.a(str, z2);
            }

            public void b(net.fxgear.fitnshop.c.b bVar) {
                bVar.dismiss();
            }
        });
        return false;
    }

    public void d() {
        a((net.fxgear.fitnshop.d.b) new j(), 0);
    }

    public String e() {
        return this.x;
    }

    public void d(String str) {
        this.x = str;
    }

    public String e(String str) {
        Iterator<a> it = this.v.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (next.f837a.equals(str)) {
                return next.f838b;
            }
        }
        return null;
    }

    public String f(String str) {
        Iterator<a> it = this.v.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (next.f838b.equals(str)) {
                return next.f837a;
            }
        }
        return GlobalDefine.GENDER_WOMAN_STRING;
    }

    public String f() {
        return e(this.x);
    }

    public void g(String str) {
        Iterator<a> it = this.v.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (next.f838b.equals(str)) {
                this.x = next.f837a;
                return;
            }
        }
    }

    public int g() {
        return this.w;
    }

    public void b(int i2) {
        this.w = i2;
    }

    public void h(String str) {
        FragmentManager fragmentManager = getFragmentManager();
        FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
        int backStackEntryCount = fragmentManager.getBackStackEntryCount();
        if (backStackEntryCount > 0) {
            for (int i2 = backStackEntryCount - 1; i2 >= 0; i2--) {
                Fragment findFragmentByTag = fragmentManager.findFragmentByTag(fragmentManager.getBackStackEntryAt(i2).getName());
                if (findFragmentByTag instanceof k) {
                    ((k) findFragmentByTag).a(0);
                    fragmentManager.popBackStackImmediate();
                    beginTransaction.remove(findFragmentByTag);
                } else if (findFragmentByTag instanceof net.fxgear.fitnshop.d.c) {
                    ((net.fxgear.fitnshop.d.c) findFragmentByTag).a(2);
                }
            }
        }
        if (h.f1164b.c()) {
            Fragment m2 = m();
            if (m2 instanceof net.fxgear.fitnshop.d.c) {
                ((net.fxgear.fitnshop.d.c) m2).a(2);
            }
        }
        beginTransaction.commit();
        k kVar = new k(this.D, str);
        kVar.a(1);
        a((net.fxgear.fitnshop.d.b) kVar, 0);
        f.a("SEARCH_RESULTVIEW_DONE", "");
    }

    public void onClick(View view) {
        if (view.getId() == 2131165431) {
            a((Runnable) null);
        }
    }

    public void onBackPressed() {
        Log.i(this.f802a, "onBackPressed()+");
        if (a()) {
            a((Runnable) null);
            return;
        }
        Fragment m2 = m();
        if (!(m2 instanceof net.fxgear.fitnshop.d.b) || !((net.fxgear.fitnshop.d.b) m2).b()) {
            if (h.f1164b.c()) {
                if (m2 instanceof net.fxgear.fitnshop.d.c) {
                    h.f1163a = true;
                }
            } else if (m2 instanceof net.fxgear.fitnshop.d.f) {
                h.f1163a = true;
            } else if (m2 instanceof g) {
                h.f1163a = true;
            }
            super.onBackPressed();
        }
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        Log.i(this.f802a, "onResume()+");
        h.b((Activity) this);
        if (this.l != null) {
            this.l.a(false);
            if (this.l.g()) {
                this.l.f();
            }
        }
        Fragment m2 = m();
        if (m2 != null && (m2 instanceof net.fxgear.fitnshop.d.b)) {
            Log.d(this.f802a, "Refresh fragment.");
            ((net.fxgear.fitnshop.d.b) m2).c();
        }
        if (h.f1164b.v == null && h.f1164b.u != null) {
            f.a(getApplicationContext(), h.f1164b.u);
        }
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        super.onPause();
        Log.i(this.f802a, "onPause()+");
        if (this.l != null) {
            this.l.b(false);
            this.l.a(true);
            this.l.i();
        }
        if (this.D != null) {
            this.D.a();
        }
        if (this.r != null && this.r.isShowing()) {
            this.r.dismiss();
        }
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        Log.i(this.f802a, "onDestroy()+");
        r();
        if (this.A != null) {
            if (this.A.isShowing()) {
                c(false);
                this.A.b();
            }
            this.A.a((d.a) null);
            this.A = null;
        }
        if (this.r != null) {
            if (this.r.isShowing()) {
                this.r.dismiss();
            }
            this.r = null;
        }
        if (this.l != null) {
            this.l.j();
            this.l = null;
        }
        if (this.D != null) {
            this.D.b();
            this.D = null;
        }
        if (this.q != null) {
            this.q.a();
            this.q = null;
        }
        if (this.p != null) {
            this.p.a();
            this.p = null;
        }
        s().a((LinkedHashMap<String, ArrayList<b.a.C0035a>>) null);
        if (this.u != null) {
            int size = this.u.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.u.get(i2).a();
            }
            this.u.clear();
            this.u = null;
        }
        if (this.v != null) {
            this.v.clear();
            this.v = null;
        }
        if (this.m != null) {
            this.m.a((FNSMainMenu.b) null);
            this.m.b();
            this.m = null;
        }
        this.F = null;
        if (this.n != null) {
            this.n.setOnClickListener((View.OnClickListener) null);
            this.n = null;
        }
        this.o = null;
        if (this.h != null) {
            this.h.setAnimationListener((Animation.AnimationListener) null);
            this.h = null;
        }
        this.f = null;
        this.g = null;
        this.i = null;
        this.j = null;
        this.E = null;
        if (this.z != null) {
            this.z.a();
            this.z = null;
        }
        if (this.C != null) {
            this.C.a();
            this.C = null;
        }
        super.onDestroy();
    }

    /* access modifiers changed from: protected */
    public void onNewIntent(Intent intent) {
        String str;
        super.onNewIntent(intent);
        Log.i(this.f802a, "onNewIntent()+");
        Fragment m2 = m();
        if (m2 != null && (m2 instanceof net.fxgear.fitnshop.d.b)) {
            Log.d(this.f802a, "Refresh fragment.");
            ((net.fxgear.fitnshop.d.b) m2).c();
        }
        if (intent != null && intent.hasExtra("extra_to_app_mode")) {
            String stringExtra = intent.getStringExtra("extra_to_app_mode");
            String str2 = this.f802a;
            Log.i(str2, "To app mode : " + stringExtra);
            if (stringExtra == null) {
                return;
            }
            if (stringExtra.equals("add_item")) {
                if (intent.hasExtra("extra_sex")) {
                    String stringExtra2 = intent.getStringExtra("extra_sex");
                    String stringExtra3 = intent.getStringExtra("extra_age");
                    String str3 = this.f802a;
                    Log.i(str3, "ADD_Item gender : " + stringExtra2 + ", age : " + stringExtra3);
                    if (stringExtra2 == null || stringExtra3 == null) {
                        str = GlobalDefine.GENDER_WOMAN_STRING;
                    } else {
                        str = stringExtra2.equals(GlobalDefine.GENDER_WOMAN_STRING) ? stringExtra3.equals(GlobalDefine.AGE_EARLY_STRING) ? "girl" : GlobalDefine.GENDER_WOMAN_STRING : stringExtra2.equals(GlobalDefine.GENDER_MAN_STRING) ? stringExtra3.equals(GlobalDefine.AGE_EARLY_STRING) ? "boy" : GlobalDefine.GENDER_MAN_STRING : GlobalDefine.GENDER_WOMAN_STRING;
                    }
                    if (!h.f1164b.k()) {
                        d(str);
                        if (this.u != null && !this.u.isEmpty()) {
                            b(this.u.get(0));
                        }
                    }
                }
            } else if (stringExtra.equals("buy_item") && h.f1164b.k() && intent.hasExtra("extra_url")) {
                String stringExtra4 = intent.getStringExtra("extra_url");
                if (m2 instanceof m) {
                    ((m) m2).a(stringExtra4);
                }
            }
        }
    }

    private void a(String str, String str2, int i2, String str3, String str4, b.a aVar) {
        if (this.r != null) {
            if (this.r.isShowing()) {
                this.r.dismiss();
            }
            this.r.a((b.a) null);
            this.r = null;
        }
        this.r = new net.fxgear.fitnshop.c.b(this, i2);
        this.r.setCanceledOnTouchOutside(false);
        this.r.a(str);
        this.r.b(str2);
        this.r.c(str3);
        if (i2 == 2) {
            this.r.d(str4);
        }
        this.r.a(aVar);
        this.r.show();
    }

    public void a(b.a aVar) {
        a(getResources().getString(2131361834), getResources().getString(2131361830), 2, getResources().getString(2131361833), getResources().getString(2131361829), aVar);
    }

    /* access modifiers changed from: private */
    public void q() {
        if (this.s == null) {
            this.s = new net.fxgear.fitnshop.c.a(this, 0);
        }
        this.s.show();
    }

    /* access modifiers changed from: private */
    public void r() {
        if (this.s != null) {
            if (this.s.isShowing()) {
                this.s.dismiss();
            }
            this.s = null;
        }
    }

    /* access modifiers changed from: private */
    public ApplicationClass s() {
        return (ApplicationClass) getApplicationContext();
    }

    public void c(int i2) {
        if (this.u != null && this.u.size() > 0) {
            int i3 = -1;
            int size = this.u.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    break;
                } else if (this.u.get(i4).b() == i2) {
                    i3 = i4;
                    break;
                } else {
                    i4++;
                }
            }
            if (i3 < 0) {
                return;
            }
            if (this.q == null || this.q.getStatus() == AsyncTask.Status.FINISHED) {
                this.q = new b(i3);
                this.q.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
                return;
            }
            Log.e(this.f802a, "Task running.");
        }
    }

    public boolean h() {
        return this.u == null || this.u.isEmpty();
    }

    private class b extends AsyncTask<Void, Void, b.a> {

        /* renamed from: b  reason: collision with root package name */
        private final int f840b;
        private boolean c = false;

        public b(int i) {
            this.f840b = i;
        }

        public void a() {
            cancel(true);
        }

        /* access modifiers changed from: protected */
        public void onPreExecute() {
            FitNShopMainActivity.this.q();
        }

        /* access modifiers changed from: protected */
        /* renamed from: a */
        public b.a doInBackground(Void... voidArr) {
            try {
                if (isCancelled()) {
                    return null;
                }
                b.a aVar = (b.a) FitNShopMainActivity.this.u.get(this.f840b);
                for (String str : h.d) {
                    if (isCancelled()) {
                        Log.d(FitNShopMainActivity.this.f802a, "Task cancel.");
                        return null;
                    }
                    aVar.a(str, net.fxgear.fitnshop.e.d.a(aVar.b(), str));
                }
                return aVar;
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
                this.c = true;
                return null;
            } catch (IOException e2) {
                e2.printStackTrace();
                this.c = true;
                return null;
            } catch (JSONException e3) {
                e3.printStackTrace();
                this.c = true;
                return null;
            }
        }

        /* access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(b.a aVar) {
            FitNShopMainActivity.this.r();
            if (aVar != null) {
                if (FitNShopMainActivity.this.b(aVar)) {
                    f.a("SIDE_CLI_PRDVIEW_DONE", "");
                }
            } else if (!this.c) {
                Log.e(FitNShopMainActivity.this.f802a, "Not found brand info.");
            } else if (FitNShopMainActivity.this.b((b.a) FitNShopMainActivity.this.u.get(this.f840b))) {
                f.a("SIDE_CLI_PRDVIEW_DONE", "");
            }
        }
    }

    public void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        switch (i2) {
            case 0:
                if (iArr.length > 0 && iArr[0] == 0) {
                    if (h.f1164b.k()) {
                        a("add_clothes", (String) null, this.f802a);
                        return;
                    }
                    AnonymousClass10 r1 = new Runnable() {
                        public void run() {
                            FitNShopMainActivity.this.a("add_video", (String) null, "FNSMainMenu");
                        }
                    };
                    f.a("SIDE_MIRROR_CLI", "");
                    a((Runnable) r1);
                    return;
                }
                return;
            case 1:
                return;
            default:
                super.onRequestPermissionsResult(i2, strArr, iArr);
                return;
        }
    }
}
