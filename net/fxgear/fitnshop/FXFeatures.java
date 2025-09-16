package net.fxgear.fitnshop;

import android.content.Context;
import android.util.Log;
import net.fxgear.fitnshop.h;
import net.fxgear.fittingmodenative.f;

/* compiled from: FXFeatures */
public class FXFeatures extends h.a {
    private final String A = FXFeatures.class.getSimpleName();
    private final String B;
    private final String C;
    private final String D;
    private final String E;
    private final String F;
    private final String G;
    private final String H;
    private final String I;
    private final String J;
    private final String K;
    private final String L;
    private final String M;
    private final String N;
    private final String O;
    private final String P;
    private final String Q;
    private final String R;
    private final String S;
    private final String T;
    private final String U;
    private final String V;
    private final String W;
    private final String X;
    private final String Y;
    private final String Z;
    private final String aa;
    private final String ab;
    private final String ac;
    private final String ad;
    private final String ae;
    private boolean af = false;

    public g(Context context) {
        if (this.af) {
            this.V = "http://dev-mall-api.fitnshop.com";
            this.W = "http://dev-log.fitnshop.com:4080/";
            this.X = "http://dev-api.fitnshop.com";
            this.Y = "http://dev-api.fxmirror.net";
            this.Z = "http://dev-old-api.fxmirror.net";
            this.aa = "http://dev-data.fxmirror.net";
            this.ab = null;
            this.ac = "http://dev-mall-app.fitnshop.com";
            this.ad = "http://dev-data.fitnshop.com/";
            this.ae = "http://dev-mall.fitnshop.com/wap";
            this.L = "http://stg-mall-api.fitnshop.com";
            this.M = "http://stg-log.fitnshop.com:4080/";
            this.N = "http://stg-api.fitnshop.com";
            this.O = "http://stg-api.fxmirror.net";
            this.P = "http://stg-old-api.fxmirror.net:8088";
            this.Q = "http://stg-data.fxmirror.net";
            this.R = null;
            this.S = "http://stg-mall-app.fitnshop.com";
            this.T = "http://stg-data.fitnshop.com/";
            this.U = "http://stg-mall.fitnshop.com/wap";
            this.B = "http://prd-mall-api.fitnshop.com";
            this.C = "http://log.fitnshop.com:4080/";
            this.D = "http://api.fitnshop.com";
            this.E = "http://api.fxmirror.net";
            this.F = "http://old-api.fxmirror.net:8088";
            this.G = "http://data.fxmirror.net";
            this.H = null;
            this.I = "http://prd-mall-app.fitnshop.com";
            this.J = "http://bdata.fitnshop.com/";
            this.K = "http://mall.fitnshop.com/wap";
        } else {
            this.V = "http://dev-api.fitnshop.com";
            this.W = "http://dev-log.fitnshop.com:4080/";
            this.X = "http://dev-api.fitnshop.com";
            this.Y = "http://dev-api.fxmirror.net";
            this.Z = "http://dev-old-api.fxmirror.net";
            this.aa = "http://dev-data.fxmirror.net";
            this.ab = "d470ed1a-d50d-40c3-80fa-95857b400ce9";
            this.ac = "http://dev-app.fitnshop.com";
            this.ad = "http://dev-data.fitnshop.com/";
            this.ae = "http://dev-mall.fitnshop.com/wap";
            this.L = "http://stg-api.fitnshop.com";
            this.M = "http://stg-log.fitnshop.com:4080/";
            this.N = "http://stg-api.fitnshop.com";
            this.O = "http://stg-api.fxmirror.net";
            this.P = "http://stg-old-api.fxmirror.net:8088";
            this.Q = "http://stg-data.fxmirror.net";
            this.R = "d2c3b071-985a-4e4d-9775-808629b59203";
            this.S = "http://stg-app.fitnshop.com";
            this.T = "http://stg-data.fitnshop.com/";
            this.U = "http://stg-mall.fitnshop.com/wap";
            this.B = "http://api.fitnshop.com";
            this.C = "http://log.fitnshop.com:4080/";
            this.D = "http://api.fitnshop.com";
            this.E = "http://api.fxmirror.net";
            this.F = "http://old-api.fxmirror.net:8088";
            this.G = "http://data.fxmirror.net";
            this.H = "9d0f4a78-1a0f-42a7-bce6-7c6181983ebb";
            this.I = "http://app.fitnshop.com";
            this.J = "http://bdata.fitnshop.com/";
            this.K = "http://mall.fitnshop.com/wap";
        }
        this.f1166b = true;
        if (this.l) {
            this.d = true;
        }
        switch (0) {
            case 0:
                this.f1165a = false;
                this.f = false;
                if (this.l) {
                    h.c = 15;
                }
                f.a(false);
                break;
            case 1:
                this.f1165a = false;
                this.f = false;
                if (this.l) {
                    h.c = 51;
                }
                f.a(false);
                break;
            default:
                this.f1165a = true;
                this.f = true;
                if (this.l) {
                    h.c = 116;
                }
                f.a(true);
                break;
        }
        a(0);
        a(context);
    }

    public void a(int i) {
        String str;
        Log.d(this.A, "SetNetworkOptions()+");
        if (this.m != i) {
            this.m = i;
            switch (i) {
                case 0:
                    this.n = this.B;
                    this.o = this.C;
                    this.p = this.D;
                    this.q = this.E;
                    this.r = this.F;
                    this.s = this.G;
                    this.t = this.H;
                    this.x = this.H;
                    this.y = this.J;
                    this.w = this.I;
                    this.z = this.K;
                    str = "SERVER_PRODUCTION";
                    break;
                case 1:
                    this.n = this.L;
                    this.o = this.M;
                    this.p = this.N;
                    this.q = this.O;
                    this.r = this.P;
                    this.s = this.Q;
                    this.t = this.R;
                    this.x = this.R;
                    this.y = this.T;
                    this.w = this.S;
                    this.z = this.U;
                    str = "SERVER_STAGING";
                    break;
                default:
                    this.n = this.V;
                    this.o = this.W;
                    this.p = this.X;
                    this.q = this.Y;
                    this.r = this.Z;
                    this.s = this.aa;
                    this.t = this.ab;
                    this.x = this.ab;
                    this.y = this.ad;
                    this.w = this.ac;
                    this.z = this.ae;
                    str = "SERVER_DEVELOPMENT";
                    break;
            }
            if (this.f1165a) {
                String str2 = this.A;
                Log.e(str2, "Target server : " + str);
            }
        }
    }
}
