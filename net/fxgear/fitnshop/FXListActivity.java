package net.fxgear.fitnshop;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.b.a;
import android.util.Log;
import android.widget.RelativeLayout;
import net.fxgear.GlobalDefine;
import net.fxgear.a.a;
import net.fxgear.fitnshop.a.c;
import net.fxgear.fitnshop.a.d;
import net.fxgear.fitnshop.c.b;
import net.fxgear.fitnshop.d.a;
import net.fxgear.fitnshop.d.i;
import net.fxgear.fittingmodenative.b.c;
import net.fxgear.fittingmodenative.d.d;
import net.fxgear.fittingmodenative.d.g;
import org.json.JSONException;
import org.json.JSONObject;

public class FXListActivity extends Activity {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final String f780a = FXListActivity.class.getSimpleName();

    /* renamed from: b  reason: collision with root package name */
    private final int f781b = 101;
    private final int c = 2131165357;
    private RelativeLayout d;
    /* access modifiers changed from: private */
    public c e;
    /* access modifiers changed from: private */
    public d f;
    /* access modifiers changed from: private */
    public g g;
    private b h;
    private net.fxgear.fitnshop.a.d i;
    /* access modifiers changed from: private */
    public int j = -1;
    private d.b k = new d.b() {
        public void a(int i) {
            if (FXListActivity.this.e != null) {
                FXListActivity.this.e.a(0);
            }
        }

        public void a(int i, int i2, int i3) {
            if (FXListActivity.this.e != null) {
                FXListActivity.this.e.a(i3);
            }
        }

        public void a(GlobalDefine.Result result) {
            if (FXListActivity.this.e != null) {
                FXListActivity.this.e.dismiss();
                c unused = FXListActivity.this.e = null;
            }
            int i = ((d.c) result.request).f1417a;
            if (result.resultCode == -1) {
                FragmentManager fragmentManager = FXListActivity.this.getFragmentManager();
                Fragment c = FXListActivity.this.b();
                if (c != null && (c instanceof i)) {
                    ((i) fragmentManager.findFragmentByTag(i.d)).c(i);
                }
            } else if (result.resultCode != -2) {
                FXListActivity.this.a(result);
            }
            d unused2 = FXListActivity.this.f = null;
        }
    };
    private i.c l = new i.c() {
        public void a(int i, String str) {
            Log.i(FXListActivity.this.f780a, "OnExitRecyclerViewFragment()");
            switch (i) {
                case 30:
                case 31:
                    FXListActivity.this.a(-1, 0, str, false);
                    return;
                case 33:
                    FXListActivity.this.a(-1, 1, str, false);
                    return;
                default:
                    String d = FXListActivity.this.f780a;
                    Log.e(d, "[ERROR] :: wrong listType: " + i);
                    return;
            }
        }

        public void a(int i, int i2, int i3) {
            Log.i(FXListActivity.this.f780a, "OnAddItem()");
            switch (i) {
                case 30:
                case 31:
                    if (h.d(FXListActivity.this.getApplicationContext())) {
                        boolean z = true;
                        if (Build.VERSION.SDK_INT >= 23 && a.a(FXListActivity.this.getApplicationContext(), "android.permission.CAMERA") == -1) {
                            z = false;
                        }
                        if (z) {
                            net.fxgear.fitnshop.d.a aVar = new net.fxgear.fitnshop.d.a();
                            aVar.a(FXListActivity.this.m);
                            FXListActivity.this.a((net.fxgear.fitnshop.d.b) aVar, 0);
                            return;
                        }
                        b bVar = new b(FXListActivity.this, 2);
                        bVar.a((String) null);
                        bVar.b(FXListActivity.this.getResources().getString(a.g.camera_access_required));
                        bVar.d(FXListActivity.this.getResources().getString(2131361832));
                        bVar.c(FXListActivity.this.getResources().getString(2131361829));
                        bVar.a((b.a) new b.a() {
                            public void a(b bVar) {
                                bVar.dismiss();
                            }

                            public void b(b bVar) {
                                android.support.v4.a.a.a(FXListActivity.this, new String[]{"android.permission.CAMERA"}, 0);
                                bVar.dismiss();
                            }
                        });
                        bVar.show();
                        return;
                    }
                    FXListActivity.this.a(10, (Object) null);
                    return;
                case 33:
                    Fragment c = FXListActivity.this.b();
                    if (c != null && (c instanceof i)) {
                        FXListActivity.this.a(-1, 7, ((i) c).e(), false);
                        return;
                    }
                    return;
                default:
                    String d = FXListActivity.this.f780a;
                    Log.e(d, "[ERROR] :: wrong listType: " + i);
                    return;
            }
        }

        public void a(final int i, final int i2) {
            String str;
            Resources resources = FXListActivity.this.getResources();
            switch (i) {
                case 30:
                case 31:
                    str = resources.getString(2131361912);
                    break;
                case 33:
                    str = resources.getString(2131361816);
                    break;
                default:
                    String d = FXListActivity.this.f780a;
                    Log.e(d, "[ERROR] :: wrong request type: " + i);
                    return;
            }
            b bVar = new b(FXListActivity.this, 2);
            bVar.a((String) null);
            bVar.b(str);
            bVar.c(resources.getString(2131361832));
            bVar.d(resources.getString(2131361829));
            bVar.a((b.a) new b.a() {
                public void a(b bVar) {
                    bVar.dismiss();
                    Fragment c2 = FXListActivity.this.b();
                    if (c2 != null && (c2 instanceof i)) {
                        ((i) c2).a(i, i2);
                    }
                }

                public void b(b bVar) {
                    bVar.dismiss();
                }
            });
            bVar.show();
        }

        public void a(int i) {
            FXListActivity.this.b(i);
        }
    };
    /* access modifiers changed from: private */
    public a.C0033a m = new a.C0033a() {
        public void a(String str, final boolean z) {
            String d = FXListActivity.this.f780a;
            Log.d(d, "OnResultOfDecodingQRCode, result: " + str);
            FXListActivity.this.a();
            if (!h.d(FXListActivity.this)) {
                if (z) {
                    Resources resources = FXListActivity.this.getResources();
                    FXListActivity.this.a(resources.getString(2131361834), resources.getString(2131361830), 2, resources.getString(2131361829), resources.getString(2131361833), new b.a() {
                        public void a(b bVar) {
                            if (bVar != null) {
                                bVar.dismiss();
                                FXListActivity.this.a(0, 0, (String) null, z);
                            }
                        }

                        public void b(b bVar) {
                            if (bVar != null) {
                                bVar.dismiss();
                                net.fxgear.fitnshop.d.a aVar = new net.fxgear.fitnshop.d.a();
                                aVar.a(FXListActivity.this.m);
                                aVar.a(true);
                                FXListActivity.this.a((net.fxgear.fitnshop.d.b) aVar, 0);
                            }
                        }
                    });
                    return;
                }
                FXListActivity.this.a(10, (Object) null);
            } else if (str != null) {
                FXListActivity.this.a(FXListActivity.this.getApplicationContext(), str, (g.b) new g.b() {
                    public void a(String str) {
                        Log.d(FXListActivity.this.f780a, "OnStartQRRealTask()");
                        if (FXListActivity.this.e != null) {
                            FXListActivity.this.e.dismiss();
                            c unused = FXListActivity.this.e = null;
                        }
                        c unused2 = FXListActivity.this.e = new c(FXListActivity.this);
                        FXListActivity.this.e.a(FXListActivity.this.getResources().getString(2131361846));
                        FXListActivity.this.e.a(0);
                        FXListActivity.this.e.a((c.a) new c.a() {
                            public void a() {
                                Log.d(FXListActivity.this.f780a, "OnCancel() - QRRealDataTask");
                                if (FXListActivity.this.g != null) {
                                    FXListActivity.this.g.a();
                                    g unused = FXListActivity.this.g = null;
                                }
                                if (FXListActivity.this.e != null) {
                                    FXListActivity.this.e.dismiss();
                                    c unused2 = FXListActivity.this.e = null;
                                }
                            }
                        });
                        FXListActivity.this.e.show();
                    }

                    public void a(String str, int i, int i2) {
                        if (FXListActivity.this.e != null) {
                            FXListActivity.this.e.a(i2);
                        }
                    }

                    public void a(g.d dVar) {
                        Log.d(FXListActivity.this.f780a, "OnFinishQRRealTask()");
                        if (FXListActivity.this.e != null) {
                            FXListActivity.this.e.dismiss();
                            c unused = FXListActivity.this.e = null;
                        }
                        FXListActivity.this.a(dVar);
                    }
                });
            } else {
                FXListActivity.this.a(3, (Object) null);
            }
        }

        public void a(boolean z) {
            Log.d(FXListActivity.this.f780a, "OnExitAddMirrorVideoView()");
            FXListActivity.this.a();
            if (FXListActivity.this.j == 31) {
                FXListActivity.this.a(0, -1, (String) null, z);
            }
        }

        public void a() {
            Log.d(FXListActivity.this.f780a, "OnGoToGallery()");
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            FXListActivity.this.startActivityForResult(intent, 101);
        }
    };

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Log.e(this.f780a, "onCreate()");
        setContentView(2131296257);
        Intent intent = getIntent();
        if (intent != null) {
            this.j = intent.getIntExtra("request_code", -1);
            a(this.j);
        }
    }

    public void a(int i2) {
        boolean z;
        this.d = (RelativeLayout) findViewById(2131165357);
        d.b bVar = new d.b();
        bVar.c = 30;
        bVar.d = (long) Math.round(((float) Runtime.getRuntime().maxMemory()) * 0.15f);
        bVar.f899b = new c.a();
        bVar.f899b.f886a = "FNS_NATIVE_DISK_CACHE";
        bVar.f899b.f887b = 10485760;
        this.i = new net.fxgear.fitnshop.a.d(this, "FNS_NATIVE", bVar);
        switch (i2) {
            case 30:
            case 31:
            case 33:
                String str = null;
                Intent intent = getIntent();
                if (intent != null) {
                    str = intent.getStringExtra("json_selected_items_info");
                }
                a((net.fxgear.fitnshop.d.b) new i(i2, this.l, str, this.i), 1);
                if (i2 == 31) {
                    try {
                        z = new JSONObject(str).getBoolean("from_home");
                    } catch (JSONException e2) {
                        Log.e(this.f780a, "[ERROR] :: RecyclerViewFragment(), invalid JSON");
                        e2.printStackTrace();
                        z = false;
                    }
                    net.fxgear.fitnshop.d.a aVar = new net.fxgear.fitnshop.d.a();
                    aVar.a(this.m);
                    aVar.a(z);
                    a((net.fxgear.fitnshop.d.b) aVar, 0);
                    return;
                }
                return;
            default:
                String str2 = this.f780a;
                Log.e(str2, "[ERROR] :: wrong requestCode: " + i2);
                finish();
                return;
        }
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        Log.e(this.f780a, "onResume()+");
        h.b((Activity) this);
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        super.onPause();
        Log.e(this.f780a, "onPause()+");
    }

    public void onBackPressed() {
        Log.i(this.f780a, "OnBackPressed()");
        Fragment b2 = b();
        if (b2 == null || !(b2 instanceof net.fxgear.fitnshop.d.b) || !((net.fxgear.fitnshop.d.b) b2).b()) {
            super.onBackPressed();
        }
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        Log.e(this.f780a, "onDestroy()");
        if (this.i != null) {
            this.i.b();
            this.i = null;
        }
    }

    /* access modifiers changed from: private */
    public void a(net.fxgear.fitnshop.d.b bVar, int i2) {
        String str = this.f780a;
        Log.d(str, "AddFragment()+, fragmentFlag: " + i2);
        if (bVar != null) {
            String a2 = bVar.a();
            if (i2 != 0) {
                a();
                FragmentTransaction beginTransaction = getFragmentManager().beginTransaction();
                beginTransaction.setTransition(0);
                beginTransaction.add(2131165357, bVar, a2);
                beginTransaction.commit();
                return;
            }
            FragmentTransaction beginTransaction2 = getFragmentManager().beginTransaction();
            beginTransaction2.setTransition(0);
            beginTransaction2.add(2131165357, bVar, a2);
            beginTransaction2.addToBackStack(a2);
            beginTransaction2.commit();
        }
    }

    /* access modifiers changed from: private */
    public void a() {
        Log.d(this.f780a, "ClearFragmentStack");
        FragmentManager fragmentManager = getFragmentManager();
        FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
        int backStackEntryCount = fragmentManager.getBackStackEntryCount();
        if (backStackEntryCount > 0) {
            String str = this.f780a;
            Log.e(str, "Remaing stack size(before) : " + backStackEntryCount);
            for (int i2 = 0; i2 < backStackEntryCount; i2++) {
                Fragment findFragmentByTag = fragmentManager.findFragmentByTag(fragmentManager.getBackStackEntryAt(0).getName());
                String str2 = this.f780a;
                Log.e(str2, "Remove remaing stackFragment : " + findFragmentByTag.getTag());
                fragmentManager.popBackStackImmediate();
                beginTransaction.remove(findFragmentByTag);
            }
            String str3 = this.f780a;
            Log.e(str3, "Remaing stack size(after) : " + fragmentManager.getBackStackEntryCount());
        }
        beginTransaction.commit();
    }

    /* access modifiers changed from: private */
    public Fragment b() {
        return getFragmentManager().findFragmentById(2131165357);
    }

    /* access modifiers changed from: private */
    public void a(int i2, int i3, String str, boolean z) {
        Intent intent = new Intent();
        if (i2 == -1) {
            intent.putExtra("set_fitting_mode", i3);
            intent.putExtra("json_selected_items_info", str);
        } else if (z && this.j == 31) {
            intent.putExtra("from_home", z);
        }
        setResult(i2, intent);
        finish();
    }

    /* access modifiers changed from: private */
    public void b(final int i2) {
        if (h.d(this)) {
            if (this.f != null) {
                this.f.a();
                this.f = null;
            }
            this.e = new c(this);
            this.e.a(getResources().getString(2131361846));
            this.e.a(0);
            this.e.a((c.a) new c.a() {
                public void a() {
                    if (FXListActivity.this.f != null) {
                        FXListActivity.this.f.a();
                        d unused = FXListActivity.this.f = null;
                    }
                    FXListActivity.this.e.dismiss();
                    c unused2 = FXListActivity.this.e = null;
                }
            });
            this.f = a(i2, this.k);
            this.e.show();
            return;
        }
        Resources resources = getResources();
        a(resources.getString(2131361834), resources.getString(2131361830), 2, resources.getString(2131361833), resources.getString(2131361829), new b.a() {
            public void a(b bVar) {
                if (bVar != null) {
                    bVar.dismiss();
                }
                FXListActivity.this.b(i2);
            }

            public void b(b bVar) {
                if (bVar != null) {
                    bVar.dismiss();
                }
            }
        });
    }

    public void a(String str, String str2, int i2, String str3, String str4, b.a aVar) {
        if (this.h != null) {
            if (this.h.isShowing()) {
                this.h.dismiss();
            }
            this.h = null;
        }
        this.h = new b(this, i2);
        this.h.setCanceledOnTouchOutside(false);
        this.h.a(str);
        this.h.b(str2);
        this.h.c(str3);
        if (i2 == 2) {
            this.h.d(str4);
        }
        this.h.a(aVar);
        this.h.show();
    }

    /* access modifiers changed from: private */
    public void a(int i2, Object obj) {
        String str;
        String str2;
        String string;
        String string2;
        String str3 = this.f780a;
        Log.i(str3, "ShowQRCodeDownloadErrorDialog()+, resultCode: " + i2);
        Resources resources = getResources();
        switch (i2) {
            case 2:
            case 3:
                string = resources.getString(2131361933);
                string2 = resources.getString(2131361932);
                break;
            case 4:
                String str4 = null;
                if (obj != null) {
                    str4 = h.a(((Long) obj).longValue());
                }
                String string3 = resources.getString(2131361954);
                str = String.format(resources.getString(2131361953), new Object[]{str4});
                str2 = string3;
                break;
            case 5:
                string = resources.getString(2131361839);
                string2 = resources.getString(2131361793);
                break;
            default:
                switch (i2) {
                    case 10:
                    case 11:
                    case GlobalDefine.RESULT_CODE_ERROR_MALFORMEDURL:
                    case 14:
                        string = resources.getString(2131361834);
                        string2 = resources.getString(2131361830);
                        break;
                    case 12:
                        string = resources.getString(2131361837);
                        string2 = resources.getString(2131361838);
                        break;
                    default:
                        string = resources.getString(2131361839);
                        string2 = resources.getString(2131361840);
                        break;
                }
        }
        str2 = string;
        str = string2;
        a(str2, str, 1, resources.getString(a.g.confirm), (String) null, new b.a() {
            public void b(b bVar) {
            }

            public void a(b bVar) {
                if (bVar != null) {
                    bVar.dismiss();
                }
            }
        });
    }

    /* access modifiers changed from: private */
    public void a(GlobalDefine.Result result) {
        AnonymousClass5 r11;
        String str;
        String str2;
        int i2;
        String str3;
        String str4;
        String string;
        String format;
        String string2;
        b.a r2;
        Resources resources = getResources();
        Fragment b2 = b();
        final int i3 = ((d.c) result.request).f1417a;
        if (b2 instanceof i) {
            int i4 = result.resultCode;
            if (i4 != 4) {
                if (i4 != 10) {
                    switch (i4) {
                        case GlobalDefine.RESULT_CODE_ERROR_MALFORMEDURL:
                        case 14:
                            break;
                        default:
                            string = "Unknown";
                            format = "Error code : " + result.resultCode;
                            string2 = resources.getString(a.g.confirm);
                            r2 = new b.a() {
                                public void a(b bVar) {
                                    if (bVar != null) {
                                        bVar.dismiss();
                                    }
                                }

                                public void b(b bVar) {
                                    if (bVar != null) {
                                        bVar.dismiss();
                                    }
                                }
                            };
                            break;
                    }
                }
                String string3 = resources.getString(2131361834);
                String string4 = resources.getString(2131361830);
                String string5 = resources.getString(2131361833);
                str3 = string4;
                str = resources.getString(2131361829);
                str2 = string5;
                str4 = string3;
                r11 = new b.a() {
                    public void a(b bVar) {
                        if (bVar != null) {
                            bVar.dismiss();
                        }
                        FXListActivity.this.b(i3);
                    }

                    public void b(b bVar) {
                        if (bVar != null) {
                            bVar.dismiss();
                        }
                    }
                };
                i2 = 2;
                if (str4 != null && str3 != null && r11 != null) {
                    a(str4, str3, i2, str2, str, r11);
                    return;
                }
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
            r2 = new b.a() {
                public void a(b bVar) {
                    if (bVar != null) {
                        bVar.dismiss();
                    }
                }

                public void b(b bVar) {
                    if (bVar != null) {
                        bVar.dismiss();
                    }
                }
            };
            str3 = format;
            str2 = string2;
            str4 = string;
            r11 = r2;
            str = null;
        } else {
            str4 = null;
            str3 = null;
            str2 = null;
            str = null;
            r11 = null;
        }
        i2 = 1;
        if (str4 != null) {
        }
    }

    private d a(int i2, d.b bVar) {
        d dVar = new d(this, i2, bVar);
        dVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        return dVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v8, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: java.lang.String} */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onActivityResult(int r5, int r6, android.content.Intent r7) {
        /*
            r4 = this;
            r0 = 101(0x65, float:1.42E-43)
            r1 = -1
            if (r6 == r1) goto L_0x001d
            java.lang.String r6 = r4.f780a
            java.lang.String r7 = "onActivityResult(), resultCode != RESULT_OK"
            android.util.Log.e(r6, r7)
            if (r5 != r0) goto L_0x000f
            return
        L_0x000f:
            android.app.Fragment r5 = r4.b()
            if (r5 == 0) goto L_0x001c
            boolean r5 = r5 instanceof net.fxgear.fitnshop.d.a
            if (r5 == 0) goto L_0x001c
            r4.a()
        L_0x001c:
            return
        L_0x001d:
            if (r5 == r0) goto L_0x0020
            goto L_0x006f
        L_0x0020:
            java.lang.String r0 = r4.f780a
            java.lang.String r1 = "onActivityResult(), REQUEST_CODE_GALLERY_IMAGE"
            android.util.Log.d(r0, r1)
            android.app.Fragment r0 = r4.b()
            if (r0 == 0) goto L_0x006f
            boolean r1 = r0 instanceof net.fxgear.fitnshop.d.a
            if (r1 == 0) goto L_0x006f
            net.fxgear.fitnshop.d.a r0 = (net.fxgear.fitnshop.d.a) r0
            r1 = 0
            if (r7 == 0) goto L_0x0043
            android.net.Uri r2 = r7.getData()
            java.lang.String r2 = r0.a((android.net.Uri) r2)
            android.os.Message r0 = r0.a((java.lang.String) r2)
            goto L_0x0044
        L_0x0043:
            r0 = r1
        L_0x0044:
            r4.a()
            if (r0 == 0) goto L_0x0064
            int r2 = r0.what
            r3 = 1
            if (r2 != r3) goto L_0x0064
            java.lang.Object r2 = r0.obj
            if (r2 == 0) goto L_0x0057
            java.lang.Object r0 = r0.obj
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
        L_0x0057:
            android.content.Context r0 = r4.getApplicationContext()
            net.fxgear.fitnshop.FXListActivity$2 r2 = new net.fxgear.fitnshop.FXListActivity$2
            r2.<init>()
            r4.a((android.content.Context) r0, (java.lang.String) r1, (net.fxgear.fittingmodenative.d.g.b) r2)
            goto L_0x006f
        L_0x0064:
            java.lang.String r0 = r4.f780a
            java.lang.String r2 = "[ERROR] :: failed to decode QR code"
            android.util.Log.e(r0, r2)
            r0 = 3
            r4.a((int) r0, (java.lang.Object) r1)
        L_0x006f:
            super.onActivityResult(r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: net.fxgear.fitnshop.FXListActivity.onActivityResult(int, int, android.content.Intent):void");
    }

    /* access modifiers changed from: private */
    public void a(Context context, String str, g.b bVar) {
        if (h.d(context)) {
            if (this.g != null) {
                this.g.a();
                this.g = null;
            }
            this.g = g.a(context, str, bVar);
            return;
        }
        a(10, (Object) null);
    }

    /* access modifiers changed from: private */
    public void a(g.d dVar) {
        Log.i(this.f780a, "HandleQRRealDataResult()+");
        String str = null;
        if (dVar == null) {
            a(3, (Object) null);
        } else if (dVar.resultCode == -1) {
            int i2 = dVar.f1446a.f1465a;
            int i3 = dVar.f1446a.f1466b;
            int i4 = dVar.f1446a.c;
            String str2 = this.f780a;
            Log.d(str2, "resultCode == GlobalDefine.RESULT_CODE_SUCCESS, result videoID: " + i2 + ", gender: " + i3);
            Fragment b2 = b();
            if (b2 instanceof i) {
                str = ((i) b2).a(i3, i4, i2, getApplicationContext());
            }
            a(-1, 0, str, false);
        } else if (dVar.resultCode != -2) {
            a(dVar.resultCode, dVar.resultExtra);
        }
    }

    public void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        if (iArr.length > 0 && iArr[0] == 0) {
            net.fxgear.fitnshop.d.a aVar = new net.fxgear.fitnshop.d.a();
            aVar.a(this.m);
            a((net.fxgear.fitnshop.d.b) aVar, 0);
        }
    }
}
