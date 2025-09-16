package net.fxgear.fitnshop.d;

import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import net.fxgear.fitnshop.b.d;

/* compiled from: AddMirrorVideoFragment */
public class AddMirrorVideoFragment extends b implements View.OnClickListener {
    private final String d = "AddMirrorVideoFragment";
    /* access modifiers changed from: private */
    public C0033a e;
    private RelativeLayout f;
    /* access modifiers changed from: private */
    public View g;
    /* access modifiers changed from: private */
    public d h;
    /* access modifiers changed from: private */
    public boolean i = false;
    /* access modifiers changed from: private */
    public boolean j = false;
    private d.a k = new d.a() {
        public void a(byte[] bArr, int i) {
        }

        public void a(int i, String str) {
            if (a.this.e != null) {
                a.this.e.a(str, a.this.j);
            }
        }
    };
    private SurfaceHolder.Callback l = new SurfaceHolder.Callback() {
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            Log.d("AddMirrorVideoFragment", "surfaceCreated()+, mIsForeground: " + a.this.i);
            if (Build.VERSION.SDK_INT < 21 && a.this.i && a.this.h != null) {
                a.this.h.a((View) (SurfaceView) a.this.g);
                a.this.h.a(1, a.this.g.getWidth(), a.this.g.getHeight());
            }
        }

        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            Log.d("AddMirrorVideoFragment", "surfaceChanged()+");
        }

        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            Log.d("AddMirrorVideoFragment", "surfaceDestroyed()+");
            Log.d("AddMirrorVideoFragment", "holder.removeCallback");
            surfaceHolder.removeCallback(this);
        }
    };
    private TextureView.SurfaceTextureListener m = new TextureView.SurfaceTextureListener() {
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            Log.d("AddMirrorVideoFragment", "onSurfaceTextureAvailable()+, mIsForeground: " + a.this.i);
            if (Build.VERSION.SDK_INT >= 21 && a.this.i && a.this.h != null) {
                a.this.h.a((View) (net.fxgear.fitnshop.b.a) a.this.g);
                a.this.h.a(1, i, i2);
            }
        }

        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            Log.d("AddMirrorVideoFragment", "onSurfaceTextureSizeChanged()+");
            if (Build.VERSION.SDK_INT >= 21 && a.this.h != null) {
                a.this.h.a(i, i2);
            }
        }

        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            Log.d("AddMirrorVideoFragment", "onSurfaceTextureDestroyed()+");
            if (a.this.g == null) {
                return true;
            }
            Log.d("AddMirrorVideoFragment", "remove SurfaceTextureListener");
            ((net.fxgear.fitnshop.b.a) a.this.g).setSurfaceTextureListener((TextureView.SurfaceTextureListener) null);
            return true;
        }
    };

    /* renamed from: net.fxgear.fitnshop.d.a$a  reason: collision with other inner class name */
    /* compiled from: AddMirrorVideoFragment */
    public interface C0033a {
        void a();

        void a(String str, boolean z);

        void a(boolean z);
    }

    public String a() {
        return "AddMirrorVideoFragment";
    }

    public void c() {
    }

    public void d() {
    }

    public a() {
        Log.i("AddMirrorVideoFragment", "AddMirrorVideoFragment()+");
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Log.i("AddMirrorVideoFragment", "onCreate()+");
        getActivity().getWindow().addFlags(128);
        if (Build.VERSION.SDK_INT >= 21) {
            this.g = new net.fxgear.fitnshop.b.a(getActivity());
        } else {
            this.g = new SurfaceView(getActivity());
        }
        this.g.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.h = new d(this.f974b, this.k);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Log.i("AddMirrorVideoFragment", "onCreateView()+");
        if (layoutInflater == null) {
            return null;
        }
        View inflate = layoutInflater.inflate(2131296270, viewGroup, false);
        ((Button) inflate.findViewById(2131165198)).setOnClickListener(this);
        ((Button) inflate.findViewById(2131165199)).setOnClickListener(this);
        this.f = (RelativeLayout) inflate.findViewById(2131165397);
        if (this.g == null) {
            return inflate;
        }
        this.f.addView(this.g);
        return inflate;
    }

    public void onDestroyView() {
        Log.i("AddMirrorVideoFragment", "onDestroyView()+");
        if (this.f != null) {
            this.f.removeAllViews();
        }
        super.onDestroyView();
    }

    public void onResume() {
        Log.i("AddMirrorVideoFragment", "onResume()");
        super.onResume();
        this.i = true;
        try {
            if (this.h == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 21) {
                boolean isAvailable = ((net.fxgear.fitnshop.b.a) this.g).isAvailable();
                Log.d("AddMirrorVideoFragment", "textureView.isAvailable: " + isAvailable);
                if (isAvailable) {
                    this.h.a(1, this.g.getWidth(), this.g.getHeight());
                    return;
                }
                Log.d("AddMirrorVideoFragment", "setSurfaceTextureListener");
                ((net.fxgear.fitnshop.b.a) this.g).setSurfaceTextureListener(this.m);
                return;
            }
            SurfaceHolder holder = ((SurfaceView) this.g).getHolder();
            Surface surface = holder.getSurface();
            boolean isValid = surface != null ? surface.isValid() : false;
            Log.d("AddMirrorVideoFragment", "surface.isValid: " + isValid);
            if (isValid) {
                this.h.a(1, this.g.getWidth(), this.g.getHeight());
                return;
            }
            Log.d("AddMirrorVideoFragment", "cameraSurfaceHolder.addCallback");
            holder.addCallback(this.l);
        } catch (Exception e2) {
            e2.printStackTrace();
            throw new AssertionError("[ERROR] :: Exception caused by StartCamera()");
        }
    }

    public void onPause() {
        Log.i("AddMirrorVideoFragment", "onPause()");
        this.i = false;
        if (this.h != null) {
            this.h.a();
        }
        super.onPause();
    }

    public void onDestroy() {
        Log.i("AddMirrorVideoFragment", "onDestroy()");
        if (this.h != null) {
            this.h.c();
            this.h = null;
        }
        if (this.f != null) {
            this.f.removeAllViews();
        }
        if (this.g != null) {
            if (this.g instanceof SurfaceView) {
                ((SurfaceView) this.g).getHolder().removeCallback(this.l);
            }
            this.g = null;
        }
        super.onDestroy();
    }

    public Message a(String str) {
        if (this.h != null) {
            return this.h.a(str);
        }
        return null;
    }

    public String a(Uri uri) {
        if (this.h != null) {
            return this.h.a(uri);
        }
        return null;
    }

    public boolean b() {
        if (this.e == null) {
            return true;
        }
        this.e.a(this.j);
        return true;
    }

    public void onClick(View view) {
        if (view != null) {
            switch (view.getId()) {
                case 2131165198:
                    if (this.e != null) {
                        this.e.a(this.j);
                        return;
                    }
                    return;
                case 2131165199:
                    if (this.e != null) {
                        this.e.a();
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    public void a(boolean z) {
        this.j = z;
    }

    public void a(C0033a aVar) {
        this.e = aVar;
    }
}
