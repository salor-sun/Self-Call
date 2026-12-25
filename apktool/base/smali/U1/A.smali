.class public abstract LU1/A;
.super Landroidx/media3/exoplayer/h;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LU1/A$c;,
        LU1/A$e;,
        LU1/A$b;,
        LU1/A$d;
    }
.end annotation


# static fields
.field private static final Y0:[B


# instance fields
.field private A0:Z

.field private B0:Z

.field private C0:Z

.field private D0:I

.field private E0:I

.field private F0:I

.field private G0:Z

.field private H0:Z

.field private final I:LU1/q$b;

.field private I0:Z

.field private final J:LU1/E;

.field private J0:J

.field private final K:Z

.field private K0:J

.field private final L:F

.field private L0:Z

.field private final M:LK1/f;

.field private M0:Z

.field private final N:LK1/f;

.field private N0:Z

.field private final O:LK1/f;

.field private O0:Z

.field private final P:LU1/i;

.field private P0:Landroidx/media3/exoplayer/s;

.field private final Q:Landroid/media/MediaCodec$BufferInfo;

.field protected Q0:LL1/b;

.field private final R:Ljava/util/ArrayDeque;

.field private R0:LU1/A$e;

.field private final S:LN1/b0;

.field private S0:J

.field private T:LD1/v;

.field private T0:Z

.field private U:LD1/v;

.field private U0:Z

.field private V:LQ1/m;

.field private V0:Z

.field private W:LQ1/m;

.field private W0:J

.field private X:Landroidx/media3/exoplayer/N0$a;

.field private X0:J

.field private Y:Landroid/media/MediaCrypto;

.field private Z:J

.field private a0:F

.field private b0:F

.field private c0:LU1/q;

.field private d0:LD1/v;

.field private e0:Landroid/media/MediaFormat;

.field private f0:Z

.field private g0:F

.field private h0:Ljava/util/ArrayDeque;

.field private i0:LU1/A$c;

.field private j0:LU1/t;

.field private k0:I

.field private l0:Z

.field private m0:Z

.field private n0:Z

.field private o0:Z

.field private p0:Z

.field private q0:Z

.field private r0:J

.field private s0:Z

.field private t0:J

.field private u0:I

.field private v0:I

.field private w0:Ljava/nio/ByteBuffer;

.field private x0:Z

.field private y0:Z

.field private z0:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0x26

    .line 2
    .line 3
    new-array v0, v0, [B

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v0, LU1/A;->Y0:[B

    .line 9
    .line 10
    return-void

    .line 11
    :array_0
    .array-data 1
        0x0t
        0x0t
        0x1t
        0x67t
        0x42t
        -0x40t
        0xbt
        -0x26t
        0x25t
        -0x70t
        0x0t
        0x0t
        0x1t
        0x68t
        -0x32t
        0xft
        0x13t
        0x20t
        0x0t
        0x0t
        0x1t
        0x65t
        -0x78t
        -0x7ct
        0xdt
        -0x32t
        0x71t
        0x18t
        -0x60t
        0x0t
        0x2ft
        -0x41t
        0x1ct
        0x31t
        -0x3dt
        0x27t
        0x5dt
        0x78t
    .end array-data
.end method

.method public constructor <init>(ILU1/q$b;LU1/E;ZF)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/h;-><init>(I)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LU1/A;->I:LU1/q$b;

    .line 5
    .line 6
    invoke-static {p3}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, LU1/E;

    .line 11
    .line 12
    iput-object p1, p0, LU1/A;->J:LU1/E;

    .line 13
    .line 14
    iput-boolean p4, p0, LU1/A;->K:Z

    .line 15
    .line 16
    iput p5, p0, LU1/A;->L:F

    .line 17
    .line 18
    invoke-static {}, LK1/f;->B()LK1/f;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, LU1/A;->M:LK1/f;

    .line 23
    .line 24
    new-instance p1, LK1/f;

    .line 25
    .line 26
    const/4 p2, 0x0

    .line 27
    invoke-direct {p1, p2}, LK1/f;-><init>(I)V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, LU1/A;->N:LK1/f;

    .line 31
    .line 32
    new-instance p1, LK1/f;

    .line 33
    .line 34
    const/4 p3, 0x2

    .line 35
    invoke-direct {p1, p3}, LK1/f;-><init>(I)V

    .line 36
    .line 37
    .line 38
    iput-object p1, p0, LU1/A;->O:LK1/f;

    .line 39
    .line 40
    new-instance p1, LU1/i;

    .line 41
    .line 42
    invoke-direct {p1}, LU1/i;-><init>()V

    .line 43
    .line 44
    .line 45
    iput-object p1, p0, LU1/A;->P:LU1/i;

    .line 46
    .line 47
    new-instance p3, Landroid/media/MediaCodec$BufferInfo;

    .line 48
    .line 49
    invoke-direct {p3}, Landroid/media/MediaCodec$BufferInfo;-><init>()V

    .line 50
    .line 51
    .line 52
    iput-object p3, p0, LU1/A;->Q:Landroid/media/MediaCodec$BufferInfo;

    .line 53
    .line 54
    const/high16 p3, 0x3f800000    # 1.0f

    .line 55
    .line 56
    iput p3, p0, LU1/A;->a0:F

    .line 57
    .line 58
    iput p3, p0, LU1/A;->b0:F

    .line 59
    .line 60
    const-wide p3, -0x7fffffffffffffffL    # -4.9E-324

    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    iput-wide p3, p0, LU1/A;->Z:J

    .line 66
    .line 67
    new-instance p5, Ljava/util/ArrayDeque;

    .line 68
    .line 69
    invoke-direct {p5}, Ljava/util/ArrayDeque;-><init>()V

    .line 70
    .line 71
    .line 72
    iput-object p5, p0, LU1/A;->R:Ljava/util/ArrayDeque;

    .line 73
    .line 74
    sget-object p5, LU1/A$e;->e:LU1/A$e;

    .line 75
    .line 76
    iput-object p5, p0, LU1/A;->R0:LU1/A$e;

    .line 77
    .line 78
    invoke-virtual {p1, p2}, LK1/f;->y(I)V

    .line 79
    .line 80
    .line 81
    iget-object p1, p1, LK1/f;->t:Ljava/nio/ByteBuffer;

    .line 82
    .line 83
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 84
    .line 85
    .line 86
    move-result-object p5

    .line 87
    invoke-virtual {p1, p5}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 88
    .line 89
    .line 90
    new-instance p1, LN1/b0;

    .line 91
    .line 92
    invoke-direct {p1}, LN1/b0;-><init>()V

    .line 93
    .line 94
    .line 95
    iput-object p1, p0, LU1/A;->S:LN1/b0;

    .line 96
    .line 97
    const/high16 p1, -0x40800000    # -1.0f

    .line 98
    .line 99
    iput p1, p0, LU1/A;->g0:F

    .line 100
    .line 101
    iput p2, p0, LU1/A;->k0:I

    .line 102
    .line 103
    iput p2, p0, LU1/A;->D0:I

    .line 104
    .line 105
    const/4 p1, -0x1

    .line 106
    iput p1, p0, LU1/A;->u0:I

    .line 107
    .line 108
    iput p1, p0, LU1/A;->v0:I

    .line 109
    .line 110
    iput-wide p3, p0, LU1/A;->t0:J

    .line 111
    .line 112
    iput-wide p3, p0, LU1/A;->J0:J

    .line 113
    .line 114
    iput-wide p3, p0, LU1/A;->K0:J

    .line 115
    .line 116
    iput-wide p3, p0, LU1/A;->S0:J

    .line 117
    .line 118
    iput-wide p3, p0, LU1/A;->r0:J

    .line 119
    .line 120
    iput p2, p0, LU1/A;->E0:I

    .line 121
    .line 122
    iput p2, p0, LU1/A;->F0:I

    .line 123
    .line 124
    new-instance p1, LL1/b;

    .line 125
    .line 126
    invoke-direct {p1}, LL1/b;-><init>()V

    .line 127
    .line 128
    .line 129
    iput-object p1, p0, LU1/A;->Q0:LL1/b;

    .line 130
    .line 131
    iput-wide p3, p0, LU1/A;->W0:J

    .line 132
    .line 133
    iput-wide p3, p0, LU1/A;->X0:J

    .line 134
    .line 135
    return-void
.end method

.method private static A0(Ljava/lang/String;)Z
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1d

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const-string v0, "c2.android.aac.decoder"

    .line 8
    .line 9
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0
.end method

.method private A1()V
    .locals 6

    .line 1
    iget-wide v0, p0, LU1/A;->X0:J

    .line 2
    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    cmp-long v0, v0, v2

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Landroidx/media3/exoplayer/h;->Y()J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    iget-wide v4, p0, LU1/A;->X0:J

    .line 17
    .line 18
    cmp-long v0, v0, v4

    .line 19
    .line 20
    if-gtz v0, :cond_0

    .line 21
    .line 22
    iget-wide v0, p0, LU1/A;->S0:J

    .line 23
    .line 24
    cmp-long v0, v0, v4

    .line 25
    .line 26
    if-gez v0, :cond_0

    .line 27
    .line 28
    const/4 v0, 0x1

    .line 29
    iput-boolean v0, p0, LU1/A;->V0:Z

    .line 30
    .line 31
    iput-wide v2, p0, LU1/A;->X0:J

    .line 32
    .line 33
    :cond_0
    return-void
.end method

.method private B1()V
    .locals 3

    .line 1
    iget v0, p0, LU1/A;->F0:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, v1, :cond_2

    .line 5
    .line 6
    const/4 v2, 0x2

    .line 7
    if-eq v0, v2, :cond_1

    .line 8
    .line 9
    const/4 v2, 0x3

    .line 10
    if-eq v0, v2, :cond_0

    .line 11
    .line 12
    iput-boolean v1, p0, LU1/A;->M0:Z

    .line 13
    .line 14
    invoke-virtual {p0}, LU1/A;->H1()V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-direct {p0}, LU1/A;->F1()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_1
    invoke-direct {p0}, LU1/A;->K0()V

    .line 23
    .line 24
    .line 25
    invoke-direct {p0}, LU1/A;->f2()V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_2
    invoke-direct {p0}, LU1/A;->K0()V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method private C0()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LU1/A;->z0:Z

    .line 3
    .line 4
    invoke-direct {p0}, LU1/A;->I1()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private D0()Z
    .locals 2

    .line 1
    iget-boolean v0, p0, LU1/A;->G0:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    iput v1, p0, LU1/A;->E0:I

    .line 7
    .line 8
    iget-boolean v0, p0, LU1/A;->m0:Z

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x3

    .line 13
    iput v0, p0, LU1/A;->F0:I

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    return v0

    .line 17
    :cond_0
    iput v1, p0, LU1/A;->F0:I

    .line 18
    .line 19
    :cond_1
    return v1
.end method

.method private D1()V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LU1/A;->I0:Z

    .line 3
    .line 4
    iget-object v1, p0, LU1/A;->c0:LU1/q;

    .line 5
    .line 6
    invoke-static {v1}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    check-cast v1, LU1/q;

    .line 11
    .line 12
    invoke-interface {v1}, LU1/q;->e()Landroid/media/MediaFormat;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    iget v2, p0, LU1/A;->k0:I

    .line 17
    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    const-string v2, "width"

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    const/16 v3, 0x20

    .line 27
    .line 28
    if-ne v2, v3, :cond_0

    .line 29
    .line 30
    const-string v2, "height"

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-ne v2, v3, :cond_0

    .line 37
    .line 38
    iput-boolean v0, p0, LU1/A;->p0:Z

    .line 39
    .line 40
    return-void

    .line 41
    :cond_0
    iput-object v1, p0, LU1/A;->e0:Landroid/media/MediaFormat;

    .line 42
    .line 43
    iput-boolean v0, p0, LU1/A;->f0:Z

    .line 44
    .line 45
    return-void
.end method

.method private E0()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LU1/A;->G0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput v0, p0, LU1/A;->E0:I

    .line 7
    .line 8
    const/4 v0, 0x3

    .line 9
    iput v0, p0, LU1/A;->F0:I

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-direct {p0}, LU1/A;->F1()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private E1(I)Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/h;->W()LL1/F;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LU1/A;->M:LK1/f;

    .line 6
    .line 7
    invoke-virtual {v1}, LK1/f;->l()V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, LU1/A;->M:LK1/f;

    .line 11
    .line 12
    or-int/lit8 p1, p1, 0x4

    .line 13
    .line 14
    invoke-virtual {p0, v0, v1, p1}, Landroidx/media3/exoplayer/h;->p0(LL1/F;LK1/f;I)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    const/4 v1, -0x5

    .line 19
    const/4 v2, 0x1

    .line 20
    if-ne p1, v1, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0, v0}, LU1/A;->u1(LL1/F;)LL1/c;

    .line 23
    .line 24
    .line 25
    return v2

    .line 26
    :cond_0
    const/4 v0, -0x4

    .line 27
    if-ne p1, v0, :cond_1

    .line 28
    .line 29
    iget-object p1, p0, LU1/A;->M:LK1/f;

    .line 30
    .line 31
    invoke-virtual {p1}, LK1/a;->o()Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_1

    .line 36
    .line 37
    iput-boolean v2, p0, LU1/A;->L0:Z

    .line 38
    .line 39
    invoke-direct {p0}, LU1/A;->B1()V

    .line 40
    .line 41
    .line 42
    :cond_1
    const/4 p1, 0x0

    .line 43
    return p1
.end method

.method private F0()Z
    .locals 2

    .line 1
    iget-boolean v0, p0, LU1/A;->G0:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    iput v1, p0, LU1/A;->E0:I

    .line 7
    .line 8
    iget-boolean v0, p0, LU1/A;->m0:Z

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x3

    .line 13
    iput v0, p0, LU1/A;->F0:I

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    return v0

    .line 17
    :cond_0
    const/4 v0, 0x2

    .line 18
    iput v0, p0, LU1/A;->F0:I

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    invoke-direct {p0}, LU1/A;->f2()V

    .line 22
    .line 23
    .line 24
    :goto_0
    return v1
.end method

.method private F1()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LU1/A;->G1()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LU1/A;->o1()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private G0(JJ)Z
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LU1/A;->c0:LU1/q;

    .line 4
    .line 5
    invoke-static {v1}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    move-object v5, v1

    .line 10
    check-cast v5, LU1/q;

    .line 11
    .line 12
    invoke-direct {v0}, LU1/A;->e1()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    const/4 v15, 0x1

    .line 22
    const/4 v4, 0x0

    .line 23
    if-nez v1, :cond_a

    .line 24
    .line 25
    iget-boolean v1, v0, LU1/A;->n0:Z

    .line 26
    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    iget-boolean v1, v0, LU1/A;->H0:Z

    .line 30
    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    :try_start_0
    iget-object v1, v0, LU1/A;->Q:Landroid/media/MediaCodec$BufferInfo;

    .line 34
    .line 35
    invoke-interface {v5, v1}, LU1/q;->n(Landroid/media/MediaCodec$BufferInfo;)I

    .line 36
    .line 37
    .line 38
    move-result v1
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    goto :goto_0

    .line 40
    :catch_0
    invoke-direct {v0}, LU1/A;->B1()V

    .line 41
    .line 42
    .line 43
    iget-boolean v1, v0, LU1/A;->M0:Z

    .line 44
    .line 45
    if-eqz v1, :cond_0

    .line 46
    .line 47
    invoke-virtual {v0}, LU1/A;->G1()V

    .line 48
    .line 49
    .line 50
    :cond_0
    return v4

    .line 51
    :cond_1
    iget-object v1, v0, LU1/A;->Q:Landroid/media/MediaCodec$BufferInfo;

    .line 52
    .line 53
    invoke-interface {v5, v1}, LU1/q;->n(Landroid/media/MediaCodec$BufferInfo;)I

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    :goto_0
    if-gez v1, :cond_6

    .line 58
    .line 59
    const/4 v5, -0x2

    .line 60
    if-ne v1, v5, :cond_2

    .line 61
    .line 62
    invoke-direct {v0}, LU1/A;->D1()V

    .line 63
    .line 64
    .line 65
    return v15

    .line 66
    :cond_2
    iget-boolean v1, v0, LU1/A;->q0:Z

    .line 67
    .line 68
    if-eqz v1, :cond_4

    .line 69
    .line 70
    iget-boolean v1, v0, LU1/A;->L0:Z

    .line 71
    .line 72
    if-nez v1, :cond_3

    .line 73
    .line 74
    iget v1, v0, LU1/A;->E0:I

    .line 75
    .line 76
    const/4 v5, 0x2

    .line 77
    if-ne v1, v5, :cond_4

    .line 78
    .line 79
    :cond_3
    invoke-direct {v0}, LU1/A;->B1()V

    .line 80
    .line 81
    .line 82
    :cond_4
    iget-wide v5, v0, LU1/A;->r0:J

    .line 83
    .line 84
    cmp-long v1, v5, v2

    .line 85
    .line 86
    if-eqz v1, :cond_5

    .line 87
    .line 88
    const-wide/16 v1, 0x64

    .line 89
    .line 90
    add-long/2addr v5, v1

    .line 91
    invoke-virtual {v0}, Landroidx/media3/exoplayer/h;->U()LG1/i;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-interface {v1}, LG1/i;->b()J

    .line 96
    .line 97
    .line 98
    move-result-wide v1

    .line 99
    cmp-long v1, v5, v1

    .line 100
    .line 101
    if-gez v1, :cond_5

    .line 102
    .line 103
    invoke-direct {v0}, LU1/A;->B1()V

    .line 104
    .line 105
    .line 106
    :cond_5
    return v4

    .line 107
    :cond_6
    iget-boolean v6, v0, LU1/A;->p0:Z

    .line 108
    .line 109
    if-eqz v6, :cond_7

    .line 110
    .line 111
    iput-boolean v4, v0, LU1/A;->p0:Z

    .line 112
    .line 113
    invoke-interface {v5, v1, v4}, LU1/q;->o(IZ)V

    .line 114
    .line 115
    .line 116
    return v15

    .line 117
    :cond_7
    iget-object v6, v0, LU1/A;->Q:Landroid/media/MediaCodec$BufferInfo;

    .line 118
    .line 119
    iget v7, v6, Landroid/media/MediaCodec$BufferInfo;->size:I

    .line 120
    .line 121
    if-nez v7, :cond_8

    .line 122
    .line 123
    iget v6, v6, Landroid/media/MediaCodec$BufferInfo;->flags:I

    .line 124
    .line 125
    and-int/lit8 v6, v6, 0x4

    .line 126
    .line 127
    if-eqz v6, :cond_8

    .line 128
    .line 129
    invoke-direct {v0}, LU1/A;->B1()V

    .line 130
    .line 131
    .line 132
    return v4

    .line 133
    :cond_8
    iput v1, v0, LU1/A;->v0:I

    .line 134
    .line 135
    invoke-interface {v5, v1}, LU1/q;->q(I)Ljava/nio/ByteBuffer;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    iput-object v1, v0, LU1/A;->w0:Ljava/nio/ByteBuffer;

    .line 140
    .line 141
    if-eqz v1, :cond_9

    .line 142
    .line 143
    iget-object v6, v0, LU1/A;->Q:Landroid/media/MediaCodec$BufferInfo;

    .line 144
    .line 145
    iget v6, v6, Landroid/media/MediaCodec$BufferInfo;->offset:I

    .line 146
    .line 147
    invoke-virtual {v1, v6}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 148
    .line 149
    .line 150
    iget-object v1, v0, LU1/A;->w0:Ljava/nio/ByteBuffer;

    .line 151
    .line 152
    iget-object v6, v0, LU1/A;->Q:Landroid/media/MediaCodec$BufferInfo;

    .line 153
    .line 154
    iget v7, v6, Landroid/media/MediaCodec$BufferInfo;->offset:I

    .line 155
    .line 156
    iget v6, v6, Landroid/media/MediaCodec$BufferInfo;->size:I

    .line 157
    .line 158
    add-int/2addr v7, v6

    .line 159
    invoke-virtual {v1, v7}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 160
    .line 161
    .line 162
    :cond_9
    iget-object v1, v0, LU1/A;->Q:Landroid/media/MediaCodec$BufferInfo;

    .line 163
    .line 164
    iget-wide v6, v1, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    .line 165
    .line 166
    invoke-virtual {v0, v6, v7}, LU1/A;->g2(J)V

    .line 167
    .line 168
    .line 169
    :cond_a
    iget-object v1, v0, LU1/A;->Q:Landroid/media/MediaCodec$BufferInfo;

    .line 170
    .line 171
    iget-wide v6, v1, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    .line 172
    .line 173
    invoke-virtual {v0}, Landroidx/media3/exoplayer/h;->Y()J

    .line 174
    .line 175
    .line 176
    move-result-wide v8

    .line 177
    cmp-long v1, v6, v8

    .line 178
    .line 179
    if-gez v1, :cond_b

    .line 180
    .line 181
    move v1, v15

    .line 182
    goto :goto_1

    .line 183
    :cond_b
    move v1, v4

    .line 184
    :goto_1
    iput-boolean v1, v0, LU1/A;->x0:Z

    .line 185
    .line 186
    iget-wide v6, v0, LU1/A;->K0:J

    .line 187
    .line 188
    cmp-long v1, v6, v2

    .line 189
    .line 190
    if-eqz v1, :cond_c

    .line 191
    .line 192
    iget-object v1, v0, LU1/A;->Q:Landroid/media/MediaCodec$BufferInfo;

    .line 193
    .line 194
    iget-wide v8, v1, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    .line 195
    .line 196
    cmp-long v1, v6, v8

    .line 197
    .line 198
    if-gtz v1, :cond_c

    .line 199
    .line 200
    move v1, v15

    .line 201
    goto :goto_2

    .line 202
    :cond_c
    move v1, v4

    .line 203
    :goto_2
    iput-boolean v1, v0, LU1/A;->y0:Z

    .line 204
    .line 205
    iget-boolean v1, v0, LU1/A;->V0:Z

    .line 206
    .line 207
    if-eqz v1, :cond_e

    .line 208
    .line 209
    iget-wide v6, v0, LU1/A;->W0:J

    .line 210
    .line 211
    cmp-long v1, v6, v2

    .line 212
    .line 213
    if-eqz v1, :cond_d

    .line 214
    .line 215
    iget-object v1, v0, LU1/A;->Q:Landroid/media/MediaCodec$BufferInfo;

    .line 216
    .line 217
    iget-wide v8, v1, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    .line 218
    .line 219
    cmp-long v1, v8, v6

    .line 220
    .line 221
    if-gtz v1, :cond_d

    .line 222
    .line 223
    iput-boolean v4, v0, LU1/A;->V0:Z

    .line 224
    .line 225
    iput-wide v2, v0, LU1/A;->W0:J

    .line 226
    .line 227
    goto :goto_3

    .line 228
    :cond_d
    iget-object v1, v0, LU1/A;->Q:Landroid/media/MediaCodec$BufferInfo;

    .line 229
    .line 230
    iget-wide v1, v1, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    .line 231
    .line 232
    iput-wide v1, v0, LU1/A;->W0:J

    .line 233
    .line 234
    iput-boolean v15, v0, LU1/A;->x0:Z

    .line 235
    .line 236
    iput-boolean v4, v0, LU1/A;->y0:Z

    .line 237
    .line 238
    :cond_e
    :goto_3
    iget-boolean v1, v0, LU1/A;->n0:Z

    .line 239
    .line 240
    if-eqz v1, :cond_10

    .line 241
    .line 242
    iget-boolean v1, v0, LU1/A;->H0:Z

    .line 243
    .line 244
    if-eqz v1, :cond_10

    .line 245
    .line 246
    :try_start_1
    iget-object v6, v0, LU1/A;->w0:Ljava/nio/ByteBuffer;

    .line 247
    .line 248
    iget v7, v0, LU1/A;->v0:I

    .line 249
    .line 250
    iget-object v1, v0, LU1/A;->Q:Landroid/media/MediaCodec$BufferInfo;

    .line 251
    .line 252
    iget v8, v1, Landroid/media/MediaCodec$BufferInfo;->flags:I

    .line 253
    .line 254
    iget-wide v10, v1, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    .line 255
    .line 256
    iget-boolean v12, v0, LU1/A;->x0:Z

    .line 257
    .line 258
    iget-boolean v13, v0, LU1/A;->y0:Z

    .line 259
    .line 260
    iget-object v1, v0, LU1/A;->U:LD1/v;

    .line 261
    .line 262
    invoke-static {v1}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v1

    .line 266
    move-object v14, v1

    .line 267
    check-cast v14, LD1/v;
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_1

    .line 268
    .line 269
    const/4 v9, 0x1

    .line 270
    move-wide/from16 v1, p1

    .line 271
    .line 272
    move/from16 v16, v4

    .line 273
    .line 274
    move-wide/from16 v3, p3

    .line 275
    .line 276
    :try_start_2
    invoke-virtual/range {v0 .. v14}, LU1/A;->C1(JJLU1/q;Ljava/nio/ByteBuffer;IIIJZZLD1/v;)Z

    .line 277
    .line 278
    .line 279
    move-result v1
    :try_end_2
    .catch Ljava/lang/IllegalStateException; {:try_start_2 .. :try_end_2} :catch_2

    .line 280
    goto :goto_4

    .line 281
    :catch_1
    move/from16 v16, v4

    .line 282
    .line 283
    :catch_2
    invoke-direct {v0}, LU1/A;->B1()V

    .line 284
    .line 285
    .line 286
    iget-boolean v1, v0, LU1/A;->M0:Z

    .line 287
    .line 288
    if-eqz v1, :cond_f

    .line 289
    .line 290
    invoke-virtual {v0}, LU1/A;->G1()V

    .line 291
    .line 292
    .line 293
    :cond_f
    return v16

    .line 294
    :cond_10
    move/from16 v16, v4

    .line 295
    .line 296
    iget-object v6, v0, LU1/A;->w0:Ljava/nio/ByteBuffer;

    .line 297
    .line 298
    iget v7, v0, LU1/A;->v0:I

    .line 299
    .line 300
    iget-object v1, v0, LU1/A;->Q:Landroid/media/MediaCodec$BufferInfo;

    .line 301
    .line 302
    iget v8, v1, Landroid/media/MediaCodec$BufferInfo;->flags:I

    .line 303
    .line 304
    iget-wide v10, v1, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    .line 305
    .line 306
    iget-boolean v12, v0, LU1/A;->x0:Z

    .line 307
    .line 308
    iget-boolean v13, v0, LU1/A;->y0:Z

    .line 309
    .line 310
    iget-object v1, v0, LU1/A;->U:LD1/v;

    .line 311
    .line 312
    invoke-static {v1}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 313
    .line 314
    .line 315
    move-result-object v1

    .line 316
    move-object v14, v1

    .line 317
    check-cast v14, LD1/v;

    .line 318
    .line 319
    const/4 v9, 0x1

    .line 320
    move-wide/from16 v1, p1

    .line 321
    .line 322
    move-wide/from16 v3, p3

    .line 323
    .line 324
    invoke-virtual/range {v0 .. v14}, LU1/A;->C1(JJLU1/q;Ljava/nio/ByteBuffer;IIIJZZLD1/v;)Z

    .line 325
    .line 326
    .line 327
    move-result v1

    .line 328
    :goto_4
    if-eqz v1, :cond_14

    .line 329
    .line 330
    iget-object v1, v0, LU1/A;->Q:Landroid/media/MediaCodec$BufferInfo;

    .line 331
    .line 332
    iget-wide v1, v1, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    .line 333
    .line 334
    invoke-virtual {v0, v1, v2}, LU1/A;->x1(J)V

    .line 335
    .line 336
    .line 337
    iget-object v1, v0, LU1/A;->Q:Landroid/media/MediaCodec$BufferInfo;

    .line 338
    .line 339
    iget v1, v1, Landroid/media/MediaCodec$BufferInfo;->flags:I

    .line 340
    .line 341
    and-int/lit8 v1, v1, 0x4

    .line 342
    .line 343
    if-eqz v1, :cond_11

    .line 344
    .line 345
    move v4, v15

    .line 346
    goto :goto_5

    .line 347
    :cond_11
    move/from16 v4, v16

    .line 348
    .line 349
    :goto_5
    if-nez v4, :cond_12

    .line 350
    .line 351
    iget-boolean v1, v0, LU1/A;->H0:Z

    .line 352
    .line 353
    if-eqz v1, :cond_12

    .line 354
    .line 355
    iget-boolean v1, v0, LU1/A;->y0:Z

    .line 356
    .line 357
    if-eqz v1, :cond_12

    .line 358
    .line 359
    invoke-virtual {v0}, Landroidx/media3/exoplayer/h;->U()LG1/i;

    .line 360
    .line 361
    .line 362
    move-result-object v1

    .line 363
    invoke-interface {v1}, LG1/i;->b()J

    .line 364
    .line 365
    .line 366
    move-result-wide v1

    .line 367
    iput-wide v1, v0, LU1/A;->r0:J

    .line 368
    .line 369
    :cond_12
    invoke-direct {v0}, LU1/A;->N1()V

    .line 370
    .line 371
    .line 372
    if-nez v4, :cond_13

    .line 373
    .line 374
    return v15

    .line 375
    :cond_13
    invoke-direct {v0}, LU1/A;->B1()V

    .line 376
    .line 377
    .line 378
    :cond_14
    return v16
.end method

.method private H0(LU1/t;LD1/v;LQ1/m;LQ1/m;)Z
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    if-ne p3, p4, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x1

    .line 6
    if-eqz p4, :cond_a

    .line 7
    .line 8
    if-nez p3, :cond_1

    .line 9
    .line 10
    goto/16 :goto_0

    .line 11
    .line 12
    :cond_1
    invoke-interface {p4}, LQ1/m;->g()LK1/b;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    if-nez v2, :cond_2

    .line 17
    .line 18
    return v1

    .line 19
    :cond_2
    invoke-interface {p3}, LQ1/m;->g()LK1/b;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    if-eqz v3, :cond_a

    .line 24
    .line 25
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-virtual {v4, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-nez v3, :cond_3

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_3
    instance-of v2, v2, LQ1/B;

    .line 41
    .line 42
    if-nez v2, :cond_4

    .line 43
    .line 44
    return v0

    .line 45
    :cond_4
    invoke-interface {p4}, LQ1/m;->b()Ljava/util/UUID;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-interface {p3}, LQ1/m;->b()Ljava/util/UUID;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-virtual {v2, v3}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-nez v2, :cond_5

    .line 58
    .line 59
    return v1

    .line 60
    :cond_5
    sget-object v2, LD1/j;->e:Ljava/util/UUID;

    .line 61
    .line 62
    invoke-interface {p3}, LQ1/m;->b()Ljava/util/UUID;

    .line 63
    .line 64
    .line 65
    move-result-object p3

    .line 66
    invoke-virtual {v2, p3}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result p3

    .line 70
    if-nez p3, :cond_a

    .line 71
    .line 72
    invoke-interface {p4}, LQ1/m;->b()Ljava/util/UUID;

    .line 73
    .line 74
    .line 75
    move-result-object p3

    .line 76
    invoke-virtual {v2, p3}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result p3

    .line 80
    if-eqz p3, :cond_6

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_6
    iget-boolean p1, p1, LU1/t;->g:Z

    .line 84
    .line 85
    if-nez p1, :cond_9

    .line 86
    .line 87
    invoke-interface {p4}, LQ1/m;->getState()I

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    const/4 p3, 0x2

    .line 92
    if-eq p1, p3, :cond_8

    .line 93
    .line 94
    invoke-interface {p4}, LQ1/m;->getState()I

    .line 95
    .line 96
    .line 97
    move-result p1

    .line 98
    const/4 p3, 0x3

    .line 99
    if-eq p1, p3, :cond_7

    .line 100
    .line 101
    invoke-interface {p4}, LQ1/m;->getState()I

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    const/4 p3, 0x4

    .line 106
    if-ne p1, p3, :cond_9

    .line 107
    .line 108
    :cond_7
    iget-object p1, p2, LD1/v;->o:Ljava/lang/String;

    .line 109
    .line 110
    invoke-static {p1}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    check-cast p1, Ljava/lang/String;

    .line 115
    .line 116
    invoke-interface {p4, p1}, LQ1/m;->i(Ljava/lang/String;)Z

    .line 117
    .line 118
    .line 119
    move-result p1

    .line 120
    if-eqz p1, :cond_9

    .line 121
    .line 122
    :cond_8
    return v1

    .line 123
    :cond_9
    return v0

    .line 124
    :cond_a
    :goto_0
    return v1
.end method

.method private I1()V
    .locals 2

    .line 1
    invoke-direct {p0}, LU1/A;->L1()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, LU1/A;->B0:Z

    .line 6
    .line 7
    iget-object v1, p0, LU1/A;->P:LU1/i;

    .line 8
    .line 9
    invoke-virtual {v1}, LU1/i;->l()V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, LU1/A;->O:LK1/f;

    .line 13
    .line 14
    invoke-virtual {v1}, LK1/f;->l()V

    .line 15
    .line 16
    .line 17
    iput-boolean v0, p0, LU1/A;->A0:Z

    .line 18
    .line 19
    iget-object v0, p0, LU1/A;->S:LN1/b0;

    .line 20
    .line 21
    invoke-virtual {v0}, LN1/b0;->d()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method private J0()Z
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v0, v1, LU1/A;->c0:LU1/q;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v0, :cond_1d

    .line 7
    .line 8
    iget v0, v1, LU1/A;->E0:I

    .line 9
    .line 10
    const/4 v3, 0x2

    .line 11
    if-eq v0, v3, :cond_1d

    .line 12
    .line 13
    iget-boolean v4, v1, LU1/A;->L0:Z

    .line 14
    .line 15
    if-eqz v4, :cond_0

    .line 16
    .line 17
    goto/16 :goto_5

    .line 18
    .line 19
    :cond_0
    if-nez v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {v1}, LU1/A;->X1()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    invoke-direct {v1}, LU1/A;->E0()V

    .line 28
    .line 29
    .line 30
    :cond_1
    iget-object v0, v1, LU1/A;->c0:LU1/q;

    .line 31
    .line 32
    invoke-static {v0}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    move-object v4, v0

    .line 37
    check-cast v4, LU1/q;

    .line 38
    .line 39
    iget v0, v1, LU1/A;->u0:I

    .line 40
    .line 41
    if-gez v0, :cond_3

    .line 42
    .line 43
    invoke-interface {v4}, LU1/q;->m()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    iput v0, v1, LU1/A;->u0:I

    .line 48
    .line 49
    if-gez v0, :cond_2

    .line 50
    .line 51
    return v2

    .line 52
    :cond_2
    iget-object v5, v1, LU1/A;->N:LK1/f;

    .line 53
    .line 54
    invoke-interface {v4, v0}, LU1/q;->i(I)Ljava/nio/ByteBuffer;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iput-object v0, v5, LK1/f;->t:Ljava/nio/ByteBuffer;

    .line 59
    .line 60
    iget-object v0, v1, LU1/A;->N:LK1/f;

    .line 61
    .line 62
    invoke-virtual {v0}, LK1/f;->l()V

    .line 63
    .line 64
    .line 65
    :cond_3
    iget v0, v1, LU1/A;->E0:I

    .line 66
    .line 67
    const/4 v11, 0x1

    .line 68
    if-ne v0, v11, :cond_5

    .line 69
    .line 70
    iget-boolean v0, v1, LU1/A;->q0:Z

    .line 71
    .line 72
    if-eqz v0, :cond_4

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_4
    iput-boolean v11, v1, LU1/A;->H0:Z

    .line 76
    .line 77
    iget v5, v1, LU1/A;->u0:I

    .line 78
    .line 79
    const-wide/16 v8, 0x0

    .line 80
    .line 81
    const/4 v10, 0x4

    .line 82
    const/4 v6, 0x0

    .line 83
    const/4 v7, 0x0

    .line 84
    invoke-interface/range {v4 .. v10}, LU1/q;->c(IIIJI)V

    .line 85
    .line 86
    .line 87
    invoke-direct {v1}, LU1/A;->M1()V

    .line 88
    .line 89
    .line 90
    :goto_0
    iput v3, v1, LU1/A;->E0:I

    .line 91
    .line 92
    return v2

    .line 93
    :cond_5
    iget-boolean v0, v1, LU1/A;->o0:Z

    .line 94
    .line 95
    if-eqz v0, :cond_6

    .line 96
    .line 97
    iput-boolean v2, v1, LU1/A;->o0:Z

    .line 98
    .line 99
    iget-object v0, v1, LU1/A;->N:LK1/f;

    .line 100
    .line 101
    iget-object v0, v0, LK1/f;->t:Ljava/nio/ByteBuffer;

    .line 102
    .line 103
    invoke-static {v0}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    check-cast v0, Ljava/nio/ByteBuffer;

    .line 108
    .line 109
    sget-object v2, LU1/A;->Y0:[B

    .line 110
    .line 111
    invoke-virtual {v0, v2}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 112
    .line 113
    .line 114
    iget v5, v1, LU1/A;->u0:I

    .line 115
    .line 116
    array-length v7, v2

    .line 117
    const-wide/16 v8, 0x0

    .line 118
    .line 119
    const/4 v10, 0x0

    .line 120
    const/4 v6, 0x0

    .line 121
    invoke-interface/range {v4 .. v10}, LU1/q;->c(IIIJI)V

    .line 122
    .line 123
    .line 124
    invoke-direct {v1}, LU1/A;->M1()V

    .line 125
    .line 126
    .line 127
    iput-boolean v11, v1, LU1/A;->G0:Z

    .line 128
    .line 129
    return v11

    .line 130
    :cond_6
    iget v0, v1, LU1/A;->D0:I

    .line 131
    .line 132
    if-ne v0, v11, :cond_8

    .line 133
    .line 134
    move v0, v2

    .line 135
    :goto_1
    iget-object v5, v1, LU1/A;->d0:LD1/v;

    .line 136
    .line 137
    invoke-static {v5}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v5

    .line 141
    check-cast v5, LD1/v;

    .line 142
    .line 143
    iget-object v5, v5, LD1/v;->r:Ljava/util/List;

    .line 144
    .line 145
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 146
    .line 147
    .line 148
    move-result v5

    .line 149
    if-ge v0, v5, :cond_7

    .line 150
    .line 151
    iget-object v5, v1, LU1/A;->d0:LD1/v;

    .line 152
    .line 153
    iget-object v5, v5, LD1/v;->r:Ljava/util/List;

    .line 154
    .line 155
    invoke-interface {v5, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v5

    .line 159
    check-cast v5, [B

    .line 160
    .line 161
    iget-object v6, v1, LU1/A;->N:LK1/f;

    .line 162
    .line 163
    iget-object v6, v6, LK1/f;->t:Ljava/nio/ByteBuffer;

    .line 164
    .line 165
    invoke-static {v6}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v6

    .line 169
    check-cast v6, Ljava/nio/ByteBuffer;

    .line 170
    .line 171
    invoke-virtual {v6, v5}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 172
    .line 173
    .line 174
    add-int/lit8 v0, v0, 0x1

    .line 175
    .line 176
    goto :goto_1

    .line 177
    :cond_7
    iput v3, v1, LU1/A;->D0:I

    .line 178
    .line 179
    :cond_8
    iget-object v0, v1, LU1/A;->N:LK1/f;

    .line 180
    .line 181
    iget-object v0, v0, LK1/f;->t:Ljava/nio/ByteBuffer;

    .line 182
    .line 183
    invoke-static {v0}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    check-cast v0, Ljava/nio/ByteBuffer;

    .line 188
    .line 189
    invoke-virtual {v0}, Ljava/nio/Buffer;->position()I

    .line 190
    .line 191
    .line 192
    move-result v0

    .line 193
    invoke-virtual {v1}, Landroidx/media3/exoplayer/h;->W()LL1/F;

    .line 194
    .line 195
    .line 196
    move-result-object v5

    .line 197
    :try_start_0
    iget-object v6, v1, LU1/A;->N:LK1/f;

    .line 198
    .line 199
    invoke-virtual {v1, v5, v6, v2}, Landroidx/media3/exoplayer/h;->p0(LL1/F;LK1/f;I)I

    .line 200
    .line 201
    .line 202
    move-result v6
    :try_end_0
    .catch LK1/f$a; {:try_start_0 .. :try_end_0} :catch_0

    .line 203
    const/4 v7, -0x3

    .line 204
    if-ne v6, v7, :cond_a

    .line 205
    .line 206
    invoke-virtual {v1}, Landroidx/media3/exoplayer/h;->j()Z

    .line 207
    .line 208
    .line 209
    move-result v0

    .line 210
    if-eqz v0, :cond_9

    .line 211
    .line 212
    iget-wide v3, v1, LU1/A;->J0:J

    .line 213
    .line 214
    iput-wide v3, v1, LU1/A;->K0:J

    .line 215
    .line 216
    :cond_9
    return v2

    .line 217
    :cond_a
    const/4 v7, -0x5

    .line 218
    if-ne v6, v7, :cond_c

    .line 219
    .line 220
    iget v0, v1, LU1/A;->D0:I

    .line 221
    .line 222
    if-ne v0, v3, :cond_b

    .line 223
    .line 224
    iget-object v0, v1, LU1/A;->N:LK1/f;

    .line 225
    .line 226
    invoke-virtual {v0}, LK1/f;->l()V

    .line 227
    .line 228
    .line 229
    iput v11, v1, LU1/A;->D0:I

    .line 230
    .line 231
    :cond_b
    invoke-virtual {v1, v5}, LU1/A;->u1(LL1/F;)LL1/c;

    .line 232
    .line 233
    .line 234
    return v11

    .line 235
    :cond_c
    iget-object v5, v1, LU1/A;->N:LK1/f;

    .line 236
    .line 237
    invoke-virtual {v5}, LK1/a;->o()Z

    .line 238
    .line 239
    .line 240
    move-result v5

    .line 241
    if-eqz v5, :cond_10

    .line 242
    .line 243
    iget-wide v5, v1, LU1/A;->J0:J

    .line 244
    .line 245
    iput-wide v5, v1, LU1/A;->K0:J

    .line 246
    .line 247
    iget v0, v1, LU1/A;->D0:I

    .line 248
    .line 249
    if-ne v0, v3, :cond_d

    .line 250
    .line 251
    iget-object v0, v1, LU1/A;->N:LK1/f;

    .line 252
    .line 253
    invoke-virtual {v0}, LK1/f;->l()V

    .line 254
    .line 255
    .line 256
    iput v11, v1, LU1/A;->D0:I

    .line 257
    .line 258
    :cond_d
    iput-boolean v11, v1, LU1/A;->L0:Z

    .line 259
    .line 260
    iget-boolean v0, v1, LU1/A;->G0:Z

    .line 261
    .line 262
    if-nez v0, :cond_e

    .line 263
    .line 264
    invoke-direct {v1}, LU1/A;->B1()V

    .line 265
    .line 266
    .line 267
    return v2

    .line 268
    :cond_e
    iget-boolean v0, v1, LU1/A;->q0:Z

    .line 269
    .line 270
    if-eqz v0, :cond_f

    .line 271
    .line 272
    goto :goto_2

    .line 273
    :cond_f
    iput-boolean v11, v1, LU1/A;->H0:Z

    .line 274
    .line 275
    iget v5, v1, LU1/A;->u0:I

    .line 276
    .line 277
    const-wide/16 v8, 0x0

    .line 278
    .line 279
    const/4 v10, 0x4

    .line 280
    const/4 v6, 0x0

    .line 281
    const/4 v7, 0x0

    .line 282
    invoke-interface/range {v4 .. v10}, LU1/q;->c(IIIJI)V

    .line 283
    .line 284
    .line 285
    invoke-direct {v1}, LU1/A;->M1()V

    .line 286
    .line 287
    .line 288
    :goto_2
    return v2

    .line 289
    :cond_10
    iget-boolean v5, v1, LU1/A;->G0:Z

    .line 290
    .line 291
    if-nez v5, :cond_12

    .line 292
    .line 293
    iget-object v5, v1, LU1/A;->N:LK1/f;

    .line 294
    .line 295
    invoke-virtual {v5}, LK1/a;->q()Z

    .line 296
    .line 297
    .line 298
    move-result v5

    .line 299
    if-nez v5, :cond_12

    .line 300
    .line 301
    iget-object v0, v1, LU1/A;->N:LK1/f;

    .line 302
    .line 303
    invoke-virtual {v0}, LK1/f;->l()V

    .line 304
    .line 305
    .line 306
    iget v0, v1, LU1/A;->D0:I

    .line 307
    .line 308
    if-ne v0, v3, :cond_11

    .line 309
    .line 310
    iput v11, v1, LU1/A;->D0:I

    .line 311
    .line 312
    :cond_11
    return v11

    .line 313
    :cond_12
    iget-object v3, v1, LU1/A;->N:LK1/f;

    .line 314
    .line 315
    invoke-virtual {v1, v3}, LU1/A;->U1(LK1/f;)Z

    .line 316
    .line 317
    .line 318
    move-result v3

    .line 319
    if-eqz v3, :cond_13

    .line 320
    .line 321
    return v11

    .line 322
    :cond_13
    iget-object v3, v1, LU1/A;->N:LK1/f;

    .line 323
    .line 324
    invoke-virtual {v3}, LK1/f;->A()Z

    .line 325
    .line 326
    .line 327
    move-result v3

    .line 328
    if-eqz v3, :cond_14

    .line 329
    .line 330
    iget-object v5, v1, LU1/A;->N:LK1/f;

    .line 331
    .line 332
    iget-object v5, v5, LK1/f;->s:LK1/c;

    .line 333
    .line 334
    invoke-virtual {v5, v0}, LK1/c;->b(I)V

    .line 335
    .line 336
    .line 337
    :cond_14
    iget-object v0, v1, LU1/A;->N:LK1/f;

    .line 338
    .line 339
    iget-wide v5, v0, LK1/f;->v:J

    .line 340
    .line 341
    iget-boolean v0, v1, LU1/A;->N0:Z

    .line 342
    .line 343
    if-eqz v0, :cond_16

    .line 344
    .line 345
    iget-object v0, v1, LU1/A;->R:Ljava/util/ArrayDeque;

    .line 346
    .line 347
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 348
    .line 349
    .line 350
    move-result v0

    .line 351
    if-nez v0, :cond_15

    .line 352
    .line 353
    iget-object v0, v1, LU1/A;->R:Ljava/util/ArrayDeque;

    .line 354
    .line 355
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->peekLast()Ljava/lang/Object;

    .line 356
    .line 357
    .line 358
    move-result-object v0

    .line 359
    check-cast v0, LU1/A$e;

    .line 360
    .line 361
    iget-object v0, v0, LU1/A$e;->d:LG1/L;

    .line 362
    .line 363
    iget-object v7, v1, LU1/A;->T:LD1/v;

    .line 364
    .line 365
    invoke-static {v7}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 366
    .line 367
    .line 368
    move-result-object v7

    .line 369
    check-cast v7, LD1/v;

    .line 370
    .line 371
    invoke-virtual {v0, v5, v6, v7}, LG1/L;->a(JLjava/lang/Object;)V

    .line 372
    .line 373
    .line 374
    goto :goto_3

    .line 375
    :cond_15
    iget-object v0, v1, LU1/A;->R0:LU1/A$e;

    .line 376
    .line 377
    iget-object v0, v0, LU1/A$e;->d:LG1/L;

    .line 378
    .line 379
    iget-object v7, v1, LU1/A;->T:LD1/v;

    .line 380
    .line 381
    invoke-static {v7}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 382
    .line 383
    .line 384
    move-result-object v7

    .line 385
    check-cast v7, LD1/v;

    .line 386
    .line 387
    invoke-virtual {v0, v5, v6, v7}, LG1/L;->a(JLjava/lang/Object;)V

    .line 388
    .line 389
    .line 390
    :goto_3
    iput-boolean v2, v1, LU1/A;->N0:Z

    .line 391
    .line 392
    :cond_16
    iget-wide v7, v1, LU1/A;->J0:J

    .line 393
    .line 394
    invoke-static {v7, v8, v5, v6}, Ljava/lang/Math;->max(JJ)J

    .line 395
    .line 396
    .line 397
    move-result-wide v7

    .line 398
    iput-wide v7, v1, LU1/A;->J0:J

    .line 399
    .line 400
    invoke-virtual {v1}, Landroidx/media3/exoplayer/h;->j()Z

    .line 401
    .line 402
    .line 403
    move-result v0

    .line 404
    if-nez v0, :cond_17

    .line 405
    .line 406
    iget-object v0, v1, LU1/A;->N:LK1/f;

    .line 407
    .line 408
    invoke-virtual {v0}, LK1/a;->r()Z

    .line 409
    .line 410
    .line 411
    move-result v0

    .line 412
    if-eqz v0, :cond_18

    .line 413
    .line 414
    :cond_17
    iget-wide v7, v1, LU1/A;->J0:J

    .line 415
    .line 416
    iput-wide v7, v1, LU1/A;->K0:J

    .line 417
    .line 418
    :cond_18
    iget-object v0, v1, LU1/A;->N:LK1/f;

    .line 419
    .line 420
    invoke-virtual {v0}, LK1/f;->z()V

    .line 421
    .line 422
    .line 423
    iget-object v0, v1, LU1/A;->N:LK1/f;

    .line 424
    .line 425
    invoke-virtual {v0}, LK1/a;->n()Z

    .line 426
    .line 427
    .line 428
    move-result v0

    .line 429
    if-eqz v0, :cond_19

    .line 430
    .line 431
    iget-object v0, v1, LU1/A;->N:LK1/f;

    .line 432
    .line 433
    invoke-virtual {v1, v0}, LU1/A;->d1(LK1/f;)V

    .line 434
    .line 435
    .line 436
    :cond_19
    iget-object v0, v1, LU1/A;->N:LK1/f;

    .line 437
    .line 438
    invoke-virtual {v1, v0}, LU1/A;->z1(LK1/f;)V

    .line 439
    .line 440
    .line 441
    iget-object v0, v1, LU1/A;->N:LK1/f;

    .line 442
    .line 443
    invoke-virtual {v1, v0}, LU1/A;->P0(LK1/f;)I

    .line 444
    .line 445
    .line 446
    move-result v18

    .line 447
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 448
    .line 449
    const/16 v7, 0x22

    .line 450
    .line 451
    if-lt v0, v7, :cond_1a

    .line 452
    .line 453
    and-int/lit8 v0, v18, 0x20

    .line 454
    .line 455
    if-nez v0, :cond_1b

    .line 456
    .line 457
    :cond_1a
    invoke-virtual {v1}, Landroidx/media3/exoplayer/h;->V()LL1/J;

    .line 458
    .line 459
    .line 460
    move-result-object v0

    .line 461
    iget-boolean v0, v0, LL1/J;->b:Z

    .line 462
    .line 463
    if-nez v0, :cond_1b

    .line 464
    .line 465
    iget-wide v7, v1, LU1/A;->X0:J

    .line 466
    .line 467
    iget-object v0, v1, LU1/A;->N:LK1/f;

    .line 468
    .line 469
    iget-wide v9, v0, LK1/f;->v:J

    .line 470
    .line 471
    invoke-static {v7, v8, v9, v10}, Ljava/lang/Math;->max(JJ)J

    .line 472
    .line 473
    .line 474
    move-result-wide v7

    .line 475
    iput-wide v7, v1, LU1/A;->X0:J

    .line 476
    .line 477
    :cond_1b
    if-eqz v3, :cond_1c

    .line 478
    .line 479
    invoke-static {v4}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 480
    .line 481
    .line 482
    move-result-object v0

    .line 483
    move-object v12, v0

    .line 484
    check-cast v12, LU1/q;

    .line 485
    .line 486
    iget v13, v1, LU1/A;->u0:I

    .line 487
    .line 488
    iget-object v0, v1, LU1/A;->N:LK1/f;

    .line 489
    .line 490
    iget-object v15, v0, LK1/f;->s:LK1/c;

    .line 491
    .line 492
    const/4 v14, 0x0

    .line 493
    move-wide/from16 v16, v5

    .line 494
    .line 495
    invoke-interface/range {v12 .. v18}, LU1/q;->b(IILK1/c;JI)V

    .line 496
    .line 497
    .line 498
    goto :goto_4

    .line 499
    :cond_1c
    move-wide/from16 v16, v5

    .line 500
    .line 501
    invoke-static {v4}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 502
    .line 503
    .line 504
    move-result-object v0

    .line 505
    move-object v12, v0

    .line 506
    check-cast v12, LU1/q;

    .line 507
    .line 508
    iget v13, v1, LU1/A;->u0:I

    .line 509
    .line 510
    iget-object v0, v1, LU1/A;->N:LK1/f;

    .line 511
    .line 512
    iget-object v0, v0, LK1/f;->t:Ljava/nio/ByteBuffer;

    .line 513
    .line 514
    invoke-static {v0}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 515
    .line 516
    .line 517
    move-result-object v0

    .line 518
    check-cast v0, Ljava/nio/ByteBuffer;

    .line 519
    .line 520
    invoke-virtual {v0}, Ljava/nio/Buffer;->limit()I

    .line 521
    .line 522
    .line 523
    move-result v15

    .line 524
    const/4 v14, 0x0

    .line 525
    invoke-interface/range {v12 .. v18}, LU1/q;->c(IIIJI)V

    .line 526
    .line 527
    .line 528
    :goto_4
    invoke-direct {v1}, LU1/A;->M1()V

    .line 529
    .line 530
    .line 531
    iput-boolean v11, v1, LU1/A;->G0:Z

    .line 532
    .line 533
    iput v2, v1, LU1/A;->D0:I

    .line 534
    .line 535
    iget-object v0, v1, LU1/A;->Q0:LL1/b;

    .line 536
    .line 537
    iget v2, v0, LL1/b;->c:I

    .line 538
    .line 539
    add-int/2addr v2, v11

    .line 540
    iput v2, v0, LL1/b;->c:I

    .line 541
    .line 542
    return v11

    .line 543
    :catch_0
    move-exception v0

    .line 544
    invoke-virtual {v1, v0}, LU1/A;->r1(Ljava/lang/Exception;)V

    .line 545
    .line 546
    .line 547
    invoke-direct {v1, v2}, LU1/A;->E1(I)Z

    .line 548
    .line 549
    .line 550
    invoke-direct {v1}, LU1/A;->K0()V

    .line 551
    .line 552
    .line 553
    return v11

    .line 554
    :cond_1d
    :goto_5
    return v2
.end method

.method private K0()V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, LU1/A;->c0:LU1/q;

    .line 2
    .line 3
    invoke-static {v0}, LG1/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LU1/q;

    .line 8
    .line 9
    invoke-interface {v0}, LU1/q;->flush()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, LU1/A;->J1()V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    invoke-virtual {p0}, LU1/A;->J1()V

    .line 18
    .line 19
    .line 20
    throw v0
.end method

.method private L1()V
    .locals 2

    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    iput-wide v0, p0, LU1/A;->J0:J

    .line 7
    .line 8
    iput-wide v0, p0, LU1/A;->K0:J

    .line 9
    .line 10
    iput-wide v0, p0, LU1/A;->S0:J

    .line 11
    .line 12
    return-void
.end method

.method private M0()Z
    .locals 2

    .line 1
    iget-object v0, p0, LU1/A;->c0:LU1/q;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    invoke-virtual {p0}, LU1/A;->Y1()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, LU1/A;->G1()V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    return v0

    .line 18
    :cond_1
    invoke-virtual {p0}, LU1/A;->V1()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    invoke-direct {p0}, LU1/A;->K0()V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_2
    invoke-direct {p0}, LU1/A;->A1()V

    .line 29
    .line 30
    .line 31
    :goto_0
    return v1
.end method

.method private M1()V
    .locals 2

    .line 1
    const/4 v0, -0x1

    .line 2
    iput v0, p0, LU1/A;->u0:I

    .line 3
    .line 4
    iget-object v0, p0, LU1/A;->N:LK1/f;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iput-object v1, v0, LK1/f;->t:Ljava/nio/ByteBuffer;

    .line 8
    .line 9
    return-void
.end method

.method private N0(Z)Ljava/util/List;
    .locals 3

    .line 1
    iget-object v0, p0, LU1/A;->T:LD1/v;

    .line 2
    .line 3
    invoke-static {v0}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LD1/v;

    .line 8
    .line 9
    iget-object v1, p0, LU1/A;->J:LU1/E;

    .line 10
    .line 11
    invoke-virtual {p0, v1, v0, p1}, LU1/A;->V0(LU1/E;LD1/v;Z)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    iget-object p1, p0, LU1/A;->J:LU1/E;

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-virtual {p0, p1, v0, v1}, LU1/A;->V0(LU1/E;LD1/v;Z)Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_0

    .line 35
    .line 36
    new-instance v1, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 39
    .line 40
    .line 41
    const-string v2, "Drm session requires secure decoder for "

    .line 42
    .line 43
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    iget-object v0, v0, LD1/v;->o:Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string v0, ", but no secure decoder available. Trying to proceed with "

    .line 52
    .line 53
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    const-string v0, "."

    .line 60
    .line 61
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    const-string v1, "MediaCodecRenderer"

    .line 69
    .line 70
    invoke-static {v1, v0}, LG1/v;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    :cond_0
    return-object p1

    .line 74
    :cond_1
    return-object v1
.end method

.method private N1()V
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    iput v0, p0, LU1/A;->v0:I

    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, LU1/A;->w0:Ljava/nio/ByteBuffer;

    .line 6
    .line 7
    return-void
.end method

.method private O1(LQ1/m;)V
    .locals 1

    .line 1
    iget-object v0, p0, LU1/A;->V:LQ1/m;

    .line 2
    .line 3
    invoke-static {v0, p1}, LQ1/m;->c(LQ1/m;LQ1/m;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LU1/A;->V:LQ1/m;

    .line 7
    .line 8
    return-void
.end method

.method private P1(LU1/A$e;)V
    .locals 4

    .line 1
    iput-object p1, p0, LU1/A;->R0:LU1/A$e;

    .line 2
    .line 3
    iget-wide v0, p1, LU1/A$e;->c:J

    .line 4
    .line 5
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    cmp-long p1, v0, v2

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    iput-boolean p1, p0, LU1/A;->T0:Z

    .line 16
    .line 17
    invoke-virtual {p0, v0, v1}, LU1/A;->w1(J)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method private S1(LQ1/m;)V
    .locals 1

    .line 1
    iget-object v0, p0, LU1/A;->W:LQ1/m;

    .line 2
    .line 3
    invoke-static {v0, p1}, LQ1/m;->c(LQ1/m;LQ1/m;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LU1/A;->W:LQ1/m;

    .line 7
    .line 8
    return-void
.end method

.method private T1(J)Z
    .locals 4

    .line 1
    iget-wide v0, p0, LU1/A;->Z:J

    .line 2
    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    cmp-long v0, v0, v2

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Landroidx/media3/exoplayer/h;->U()LG1/i;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, LG1/i;->e()J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    sub-long/2addr v0, p1

    .line 21
    iget-wide p1, p0, LU1/A;->Z:J

    .line 22
    .line 23
    cmp-long p1, v0, p1

    .line 24
    .line 25
    if-gez p1, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 p1, 0x0

    .line 29
    return p1

    .line 30
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 31
    return p1
.end method

.method protected static c2(LD1/v;)Z
    .locals 1

    .line 1
    iget p0, p0, LD1/v;->P:I

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x2

    .line 6
    if-ne p0, v0, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 12
    return p0
.end method

.method private e1()Z
    .locals 1

    .line 1
    iget v0, p0, LU1/A;->v0:I

    .line 2
    .line 3
    if-ltz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method private e2(LD1/v;)Z
    .locals 4

    .line 1
    iget-object v0, p0, LU1/A;->c0:LU1/q;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_5

    .line 5
    .line 6
    iget v0, p0, LU1/A;->F0:I

    .line 7
    .line 8
    const/4 v2, 0x3

    .line 9
    if-eq v0, v2, :cond_5

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/media3/exoplayer/h;->getState()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    iget v0, p0, LU1/A;->b0:F

    .line 19
    .line 20
    invoke-static {p1}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, LD1/v;

    .line 25
    .line 26
    invoke-virtual {p0}, Landroidx/media3/exoplayer/h;->a0()[LD1/v;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {p0, v0, p1, v2}, LU1/A;->T0(FLD1/v;[LD1/v;)F

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    iget v0, p0, LU1/A;->g0:F

    .line 35
    .line 36
    cmpl-float v2, v0, p1

    .line 37
    .line 38
    if-nez v2, :cond_1

    .line 39
    .line 40
    return v1

    .line 41
    :cond_1
    const/high16 v2, -0x40800000    # -1.0f

    .line 42
    .line 43
    cmpl-float v3, p1, v2

    .line 44
    .line 45
    if-nez v3, :cond_2

    .line 46
    .line 47
    invoke-direct {p0}, LU1/A;->E0()V

    .line 48
    .line 49
    .line 50
    const/4 p1, 0x0

    .line 51
    return p1

    .line 52
    :cond_2
    cmpl-float v0, v0, v2

    .line 53
    .line 54
    if-nez v0, :cond_4

    .line 55
    .line 56
    iget v0, p0, LU1/A;->L:F

    .line 57
    .line 58
    cmpl-float v0, p1, v0

    .line 59
    .line 60
    if-lez v0, :cond_3

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_3
    return v1

    .line 64
    :cond_4
    :goto_0
    new-instance v0, Landroid/os/Bundle;

    .line 65
    .line 66
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 67
    .line 68
    .line 69
    const-string v2, "operating-rate"

    .line 70
    .line 71
    invoke-virtual {v0, v2, p1}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    .line 72
    .line 73
    .line 74
    iget-object v2, p0, LU1/A;->c0:LU1/q;

    .line 75
    .line 76
    invoke-static {v2}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    check-cast v2, LU1/q;

    .line 81
    .line 82
    invoke-interface {v2, v0}, LU1/q;->d(Landroid/os/Bundle;)V

    .line 83
    .line 84
    .line 85
    iput p1, p0, LU1/A;->g0:F

    .line 86
    .line 87
    :cond_5
    :goto_1
    return v1
.end method

.method private f2()V
    .locals 3

    .line 1
    iget-object v0, p0, LU1/A;->W:LQ1/m;

    .line 2
    .line 3
    invoke-static {v0}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LQ1/m;

    .line 8
    .line 9
    invoke-interface {v0}, LQ1/m;->g()LK1/b;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    instance-of v1, v0, LQ1/B;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    :try_start_0
    iget-object v1, p0, LU1/A;->Y:Landroid/media/MediaCrypto;

    .line 18
    .line 19
    invoke-static {v1}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Landroid/media/MediaCrypto;

    .line 24
    .line 25
    check-cast v0, LQ1/B;

    .line 26
    .line 27
    iget-object v0, v0, LQ1/B;->b:[B

    .line 28
    .line 29
    invoke-virtual {v1, v0}, Landroid/media/MediaCrypto;->setMediaDrmSession([B)V
    :try_end_0
    .catch Landroid/media/MediaCryptoException; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :catch_0
    move-exception v0

    .line 34
    iget-object v1, p0, LU1/A;->T:LD1/v;

    .line 35
    .line 36
    const/16 v2, 0x1776

    .line 37
    .line 38
    invoke-virtual {p0, v0, v1, v2}, Landroidx/media3/exoplayer/h;->S(Ljava/lang/Throwable;LD1/v;I)Landroidx/media3/exoplayer/s;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    throw v0

    .line 43
    :cond_0
    :goto_0
    iget-object v0, p0, LU1/A;->W:LQ1/m;

    .line 44
    .line 45
    invoke-direct {p0, v0}, LU1/A;->O1(LQ1/m;)V

    .line 46
    .line 47
    .line 48
    const/4 v0, 0x0

    .line 49
    iput v0, p0, LU1/A;->E0:I

    .line 50
    .line 51
    iput v0, p0, LU1/A;->F0:I

    .line 52
    .line 53
    return-void
.end method

.method private g1()Z
    .locals 6

    .line 1
    iget-object v0, p0, LU1/A;->P:LU1/i;

    .line 2
    .line 3
    invoke-virtual {v0}, LU1/i;->I()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return v1

    .line 11
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/h;->Y()J

    .line 12
    .line 13
    .line 14
    move-result-wide v2

    .line 15
    iget-object v0, p0, LU1/A;->P:LU1/i;

    .line 16
    .line 17
    invoke-virtual {v0}, LU1/i;->G()J

    .line 18
    .line 19
    .line 20
    move-result-wide v4

    .line 21
    invoke-direct {p0, v2, v3, v4, v5}, LU1/A;->m1(JJ)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    iget-object v4, p0, LU1/A;->O:LK1/f;

    .line 26
    .line 27
    iget-wide v4, v4, LK1/f;->v:J

    .line 28
    .line 29
    invoke-direct {p0, v2, v3, v4, v5}, LU1/A;->m1(JJ)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-ne v0, v2, :cond_1

    .line 34
    .line 35
    return v1

    .line 36
    :cond_1
    const/4 v0, 0x0

    .line 37
    return v0
.end method

.method private h1(LD1/v;)V
    .locals 2

    .line 1
    invoke-direct {p0}, LU1/A;->C0()V

    .line 2
    .line 3
    .line 4
    iget-object p1, p1, LD1/v;->o:Ljava/lang/String;

    .line 5
    .line 6
    const-string v0, "audio/mp4a-latm"

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x1

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    const-string v0, "audio/mpeg"

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    const-string v0, "audio/opus"

    .line 24
    .line 25
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-nez p1, :cond_0

    .line 30
    .line 31
    iget-object p1, p0, LU1/A;->P:LU1/i;

    .line 32
    .line 33
    invoke-virtual {p1, v1}, LU1/i;->J(I)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iget-object p1, p0, LU1/A;->P:LU1/i;

    .line 38
    .line 39
    const/16 v0, 0x20

    .line 40
    .line 41
    invoke-virtual {p1, v0}, LU1/i;->J(I)V

    .line 42
    .line 43
    .line 44
    :goto_0
    iput-boolean v1, p0, LU1/A;->z0:Z

    .line 45
    .line 46
    return-void
.end method

.method private i1(LU1/t;Landroid/media/MediaCrypto;)V
    .locals 12

    .line 1
    iput-object p1, p0, LU1/A;->j0:LU1/t;

    .line 2
    .line 3
    iget-object v0, p0, LU1/A;->T:LD1/v;

    .line 4
    .line 5
    invoke-static {v0}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, LD1/v;

    .line 10
    .line 11
    iget-object v2, p1, LU1/t;->a:Ljava/lang/String;

    .line 12
    .line 13
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 14
    .line 15
    iget v3, p0, LU1/A;->b0:F

    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/media3/exoplayer/h;->a0()[LD1/v;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    invoke-virtual {p0, v3, v0, v4}, LU1/A;->T0(FLD1/v;[LD1/v;)F

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    iget v4, p0, LU1/A;->L:F

    .line 26
    .line 27
    cmpg-float v4, v3, v4

    .line 28
    .line 29
    if-gtz v4, :cond_0

    .line 30
    .line 31
    const/high16 v3, -0x40800000    # -1.0f

    .line 32
    .line 33
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/h;->U()LG1/i;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    invoke-interface {v4}, LG1/i;->e()J

    .line 38
    .line 39
    .line 40
    move-result-wide v4

    .line 41
    invoke-virtual {p0, p1, v0, p2, v3}, LU1/A;->Y0(LU1/t;LD1/v;Landroid/media/MediaCrypto;F)LU1/q$a;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    const/16 v6, 0x1f

    .line 46
    .line 47
    if-lt v1, v6, :cond_1

    .line 48
    .line 49
    invoke-virtual {p0}, Landroidx/media3/exoplayer/h;->Z()LM1/K1;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-static {p2, v1}, LU1/A$b;->a(LU1/q$a;LM1/K1;)V

    .line 54
    .line 55
    .line 56
    :cond_1
    :try_start_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 57
    .line 58
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 59
    .line 60
    .line 61
    const-string v6, "createCodec:"

    .line 62
    .line 63
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-static {v1}, LG1/N;->a(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    iget-object v1, p0, LU1/A;->I:LU1/q$b;

    .line 77
    .line 78
    invoke-interface {v1, p2}, LU1/q$b;->b(LU1/q$a;)LU1/q;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    iput-object v1, p0, LU1/A;->c0:LU1/q;

    .line 83
    .line 84
    new-instance v6, LU1/A$d;

    .line 85
    .line 86
    const/4 v7, 0x0

    .line 87
    invoke-direct {v6, p0, v7}, LU1/A$d;-><init>(LU1/A;LU1/A$a;)V

    .line 88
    .line 89
    .line 90
    invoke-interface {v1, v6}, LU1/q;->h(LU1/q$c;)Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    iput-boolean v1, p0, LU1/A;->s0:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 95
    .line 96
    invoke-static {}, LG1/N;->b()V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p0}, Landroidx/media3/exoplayer/h;->U()LG1/i;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-interface {v1}, LG1/i;->e()J

    .line 104
    .line 105
    .line 106
    move-result-wide v6

    .line 107
    invoke-virtual {p1, v0}, LU1/t;->p(LD1/v;)Z

    .line 108
    .line 109
    .line 110
    move-result v1

    .line 111
    if-nez v1, :cond_2

    .line 112
    .line 113
    invoke-static {v0}, LD1/v;->l(LD1/v;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    filled-new-array {v1, v2}, [Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    const-string v8, "Format exceeds selected codec\'s capabilities [%s, %s]"

    .line 122
    .line 123
    invoke-static {v8, v1}, LG1/Y;->J(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    const-string v8, "MediaCodecRenderer"

    .line 128
    .line 129
    invoke-static {v8, v1}, LG1/v;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    :cond_2
    iput v3, p0, LU1/A;->g0:F

    .line 133
    .line 134
    iput-object v0, p0, LU1/A;->d0:LD1/v;

    .line 135
    .line 136
    invoke-direct {p0, v2}, LU1/A;->w0(Ljava/lang/String;)I

    .line 137
    .line 138
    .line 139
    move-result v0

    .line 140
    iput v0, p0, LU1/A;->k0:I

    .line 141
    .line 142
    invoke-static {v2}, LU1/A;->A0(Ljava/lang/String;)Z

    .line 143
    .line 144
    .line 145
    move-result v0

    .line 146
    iput-boolean v0, p0, LU1/A;->l0:Z

    .line 147
    .line 148
    invoke-static {v2}, LU1/A;->x0(Ljava/lang/String;)Z

    .line 149
    .line 150
    .line 151
    move-result v0

    .line 152
    iput-boolean v0, p0, LU1/A;->m0:Z

    .line 153
    .line 154
    invoke-static {v2}, LU1/A;->y0(Ljava/lang/String;)Z

    .line 155
    .line 156
    .line 157
    move-result v0

    .line 158
    iput-boolean v0, p0, LU1/A;->n0:Z

    .line 159
    .line 160
    invoke-static {p1}, LU1/A;->z0(LU1/t;)Z

    .line 161
    .line 162
    .line 163
    move-result p1

    .line 164
    const/4 v0, 0x0

    .line 165
    const/4 v1, 0x1

    .line 166
    if-nez p1, :cond_4

    .line 167
    .line 168
    invoke-virtual {p0}, LU1/A;->S0()Z

    .line 169
    .line 170
    .line 171
    move-result p1

    .line 172
    if-eqz p1, :cond_3

    .line 173
    .line 174
    goto :goto_0

    .line 175
    :cond_3
    move p1, v0

    .line 176
    goto :goto_1

    .line 177
    :cond_4
    :goto_0
    move p1, v1

    .line 178
    :goto_1
    iput-boolean p1, p0, LU1/A;->q0:Z

    .line 179
    .line 180
    iget-object p1, p0, LU1/A;->c0:LU1/q;

    .line 181
    .line 182
    invoke-static {p1}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    check-cast p1, LU1/q;

    .line 187
    .line 188
    invoke-interface {p1}, LU1/q;->k()Z

    .line 189
    .line 190
    .line 191
    move-result p1

    .line 192
    if-eqz p1, :cond_6

    .line 193
    .line 194
    iput-boolean v1, p0, LU1/A;->C0:Z

    .line 195
    .line 196
    iput v1, p0, LU1/A;->D0:I

    .line 197
    .line 198
    iget p1, p0, LU1/A;->k0:I

    .line 199
    .line 200
    if-eqz p1, :cond_5

    .line 201
    .line 202
    move v0, v1

    .line 203
    :cond_5
    iput-boolean v0, p0, LU1/A;->o0:Z

    .line 204
    .line 205
    :cond_6
    invoke-virtual {p0}, Landroidx/media3/exoplayer/h;->getState()I

    .line 206
    .line 207
    .line 208
    move-result p1

    .line 209
    const/4 v0, 0x2

    .line 210
    if-ne p1, v0, :cond_7

    .line 211
    .line 212
    invoke-virtual {p0}, Landroidx/media3/exoplayer/h;->U()LG1/i;

    .line 213
    .line 214
    .line 215
    move-result-object p1

    .line 216
    invoke-interface {p1}, LG1/i;->e()J

    .line 217
    .line 218
    .line 219
    move-result-wide v8

    .line 220
    const-wide/16 v10, 0x3e8

    .line 221
    .line 222
    add-long/2addr v8, v10

    .line 223
    iput-wide v8, p0, LU1/A;->t0:J

    .line 224
    .line 225
    :cond_7
    iget-object p1, p0, LU1/A;->Q0:LL1/b;

    .line 226
    .line 227
    iget v0, p1, LL1/b;->a:I

    .line 228
    .line 229
    add-int/2addr v0, v1

    .line 230
    iput v0, p1, LL1/b;->a:I

    .line 231
    .line 232
    sub-long v0, v6, v4

    .line 233
    .line 234
    move-object v3, p2

    .line 235
    move-wide v4, v6

    .line 236
    move-wide v6, v0

    .line 237
    move-object v1, p0

    .line 238
    invoke-virtual/range {v1 .. v7}, LU1/A;->s1(Ljava/lang/String;LU1/q$a;JJ)V

    .line 239
    .line 240
    .line 241
    return-void

    .line 242
    :catchall_0
    move-exception v0

    .line 243
    move-object p1, v0

    .line 244
    invoke-static {}, LG1/N;->b()V

    .line 245
    .line 246
    .line 247
    throw p1
.end method

.method private j1()Z
    .locals 6

    .line 1
    iget-object v0, p0, LU1/A;->Y:Landroid/media/MediaCrypto;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    move v0, v2

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v0, v1

    .line 10
    :goto_0
    invoke-static {v0}, LG1/a;->g(Z)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, LU1/A;->V:LQ1/m;

    .line 14
    .line 15
    invoke-interface {v0}, LQ1/m;->g()LK1/b;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    sget-boolean v4, LQ1/B;->d:Z

    .line 20
    .line 21
    if-eqz v4, :cond_2

    .line 22
    .line 23
    instance-of v4, v3, LQ1/B;

    .line 24
    .line 25
    if-eqz v4, :cond_2

    .line 26
    .line 27
    invoke-interface {v0}, LQ1/m;->getState()I

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    if-eq v4, v2, :cond_1

    .line 32
    .line 33
    const/4 v5, 0x4

    .line 34
    if-eq v4, v5, :cond_2

    .line 35
    .line 36
    return v1

    .line 37
    :cond_1
    invoke-interface {v0}, LQ1/m;->f()LQ1/m$a;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-static {v0}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    check-cast v0, LQ1/m$a;

    .line 46
    .line 47
    iget-object v1, p0, LU1/A;->T:LD1/v;

    .line 48
    .line 49
    iget v2, v0, LQ1/m$a;->q:I

    .line 50
    .line 51
    invoke-virtual {p0, v0, v1, v2}, Landroidx/media3/exoplayer/h;->S(Ljava/lang/Throwable;LD1/v;I)Landroidx/media3/exoplayer/s;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    throw v0

    .line 56
    :cond_2
    if-nez v3, :cond_4

    .line 57
    .line 58
    invoke-interface {v0}, LQ1/m;->f()LQ1/m$a;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    if-eqz v0, :cond_3

    .line 63
    .line 64
    return v2

    .line 65
    :cond_3
    return v1

    .line 66
    :cond_4
    instance-of v0, v3, LQ1/B;

    .line 67
    .line 68
    if-eqz v0, :cond_5

    .line 69
    .line 70
    check-cast v3, LQ1/B;

    .line 71
    .line 72
    :try_start_0
    new-instance v0, Landroid/media/MediaCrypto;

    .line 73
    .line 74
    iget-object v1, v3, LQ1/B;->a:Ljava/util/UUID;

    .line 75
    .line 76
    iget-object v3, v3, LQ1/B;->b:[B

    .line 77
    .line 78
    invoke-direct {v0, v1, v3}, Landroid/media/MediaCrypto;-><init>(Ljava/util/UUID;[B)V

    .line 79
    .line 80
    .line 81
    iput-object v0, p0, LU1/A;->Y:Landroid/media/MediaCrypto;
    :try_end_0
    .catch Landroid/media/MediaCryptoException; {:try_start_0 .. :try_end_0} :catch_0

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :catch_0
    move-exception v0

    .line 85
    iget-object v1, p0, LU1/A;->T:LD1/v;

    .line 86
    .line 87
    const/16 v2, 0x1776

    .line 88
    .line 89
    invoke-virtual {p0, v0, v1, v2}, Landroidx/media3/exoplayer/h;->S(Ljava/lang/Throwable;LD1/v;I)Landroidx/media3/exoplayer/s;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    throw v0

    .line 94
    :cond_5
    :goto_1
    return v2
.end method

.method private m1(JJ)Z
    .locals 2

    .line 1
    cmp-long v0, p3, p1

    .line 2
    .line 3
    if-gez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, LU1/A;->U:LD1/v;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, v0, LD1/v;->o:Ljava/lang/String;

    .line 10
    .line 11
    const-string v1, "audio/opus"

    .line 12
    .line 13
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-static {p1, p2, p3, p4}, Lh2/H;->g(JJ)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-nez p1, :cond_1

    .line 24
    .line 25
    :cond_0
    const/4 p1, 0x1

    .line 26
    return p1

    .line 27
    :cond_1
    const/4 p1, 0x0

    .line 28
    return p1
.end method

.method private static n1(Ljava/lang/IllegalStateException;)Z
    .locals 3

    .line 1
    instance-of v0, p0, Landroid/media/MediaCodec$CodecException;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    array-length v0, p0

    .line 12
    const/4 v2, 0x0

    .line 13
    if-lez v0, :cond_1

    .line 14
    .line 15
    aget-object p0, p0, v2

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const-string v0, "android.media.MediaCodec"

    .line 22
    .line 23
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-eqz p0, :cond_1

    .line 28
    .line 29
    return v1

    .line 30
    :cond_1
    return v2
.end method

.method private p1(Landroid/media/MediaCrypto;Z)V
    .locals 7

    .line 1
    iget-object v0, p0, LU1/A;->T:LD1/v;

    .line 2
    .line 3
    invoke-static {v0}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LD1/v;

    .line 8
    .line 9
    iget-object v1, p0, LU1/A;->h0:Ljava/util/ArrayDeque;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-nez v1, :cond_2

    .line 13
    .line 14
    :try_start_0
    invoke-direct {p0, p2}, LU1/A;->N0(Z)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    new-instance v3, Ljava/util/ArrayDeque;

    .line 19
    .line 20
    invoke-direct {v3}, Ljava/util/ArrayDeque;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v3, p0, LU1/A;->h0:Ljava/util/ArrayDeque;

    .line 24
    .line 25
    iget-boolean v4, p0, LU1/A;->K:Z

    .line 26
    .line 27
    if-eqz v4, :cond_0

    .line 28
    .line 29
    invoke-virtual {v3, v1}, Ljava/util/ArrayDeque;->addAll(Ljava/util/Collection;)Z

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :catch_0
    move-exception p1

    .line 34
    goto :goto_1

    .line 35
    :cond_0
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-nez v3, :cond_1

    .line 40
    .line 41
    iget-object v3, p0, LU1/A;->h0:Ljava/util/ArrayDeque;

    .line 42
    .line 43
    const/4 v4, 0x0

    .line 44
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    check-cast v1, LU1/t;

    .line 49
    .line 50
    invoke-virtual {v3, v1}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    :cond_1
    :goto_0
    iput-object v2, p0, LU1/A;->i0:LU1/A$c;
    :try_end_0
    .catch LU1/N$c; {:try_start_0 .. :try_end_0} :catch_0

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :goto_1
    new-instance v1, LU1/A$c;

    .line 57
    .line 58
    const v2, -0xc34e

    .line 59
    .line 60
    .line 61
    invoke-direct {v1, v0, p1, p2, v2}, LU1/A$c;-><init>(LD1/v;Ljava/lang/Throwable;ZI)V

    .line 62
    .line 63
    .line 64
    throw v1

    .line 65
    :cond_2
    :goto_2
    iget-object v1, p0, LU1/A;->h0:Ljava/util/ArrayDeque;

    .line 66
    .line 67
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-nez v1, :cond_8

    .line 72
    .line 73
    iget-object v1, p0, LU1/A;->h0:Ljava/util/ArrayDeque;

    .line 74
    .line 75
    invoke-static {v1}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    check-cast v1, Ljava/util/ArrayDeque;

    .line 80
    .line 81
    :goto_3
    iget-object v3, p0, LU1/A;->c0:LU1/q;

    .line 82
    .line 83
    if-nez v3, :cond_7

    .line 84
    .line 85
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->peekFirst()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    check-cast v3, LU1/t;

    .line 90
    .line 91
    invoke-static {v3}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    check-cast v3, LU1/t;

    .line 96
    .line 97
    invoke-virtual {p0, v0}, LU1/A;->q1(LD1/v;)Z

    .line 98
    .line 99
    .line 100
    move-result v4

    .line 101
    if-nez v4, :cond_3

    .line 102
    .line 103
    goto :goto_4

    .line 104
    :cond_3
    invoke-virtual {p0, v3}, LU1/A;->W1(LU1/t;)Z

    .line 105
    .line 106
    .line 107
    move-result v4

    .line 108
    if-nez v4, :cond_4

    .line 109
    .line 110
    :goto_4
    return-void

    .line 111
    :cond_4
    :try_start_1
    invoke-direct {p0, v3, p1}, LU1/A;->i1(LU1/t;Landroid/media/MediaCrypto;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 112
    .line 113
    .line 114
    goto :goto_3

    .line 115
    :catch_1
    move-exception v4

    .line 116
    new-instance v5, Ljava/lang/StringBuilder;

    .line 117
    .line 118
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 119
    .line 120
    .line 121
    const-string v6, "Failed to initialize decoder: "

    .line 122
    .line 123
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v5

    .line 133
    const-string v6, "MediaCodecRenderer"

    .line 134
    .line 135
    invoke-static {v6, v5, v4}, LG1/v;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->removeFirst()Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    new-instance v5, LU1/A$c;

    .line 142
    .line 143
    invoke-direct {v5, v0, v4, p2, v3}, LU1/A$c;-><init>(LD1/v;Ljava/lang/Throwable;ZLU1/t;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p0, v5}, LU1/A;->r1(Ljava/lang/Exception;)V

    .line 147
    .line 148
    .line 149
    iget-object v3, p0, LU1/A;->i0:LU1/A$c;

    .line 150
    .line 151
    if-nez v3, :cond_5

    .line 152
    .line 153
    iput-object v5, p0, LU1/A;->i0:LU1/A$c;

    .line 154
    .line 155
    goto :goto_5

    .line 156
    :cond_5
    iget-object v3, p0, LU1/A;->i0:LU1/A$c;

    .line 157
    .line 158
    invoke-static {v3, v5}, LU1/A$c;->a(LU1/A$c;LU1/A$c;)LU1/A$c;

    .line 159
    .line 160
    .line 161
    move-result-object v3

    .line 162
    iput-object v3, p0, LU1/A;->i0:LU1/A$c;

    .line 163
    .line 164
    :goto_5
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 165
    .line 166
    .line 167
    move-result v3

    .line 168
    if-nez v3, :cond_6

    .line 169
    .line 170
    goto :goto_3

    .line 171
    :cond_6
    iget-object p1, p0, LU1/A;->i0:LU1/A$c;

    .line 172
    .line 173
    throw p1

    .line 174
    :cond_7
    iput-object v2, p0, LU1/A;->h0:Ljava/util/ArrayDeque;

    .line 175
    .line 176
    return-void

    .line 177
    :cond_8
    new-instance p1, LU1/A$c;

    .line 178
    .line 179
    const v1, -0xc34f

    .line 180
    .line 181
    .line 182
    invoke-direct {p1, v0, v2, p2, v1}, LU1/A$c;-><init>(LD1/v;Ljava/lang/Throwable;ZI)V

    .line 183
    .line 184
    .line 185
    throw p1
.end method

.method static synthetic s0(LU1/A;)Landroidx/media3/exoplayer/N0$a;
    .locals 0

    .line 1
    iget-object p0, p0, LU1/A;->X:Landroidx/media3/exoplayer/N0$a;

    .line 2
    .line 3
    return-object p0
.end method

.method private t0()V
    .locals 8

    .line 1
    iget-boolean v0, p0, LU1/A;->L0:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    xor-int/2addr v0, v1

    .line 5
    invoke-static {v0}, LG1/a;->g(Z)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/media3/exoplayer/h;->W()LL1/F;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v2, p0, LU1/A;->O:LK1/f;

    .line 13
    .line 14
    invoke-virtual {v2}, LK1/f;->l()V

    .line 15
    .line 16
    .line 17
    :cond_0
    iget-object v2, p0, LU1/A;->O:LK1/f;

    .line 18
    .line 19
    invoke-virtual {v2}, LK1/f;->l()V

    .line 20
    .line 21
    .line 22
    iget-object v2, p0, LU1/A;->O:LK1/f;

    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    invoke-virtual {p0, v0, v2, v3}, Landroidx/media3/exoplayer/h;->p0(LL1/F;LK1/f;I)I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    const/4 v4, -0x5

    .line 30
    if-eq v2, v4, :cond_c

    .line 31
    .line 32
    const/4 v4, -0x4

    .line 33
    if-eq v2, v4, :cond_3

    .line 34
    .line 35
    const/4 v0, -0x3

    .line 36
    if-ne v2, v0, :cond_2

    .line 37
    .line 38
    invoke-virtual {p0}, Landroidx/media3/exoplayer/h;->j()Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    iget-wide v0, p0, LU1/A;->J0:J

    .line 45
    .line 46
    iput-wide v0, p0, LU1/A;->K0:J

    .line 47
    .line 48
    :cond_1
    return-void

    .line 49
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 52
    .line 53
    .line 54
    throw v0

    .line 55
    :cond_3
    iget-object v2, p0, LU1/A;->O:LK1/f;

    .line 56
    .line 57
    invoke-virtual {v2}, LK1/a;->o()Z

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    if-eqz v2, :cond_4

    .line 62
    .line 63
    iput-boolean v1, p0, LU1/A;->L0:Z

    .line 64
    .line 65
    iget-wide v0, p0, LU1/A;->J0:J

    .line 66
    .line 67
    iput-wide v0, p0, LU1/A;->K0:J

    .line 68
    .line 69
    return-void

    .line 70
    :cond_4
    iget-wide v4, p0, LU1/A;->J0:J

    .line 71
    .line 72
    iget-object v2, p0, LU1/A;->O:LK1/f;

    .line 73
    .line 74
    iget-wide v6, v2, LK1/f;->v:J

    .line 75
    .line 76
    invoke-static {v4, v5, v6, v7}, Ljava/lang/Math;->max(JJ)J

    .line 77
    .line 78
    .line 79
    move-result-wide v4

    .line 80
    iput-wide v4, p0, LU1/A;->J0:J

    .line 81
    .line 82
    invoke-virtual {p0}, Landroidx/media3/exoplayer/h;->j()Z

    .line 83
    .line 84
    .line 85
    move-result v2

    .line 86
    if-nez v2, :cond_5

    .line 87
    .line 88
    iget-object v2, p0, LU1/A;->N:LK1/f;

    .line 89
    .line 90
    invoke-virtual {v2}, LK1/a;->r()Z

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    if-eqz v2, :cond_6

    .line 95
    .line 96
    :cond_5
    iget-wide v4, p0, LU1/A;->J0:J

    .line 97
    .line 98
    iput-wide v4, p0, LU1/A;->K0:J

    .line 99
    .line 100
    :cond_6
    iget-boolean v2, p0, LU1/A;->N0:Z

    .line 101
    .line 102
    const-string v4, "audio/opus"

    .line 103
    .line 104
    if-eqz v2, :cond_8

    .line 105
    .line 106
    iget-object v2, p0, LU1/A;->T:LD1/v;

    .line 107
    .line 108
    invoke-static {v2}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    check-cast v2, LD1/v;

    .line 113
    .line 114
    iput-object v2, p0, LU1/A;->U:LD1/v;

    .line 115
    .line 116
    iget-object v2, v2, LD1/v;->o:Ljava/lang/String;

    .line 117
    .line 118
    invoke-static {v2, v4}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v2

    .line 122
    if-eqz v2, :cond_7

    .line 123
    .line 124
    iget-object v2, p0, LU1/A;->U:LD1/v;

    .line 125
    .line 126
    iget-object v2, v2, LD1/v;->r:Ljava/util/List;

    .line 127
    .line 128
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 129
    .line 130
    .line 131
    move-result v2

    .line 132
    if-nez v2, :cond_7

    .line 133
    .line 134
    iget-object v2, p0, LU1/A;->U:LD1/v;

    .line 135
    .line 136
    iget-object v2, v2, LD1/v;->r:Ljava/util/List;

    .line 137
    .line 138
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    check-cast v2, [B

    .line 143
    .line 144
    invoke-static {v2}, Lh2/H;->f([B)I

    .line 145
    .line 146
    .line 147
    move-result v2

    .line 148
    iget-object v5, p0, LU1/A;->U:LD1/v;

    .line 149
    .line 150
    invoke-virtual {v5}, LD1/v;->b()LD1/v$b;

    .line 151
    .line 152
    .line 153
    move-result-object v5

    .line 154
    invoke-virtual {v5, v2}, LD1/v$b;->d0(I)LD1/v$b;

    .line 155
    .line 156
    .line 157
    move-result-object v2

    .line 158
    invoke-virtual {v2}, LD1/v$b;->P()LD1/v;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    iput-object v2, p0, LU1/A;->U:LD1/v;

    .line 163
    .line 164
    :cond_7
    iget-object v2, p0, LU1/A;->U:LD1/v;

    .line 165
    .line 166
    const/4 v5, 0x0

    .line 167
    invoke-virtual {p0, v2, v5}, LU1/A;->v1(LD1/v;Landroid/media/MediaFormat;)V

    .line 168
    .line 169
    .line 170
    iput-boolean v3, p0, LU1/A;->N0:Z

    .line 171
    .line 172
    :cond_8
    iget-object v2, p0, LU1/A;->O:LK1/f;

    .line 173
    .line 174
    invoke-virtual {v2}, LK1/f;->z()V

    .line 175
    .line 176
    .line 177
    iget-object v2, p0, LU1/A;->U:LD1/v;

    .line 178
    .line 179
    if-eqz v2, :cond_a

    .line 180
    .line 181
    iget-object v2, v2, LD1/v;->o:Ljava/lang/String;

    .line 182
    .line 183
    invoke-static {v2, v4}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result v2

    .line 187
    if-eqz v2, :cond_a

    .line 188
    .line 189
    iget-object v2, p0, LU1/A;->O:LK1/f;

    .line 190
    .line 191
    invoke-virtual {v2}, LK1/a;->n()Z

    .line 192
    .line 193
    .line 194
    move-result v2

    .line 195
    if-eqz v2, :cond_9

    .line 196
    .line 197
    iget-object v2, p0, LU1/A;->O:LK1/f;

    .line 198
    .line 199
    iget-object v3, p0, LU1/A;->U:LD1/v;

    .line 200
    .line 201
    iput-object v3, v2, LK1/f;->r:LD1/v;

    .line 202
    .line 203
    invoke-virtual {p0, v2}, LU1/A;->d1(LK1/f;)V

    .line 204
    .line 205
    .line 206
    :cond_9
    invoke-virtual {p0}, Landroidx/media3/exoplayer/h;->Y()J

    .line 207
    .line 208
    .line 209
    move-result-wide v2

    .line 210
    iget-object v4, p0, LU1/A;->O:LK1/f;

    .line 211
    .line 212
    iget-wide v4, v4, LK1/f;->v:J

    .line 213
    .line 214
    invoke-static {v2, v3, v4, v5}, Lh2/H;->g(JJ)Z

    .line 215
    .line 216
    .line 217
    move-result v2

    .line 218
    if-eqz v2, :cond_a

    .line 219
    .line 220
    iget-object v2, p0, LU1/A;->S:LN1/b0;

    .line 221
    .line 222
    iget-object v3, p0, LU1/A;->O:LK1/f;

    .line 223
    .line 224
    iget-object v4, p0, LU1/A;->U:LD1/v;

    .line 225
    .line 226
    iget-object v4, v4, LD1/v;->r:Ljava/util/List;

    .line 227
    .line 228
    invoke-virtual {v2, v3, v4}, LN1/b0;->a(LK1/f;Ljava/util/List;)V

    .line 229
    .line 230
    .line 231
    :cond_a
    invoke-direct {p0}, LU1/A;->g1()Z

    .line 232
    .line 233
    .line 234
    move-result v2

    .line 235
    if-eqz v2, :cond_b

    .line 236
    .line 237
    iget-object v2, p0, LU1/A;->P:LU1/i;

    .line 238
    .line 239
    iget-object v3, p0, LU1/A;->O:LK1/f;

    .line 240
    .line 241
    invoke-virtual {v2, v3}, LU1/i;->D(LK1/f;)Z

    .line 242
    .line 243
    .line 244
    move-result v2

    .line 245
    if-nez v2, :cond_0

    .line 246
    .line 247
    :cond_b
    iput-boolean v1, p0, LU1/A;->A0:Z

    .line 248
    .line 249
    return-void

    .line 250
    :cond_c
    invoke-virtual {p0, v0}, LU1/A;->u1(LL1/F;)LL1/c;

    .line 251
    .line 252
    .line 253
    return-void
.end method

.method private u0(JJ)Z
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-boolean v1, v0, LU1/A;->M0:Z

    .line 4
    .line 5
    const/4 v15, 0x1

    .line 6
    xor-int/2addr v1, v15

    .line 7
    invoke-static {v1}, LG1/a;->g(Z)V

    .line 8
    .line 9
    .line 10
    iget-object v1, v0, LU1/A;->P:LU1/i;

    .line 11
    .line 12
    invoke-virtual {v1}, LU1/i;->I()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const/4 v2, 0x0

    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    iget-object v1, v0, LU1/A;->P:LU1/i;

    .line 20
    .line 21
    iget-object v6, v1, LK1/f;->t:Ljava/nio/ByteBuffer;

    .line 22
    .line 23
    iget v7, v0, LU1/A;->v0:I

    .line 24
    .line 25
    invoke-virtual {v1}, LU1/i;->H()I

    .line 26
    .line 27
    .line 28
    move-result v9

    .line 29
    iget-object v1, v0, LU1/A;->P:LU1/i;

    .line 30
    .line 31
    invoke-virtual {v1}, LU1/i;->F()J

    .line 32
    .line 33
    .line 34
    move-result-wide v10

    .line 35
    invoke-virtual {v0}, Landroidx/media3/exoplayer/h;->Y()J

    .line 36
    .line 37
    .line 38
    move-result-wide v3

    .line 39
    iget-object v1, v0, LU1/A;->P:LU1/i;

    .line 40
    .line 41
    invoke-virtual {v1}, LU1/i;->G()J

    .line 42
    .line 43
    .line 44
    move-result-wide v12

    .line 45
    invoke-direct {v0, v3, v4, v12, v13}, LU1/A;->m1(JJ)Z

    .line 46
    .line 47
    .line 48
    move-result v12

    .line 49
    iget-object v1, v0, LU1/A;->P:LU1/i;

    .line 50
    .line 51
    invoke-virtual {v1}, LK1/a;->o()Z

    .line 52
    .line 53
    .line 54
    move-result v13

    .line 55
    iget-object v1, v0, LU1/A;->U:LD1/v;

    .line 56
    .line 57
    invoke-static {v1}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    move-object v14, v1

    .line 62
    check-cast v14, LD1/v;

    .line 63
    .line 64
    const/4 v5, 0x0

    .line 65
    const/4 v8, 0x0

    .line 66
    move-wide/from16 v3, p3

    .line 67
    .line 68
    move v15, v2

    .line 69
    move-wide/from16 v1, p1

    .line 70
    .line 71
    invoke-virtual/range {v0 .. v14}, LU1/A;->C1(JJLU1/q;Ljava/nio/ByteBuffer;IIIJZZLD1/v;)Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-eqz v1, :cond_0

    .line 76
    .line 77
    iget-object v1, v0, LU1/A;->P:LU1/i;

    .line 78
    .line 79
    invoke-virtual {v1}, LU1/i;->G()J

    .line 80
    .line 81
    .line 82
    move-result-wide v1

    .line 83
    invoke-virtual {v0, v1, v2}, LU1/A;->x1(J)V

    .line 84
    .line 85
    .line 86
    iget-object v1, v0, LU1/A;->P:LU1/i;

    .line 87
    .line 88
    invoke-virtual {v1}, LU1/i;->l()V

    .line 89
    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_0
    return v15

    .line 93
    :cond_1
    move v15, v2

    .line 94
    :goto_0
    iget-boolean v1, v0, LU1/A;->L0:Z

    .line 95
    .line 96
    if-eqz v1, :cond_2

    .line 97
    .line 98
    const/4 v1, 0x1

    .line 99
    iput-boolean v1, v0, LU1/A;->M0:Z

    .line 100
    .line 101
    return v15

    .line 102
    :cond_2
    iget-boolean v1, v0, LU1/A;->A0:Z

    .line 103
    .line 104
    if-eqz v1, :cond_3

    .line 105
    .line 106
    iget-object v1, v0, LU1/A;->P:LU1/i;

    .line 107
    .line 108
    iget-object v2, v0, LU1/A;->O:LK1/f;

    .line 109
    .line 110
    invoke-virtual {v1, v2}, LU1/i;->D(LK1/f;)Z

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    invoke-static {v1}, LG1/a;->g(Z)V

    .line 115
    .line 116
    .line 117
    iput-boolean v15, v0, LU1/A;->A0:Z

    .line 118
    .line 119
    :cond_3
    iget-boolean v1, v0, LU1/A;->B0:Z

    .line 120
    .line 121
    if-eqz v1, :cond_5

    .line 122
    .line 123
    iget-object v1, v0, LU1/A;->P:LU1/i;

    .line 124
    .line 125
    invoke-virtual {v1}, LU1/i;->I()Z

    .line 126
    .line 127
    .line 128
    move-result v1

    .line 129
    if-eqz v1, :cond_4

    .line 130
    .line 131
    const/16 v16, 0x1

    .line 132
    .line 133
    return v16

    .line 134
    :cond_4
    invoke-direct {v0}, LU1/A;->C0()V

    .line 135
    .line 136
    .line 137
    iput-boolean v15, v0, LU1/A;->B0:Z

    .line 138
    .line 139
    invoke-virtual {v0}, LU1/A;->o1()V

    .line 140
    .line 141
    .line 142
    iget-boolean v1, v0, LU1/A;->z0:Z

    .line 143
    .line 144
    if-nez v1, :cond_5

    .line 145
    .line 146
    return v15

    .line 147
    :cond_5
    invoke-direct {v0}, LU1/A;->t0()V

    .line 148
    .line 149
    .line 150
    iget-object v1, v0, LU1/A;->P:LU1/i;

    .line 151
    .line 152
    invoke-virtual {v1}, LU1/i;->I()Z

    .line 153
    .line 154
    .line 155
    move-result v1

    .line 156
    if-eqz v1, :cond_6

    .line 157
    .line 158
    iget-object v1, v0, LU1/A;->P:LU1/i;

    .line 159
    .line 160
    invoke-virtual {v1}, LK1/f;->z()V

    .line 161
    .line 162
    .line 163
    :cond_6
    iget-object v1, v0, LU1/A;->P:LU1/i;

    .line 164
    .line 165
    invoke-virtual {v1}, LU1/i;->I()Z

    .line 166
    .line 167
    .line 168
    move-result v1

    .line 169
    if-nez v1, :cond_7

    .line 170
    .line 171
    iget-boolean v1, v0, LU1/A;->L0:Z

    .line 172
    .line 173
    if-nez v1, :cond_7

    .line 174
    .line 175
    iget-boolean v1, v0, LU1/A;->B0:Z

    .line 176
    .line 177
    if-eqz v1, :cond_8

    .line 178
    .line 179
    :cond_7
    const/16 v16, 0x1

    .line 180
    .line 181
    goto :goto_1

    .line 182
    :cond_8
    return v15

    .line 183
    :goto_1
    return v16
.end method

.method private w0(Ljava/lang/String;)I
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x19

    .line 4
    .line 5
    if-gt v0, v1, :cond_1

    .line 6
    .line 7
    const-string v0, "OMX.Exynos.avc.dec.secure"

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    sget-object p1, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 16
    .line 17
    const-string v0, "SM-T585"

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    const-string v0, "SM-A510"

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    const-string v0, "SM-A520"

    .line 34
    .line 35
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-nez v0, :cond_0

    .line 40
    .line 41
    const-string v0, "SM-J700"

    .line 42
    .line 43
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-eqz p1, :cond_1

    .line 48
    .line 49
    :cond_0
    const/4 p1, 0x2

    .line 50
    return p1

    .line 51
    :cond_1
    const/4 p1, 0x0

    .line 52
    return p1
.end method

.method private static x0(Ljava/lang/String;)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method private static y0(Ljava/lang/String;)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method private static z0(LU1/t;)Z
    .locals 3

    .line 1
    iget-object v0, p0, LU1/t;->a:Ljava/lang/String;

    .line 2
    .line 3
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 4
    .line 5
    const/16 v2, 0x19

    .line 6
    .line 7
    if-gt v1, v2, :cond_0

    .line 8
    .line 9
    const-string v2, "OMX.rk.video_decoder.avc"

    .line 10
    .line 11
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-nez v2, :cond_2

    .line 16
    .line 17
    :cond_0
    const/16 v2, 0x1d

    .line 18
    .line 19
    if-gt v1, v2, :cond_1

    .line 20
    .line 21
    const-string v1, "OMX.broadcom.video_decoder.tunnel"

    .line 22
    .line 23
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_2

    .line 28
    .line 29
    const-string v1, "OMX.broadcom.video_decoder.tunnel.secure"

    .line 30
    .line 31
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-nez v1, :cond_2

    .line 36
    .line 37
    const-string v1, "OMX.bcm.vdec.avc.tunnel"

    .line 38
    .line 39
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_2

    .line 44
    .line 45
    const-string v1, "OMX.bcm.vdec.avc.tunnel.secure"

    .line 46
    .line 47
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-nez v1, :cond_2

    .line 52
    .line 53
    const-string v1, "OMX.bcm.vdec.hevc.tunnel"

    .line 54
    .line 55
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-nez v1, :cond_2

    .line 60
    .line 61
    const-string v1, "OMX.bcm.vdec.hevc.tunnel.secure"

    .line 62
    .line 63
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-nez v0, :cond_2

    .line 68
    .line 69
    :cond_1
    const-string v0, "Amazon"

    .line 70
    .line 71
    sget-object v1, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 72
    .line 73
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-eqz v0, :cond_3

    .line 78
    .line 79
    const-string v0, "AFTS"

    .line 80
    .line 81
    sget-object v1, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 82
    .line 83
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    if-eqz v0, :cond_3

    .line 88
    .line 89
    iget-boolean p0, p0, LU1/t;->g:Z

    .line 90
    .line 91
    if-eqz p0, :cond_3

    .line 92
    .line 93
    :cond_2
    const/4 p0, 0x1

    .line 94
    return p0

    .line 95
    :cond_3
    const/4 p0, 0x0

    .line 96
    return p0
.end method


# virtual methods
.method protected B0(Ljava/lang/Throwable;LU1/t;)LU1/s;
    .locals 1

    .line 1
    new-instance v0, LU1/s;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, LU1/s;-><init>(Ljava/lang/Throwable;LU1/t;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final C(JJ)J
    .locals 6

    .line 1
    iget-boolean v5, p0, LU1/A;->s0:Z

    .line 2
    .line 3
    move-object v0, p0

    .line 4
    move-wide v1, p1

    .line 5
    move-wide v3, p3

    .line 6
    invoke-virtual/range {v0 .. v5}, LU1/A;->W0(JJZ)J

    .line 7
    .line 8
    .line 9
    move-result-wide p1

    .line 10
    return-wide p1
.end method

.method protected abstract C1(JJLU1/q;Ljava/nio/ByteBuffer;IIIJZZLD1/v;)Z
.end method

.method protected G1()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, LU1/A;->c0:LU1/q;

    .line 3
    .line 4
    if-eqz v1, :cond_0

    .line 5
    .line 6
    invoke-interface {v1}, LU1/q;->a()V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, LU1/A;->Q0:LL1/b;

    .line 10
    .line 11
    iget v2, v1, LL1/b;->b:I

    .line 12
    .line 13
    add-int/lit8 v2, v2, 0x1

    .line 14
    .line 15
    iput v2, v1, LL1/b;->b:I

    .line 16
    .line 17
    iget-object v1, p0, LU1/A;->j0:LU1/t;

    .line 18
    .line 19
    invoke-static {v1}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, LU1/t;

    .line 24
    .line 25
    iget-object v1, v1, LU1/t;->a:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {p0, v1}, LU1/A;->t1(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catchall_0
    move-exception v1

    .line 32
    goto :goto_3

    .line 33
    :cond_0
    :goto_0
    iput-object v0, p0, LU1/A;->c0:LU1/q;

    .line 34
    .line 35
    :try_start_1
    iget-object v1, p0, LU1/A;->Y:Landroid/media/MediaCrypto;

    .line 36
    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    invoke-virtual {v1}, Landroid/media/MediaCrypto;->release()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :catchall_1
    move-exception v1

    .line 44
    goto :goto_2

    .line 45
    :cond_1
    :goto_1
    iput-object v0, p0, LU1/A;->Y:Landroid/media/MediaCrypto;

    .line 46
    .line 47
    invoke-direct {p0, v0}, LU1/A;->O1(LQ1/m;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, LU1/A;->K1()V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :goto_2
    iput-object v0, p0, LU1/A;->Y:Landroid/media/MediaCrypto;

    .line 55
    .line 56
    invoke-direct {p0, v0}, LU1/A;->O1(LQ1/m;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, LU1/A;->K1()V

    .line 60
    .line 61
    .line 62
    throw v1

    .line 63
    :goto_3
    iput-object v0, p0, LU1/A;->c0:LU1/q;

    .line 64
    .line 65
    :try_start_2
    iget-object v2, p0, LU1/A;->Y:Landroid/media/MediaCrypto;

    .line 66
    .line 67
    if-eqz v2, :cond_2

    .line 68
    .line 69
    invoke-virtual {v2}, Landroid/media/MediaCrypto;->release()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 70
    .line 71
    .line 72
    goto :goto_4

    .line 73
    :catchall_2
    move-exception v1

    .line 74
    goto :goto_5

    .line 75
    :cond_2
    :goto_4
    iput-object v0, p0, LU1/A;->Y:Landroid/media/MediaCrypto;

    .line 76
    .line 77
    invoke-direct {p0, v0}, LU1/A;->O1(LQ1/m;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0}, LU1/A;->K1()V

    .line 81
    .line 82
    .line 83
    throw v1

    .line 84
    :goto_5
    iput-object v0, p0, LU1/A;->Y:Landroid/media/MediaCrypto;

    .line 85
    .line 86
    invoke-direct {p0, v0}, LU1/A;->O1(LQ1/m;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0}, LU1/A;->K1()V

    .line 90
    .line 91
    .line 92
    throw v1
.end method

.method protected abstract H1()V
.end method

.method public I0()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LU1/A;->U0:Z

    .line 3
    .line 4
    return-void
.end method

.method public J(FF)V
    .locals 0

    .line 1
    iput p1, p0, LU1/A;->a0:F

    .line 2
    .line 3
    iput p2, p0, LU1/A;->b0:F

    .line 4
    .line 5
    iget-object p1, p0, LU1/A;->d0:LD1/v;

    .line 6
    .line 7
    invoke-direct {p0, p1}, LU1/A;->e2(LD1/v;)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method protected J1()V
    .locals 4

    .line 1
    invoke-direct {p0}, LU1/A;->M1()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, LU1/A;->N1()V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0}, LU1/A;->L1()V

    .line 8
    .line 9
    .line 10
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    iput-wide v0, p0, LU1/A;->t0:J

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    iput-boolean v2, p0, LU1/A;->H0:Z

    .line 19
    .line 20
    iput-wide v0, p0, LU1/A;->r0:J

    .line 21
    .line 22
    iput-boolean v2, p0, LU1/A;->G0:Z

    .line 23
    .line 24
    iput-boolean v2, p0, LU1/A;->o0:Z

    .line 25
    .line 26
    iput-boolean v2, p0, LU1/A;->p0:Z

    .line 27
    .line 28
    iput-boolean v2, p0, LU1/A;->x0:Z

    .line 29
    .line 30
    iput-boolean v2, p0, LU1/A;->y0:Z

    .line 31
    .line 32
    iput v2, p0, LU1/A;->E0:I

    .line 33
    .line 34
    iput v2, p0, LU1/A;->F0:I

    .line 35
    .line 36
    iget-boolean v3, p0, LU1/A;->C0:Z

    .line 37
    .line 38
    iput v3, p0, LU1/A;->D0:I

    .line 39
    .line 40
    iput-boolean v2, p0, LU1/A;->V0:Z

    .line 41
    .line 42
    iput-wide v0, p0, LU1/A;->W0:J

    .line 43
    .line 44
    iput-wide v0, p0, LU1/A;->X0:J

    .line 45
    .line 46
    return-void
.end method

.method protected K1()V
    .locals 2

    .line 1
    invoke-virtual {p0}, LU1/A;->J1()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, LU1/A;->P0:Landroidx/media3/exoplayer/s;

    .line 6
    .line 7
    iput-object v0, p0, LU1/A;->h0:Ljava/util/ArrayDeque;

    .line 8
    .line 9
    iput-object v0, p0, LU1/A;->j0:LU1/t;

    .line 10
    .line 11
    iput-object v0, p0, LU1/A;->d0:LD1/v;

    .line 12
    .line 13
    iput-object v0, p0, LU1/A;->e0:Landroid/media/MediaFormat;

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    iput-boolean v0, p0, LU1/A;->f0:Z

    .line 17
    .line 18
    iput-boolean v0, p0, LU1/A;->I0:Z

    .line 19
    .line 20
    const/high16 v1, -0x40800000    # -1.0f

    .line 21
    .line 22
    iput v1, p0, LU1/A;->g0:F

    .line 23
    .line 24
    iput v0, p0, LU1/A;->k0:I

    .line 25
    .line 26
    iput-boolean v0, p0, LU1/A;->l0:Z

    .line 27
    .line 28
    iput-boolean v0, p0, LU1/A;->m0:Z

    .line 29
    .line 30
    iput-boolean v0, p0, LU1/A;->n0:Z

    .line 31
    .line 32
    iput-boolean v0, p0, LU1/A;->q0:Z

    .line 33
    .line 34
    iput-boolean v0, p0, LU1/A;->s0:Z

    .line 35
    .line 36
    iput-boolean v0, p0, LU1/A;->C0:Z

    .line 37
    .line 38
    iput v0, p0, LU1/A;->D0:I

    .line 39
    .line 40
    return-void
.end method

.method public final L()I
    .locals 1

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    return v0
.end method

.method protected final L0()Z
    .locals 1

    .line 1
    invoke-direct {p0}, LU1/A;->M0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, LU1/A;->o1()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return v0
.end method

.method protected final O0()LU1/q;
    .locals 1

    .line 1
    iget-object v0, p0, LU1/A;->c0:LU1/q;

    .line 2
    .line 3
    return-object v0
.end method

.method protected P0(LK1/f;)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method protected final Q0()LU1/t;
    .locals 1

    .line 1
    iget-object v0, p0, LU1/A;->j0:LU1/t;

    .line 2
    .line 3
    return-object v0
.end method

.method protected final Q1()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LU1/A;->O0:Z

    .line 3
    .line 4
    return-void
.end method

.method protected final R0()LD1/v;
    .locals 1

    .line 1
    iget-object v0, p0, LU1/A;->d0:LD1/v;

    .line 2
    .line 3
    return-object v0
.end method

.method protected final R1(Landroidx/media3/exoplayer/s;)V
    .locals 0

    .line 1
    iput-object p1, p0, LU1/A;->P0:Landroidx/media3/exoplayer/s;

    .line 2
    .line 3
    return-void
.end method

.method protected S0()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method protected abstract T0(FLD1/v;[LD1/v;)F
.end method

.method protected final U0()Landroid/media/MediaFormat;
    .locals 1

    .line 1
    iget-object v0, p0, LU1/A;->e0:Landroid/media/MediaFormat;

    .line 2
    .line 3
    return-object v0
.end method

.method protected U1(LK1/f;)Z
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, LU1/A;->Z1(LK1/f;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, LK1/f;->l()V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, LU1/A;->Q0:LL1/b;

    .line 11
    .line 12
    iget v0, p1, LL1/b;->d:I

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    add-int/2addr v0, v1

    .line 16
    iput v0, p1, LL1/b;->d:I

    .line 17
    .line 18
    return v1

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    return p1
.end method

.method protected abstract V0(LU1/E;LD1/v;Z)Ljava/util/List;
.end method

.method protected V1()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method protected W0(JJZ)J
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/N0;->C(JJ)J

    .line 2
    .line 3
    .line 4
    move-result-wide p1

    .line 5
    return-wide p1
.end method

.method protected W1(LU1/t;)Z
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method protected X0()J
    .locals 2

    .line 1
    iget-wide v0, p0, LU1/A;->K0:J

    .line 2
    .line 3
    return-wide v0
.end method

.method protected X1()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method protected abstract Y0(LU1/t;LD1/v;Landroid/media/MediaCrypto;F)LU1/q$a;
.end method

.method protected Y1()Z
    .locals 4

    .line 1
    iget v0, p0, LU1/A;->F0:I

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eq v0, v1, :cond_3

    .line 6
    .line 7
    iget-boolean v1, p0, LU1/A;->l0:Z

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    iget-boolean v1, p0, LU1/A;->I0:Z

    .line 12
    .line 13
    if-eqz v1, :cond_3

    .line 14
    .line 15
    :cond_0
    iget-boolean v1, p0, LU1/A;->m0:Z

    .line 16
    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    iget-boolean v1, p0, LU1/A;->H0:Z

    .line 20
    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_1
    const/4 v1, 0x2

    .line 25
    if-ne v0, v1, :cond_2

    .line 26
    .line 27
    invoke-static {v2}, LG1/a;->g(Z)V

    .line 28
    .line 29
    .line 30
    :try_start_0
    invoke-direct {p0}, LU1/A;->f2()V
    :try_end_0
    .catch Landroidx/media3/exoplayer/s; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catch_0
    move-exception v0

    .line 35
    const-string v1, "MediaCodecRenderer"

    .line 36
    .line 37
    const-string v3, "Failed to update the DRM session, releasing the codec instead."

    .line 38
    .line 39
    invoke-static {v1, v3, v0}, LG1/v;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 40
    .line 41
    .line 42
    return v2

    .line 43
    :cond_2
    :goto_0
    const/4 v0, 0x0

    .line 44
    return v0

    .line 45
    :cond_3
    :goto_1
    return v2
.end method

.method protected final Z0()J
    .locals 2

    .line 1
    iget-object v0, p0, LU1/A;->R0:LU1/A$e;

    .line 2
    .line 3
    iget-wide v0, v0, LU1/A$e;->c:J

    .line 4
    .line 5
    return-wide v0
.end method

.method protected Z1(LK1/f;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method protected final a1()J
    .locals 2

    .line 1
    iget-object v0, p0, LU1/A;->R0:LU1/A$e;

    .line 2
    .line 3
    iget-wide v0, v0, LU1/A$e;->b:J

    .line 4
    .line 5
    return-wide v0
.end method

.method protected a2(LD1/v;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final b(LD1/v;)I
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, LU1/A;->J:LU1/E;

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LU1/A;->b2(LU1/E;LD1/v;)I

    .line 4
    .line 5
    .line 6
    move-result p1
    :try_end_0
    .catch LU1/N$c; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return p1

    .line 8
    :catch_0
    move-exception v0

    .line 9
    const/16 v1, 0xfa2

    .line 10
    .line 11
    invoke-virtual {p0, v0, p1, v1}, Landroidx/media3/exoplayer/h;->S(Ljava/lang/Throwable;LD1/v;I)Landroidx/media3/exoplayer/s;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    throw p1
.end method

.method protected b1()F
    .locals 1

    .line 1
    iget v0, p0, LU1/A;->a0:F

    .line 2
    .line 3
    return v0
.end method

.method protected abstract b2(LU1/E;LD1/v;)I
.end method

.method public c()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LU1/A;->M0:Z

    .line 2
    .line 3
    return v0
.end method

.method protected final c1()Landroidx/media3/exoplayer/N0$a;
    .locals 1

    .line 1
    iget-object v0, p0, LU1/A;->X:Landroidx/media3/exoplayer/N0$a;

    .line 2
    .line 3
    return-object v0
.end method

.method protected abstract d1(LK1/f;)V
.end method

.method protected final d2()Z
    .locals 1

    .line 1
    iget-object v0, p0, LU1/A;->d0:LD1/v;

    .line 2
    .line 3
    invoke-direct {p0, v0}, LU1/A;->e2(LD1/v;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method protected e0()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LU1/A;->T:LD1/v;

    .line 3
    .line 4
    sget-object v0, LU1/A$e;->e:LU1/A$e;

    .line 5
    .line 6
    invoke-direct {p0, v0}, LU1/A;->P1(LU1/A$e;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, LU1/A;->R:Ljava/util/ArrayDeque;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->clear()V

    .line 12
    .line 13
    .line 14
    iget-boolean v0, p0, LU1/A;->z0:Z

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-direct {p0}, LU1/A;->C0()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    invoke-direct {p0}, LU1/A;->M0()Z

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method protected f0(ZZ)V
    .locals 0

    .line 1
    new-instance p1, LL1/b;

    .line 2
    .line 3
    invoke-direct {p1}, LL1/b;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LU1/A;->Q0:LL1/b;

    .line 7
    .line 8
    return-void
.end method

.method protected f1()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LU1/A;->V0:Z

    .line 2
    .line 3
    return v0
.end method

.method public g()Z
    .locals 4

    .line 1
    iget-object v0, p0, LU1/A;->T:LD1/v;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/media3/exoplayer/h;->d0()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-direct {p0}, LU1/A;->e1()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    iget-wide v0, p0, LU1/A;->t0:J

    .line 18
    .line 19
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    cmp-long v0, v0, v2

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0}, Landroidx/media3/exoplayer/h;->U()LG1/i;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-interface {v0}, LG1/i;->e()J

    .line 33
    .line 34
    .line 35
    move-result-wide v0

    .line 36
    iget-wide v2, p0, LU1/A;->t0:J

    .line 37
    .line 38
    cmp-long v0, v0, v2

    .line 39
    .line 40
    if-gez v0, :cond_1

    .line 41
    .line 42
    :cond_0
    const/4 v0, 0x1

    .line 43
    return v0

    .line 44
    :cond_1
    const/4 v0, 0x0

    .line 45
    return v0
.end method

.method protected final g2(J)V
    .locals 1

    .line 1
    iget-object v0, p0, LU1/A;->R0:LU1/A$e;

    .line 2
    .line 3
    iget-object v0, v0, LU1/A$e;->d:LG1/L;

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, LG1/L;->j(J)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, LD1/v;

    .line 10
    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    iget-boolean p2, p0, LU1/A;->T0:Z

    .line 14
    .line 15
    if-eqz p2, :cond_0

    .line 16
    .line 17
    iget-object p2, p0, LU1/A;->e0:Landroid/media/MediaFormat;

    .line 18
    .line 19
    if-eqz p2, :cond_0

    .line 20
    .line 21
    iget-object p1, p0, LU1/A;->R0:LU1/A$e;

    .line 22
    .line 23
    iget-object p1, p1, LU1/A$e;->d:LG1/L;

    .line 24
    .line 25
    invoke-virtual {p1}, LG1/L;->i()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, LD1/v;

    .line 30
    .line 31
    :cond_0
    if-eqz p1, :cond_1

    .line 32
    .line 33
    iput-object p1, p0, LU1/A;->U:LD1/v;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    iget-boolean p1, p0, LU1/A;->f0:Z

    .line 37
    .line 38
    if-eqz p1, :cond_2

    .line 39
    .line 40
    iget-object p1, p0, LU1/A;->U:LD1/v;

    .line 41
    .line 42
    if-eqz p1, :cond_2

    .line 43
    .line 44
    :goto_0
    iget-object p1, p0, LU1/A;->U:LD1/v;

    .line 45
    .line 46
    invoke-static {p1}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    check-cast p1, LD1/v;

    .line 51
    .line 52
    iget-object p2, p0, LU1/A;->e0:Landroid/media/MediaFormat;

    .line 53
    .line 54
    invoke-virtual {p0, p1, p2}, LU1/A;->v1(LD1/v;Landroid/media/MediaFormat;)V

    .line 55
    .line 56
    .line 57
    const/4 p1, 0x0

    .line 58
    iput-boolean p1, p0, LU1/A;->f0:Z

    .line 59
    .line 60
    iput-boolean p1, p0, LU1/A;->T0:Z

    .line 61
    .line 62
    :cond_2
    return-void
.end method

.method protected h0(JZ)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, LU1/A;->L0:Z

    .line 3
    .line 4
    iput-boolean p1, p0, LU1/A;->M0:Z

    .line 5
    .line 6
    iput-boolean p1, p0, LU1/A;->O0:Z

    .line 7
    .line 8
    iget-boolean p1, p0, LU1/A;->z0:Z

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-direct {p0}, LU1/A;->I1()V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p0}, LU1/A;->L0()Z

    .line 17
    .line 18
    .line 19
    :goto_0
    iget-object p1, p0, LU1/A;->R0:LU1/A$e;

    .line 20
    .line 21
    iget-object p1, p1, LU1/A$e;->d:LG1/L;

    .line 22
    .line 23
    invoke-virtual {p1}, LG1/L;->l()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-lez p1, :cond_1

    .line 28
    .line 29
    const/4 p1, 0x1

    .line 30
    iput-boolean p1, p0, LU1/A;->N0:Z

    .line 31
    .line 32
    :cond_1
    iget-object p1, p0, LU1/A;->R0:LU1/A$e;

    .line 33
    .line 34
    iget-object p1, p1, LU1/A$e;->d:LG1/L;

    .line 35
    .line 36
    invoke-virtual {p1}, LG1/L;->c()V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, LU1/A;->R:Ljava/util/ArrayDeque;

    .line 40
    .line 41
    invoke-virtual {p1}, Ljava/util/ArrayDeque;->clear()V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public i(JJ)V
    .locals 5

    .line 1
    iget-boolean v0, p0, LU1/A;->O0:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iput-boolean v1, p0, LU1/A;->O0:Z

    .line 7
    .line 8
    invoke-direct {p0}, LU1/A;->B1()V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, LU1/A;->P0:Landroidx/media3/exoplayer/s;

    .line 12
    .line 13
    if-nez v0, :cond_c

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    :try_start_0
    iget-boolean v2, p0, LU1/A;->M0:Z

    .line 17
    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0}, LU1/A;->H1()V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :catch_0
    move-exception p1

    .line 25
    goto/16 :goto_4

    .line 26
    .line 27
    :catch_1
    move-exception p1

    .line 28
    goto/16 :goto_6

    .line 29
    .line 30
    :cond_1
    iget-object v2, p0, LU1/A;->T:LD1/v;

    .line 31
    .line 32
    if-nez v2, :cond_2

    .line 33
    .line 34
    const/4 v2, 0x2

    .line 35
    invoke-direct {p0, v2}, LU1/A;->E1(I)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-nez v2, :cond_2

    .line 40
    .line 41
    return-void

    .line 42
    :cond_2
    invoke-virtual {p0}, LU1/A;->o1()V

    .line 43
    .line 44
    .line 45
    iget-boolean v2, p0, LU1/A;->z0:Z

    .line 46
    .line 47
    if-eqz v2, :cond_4

    .line 48
    .line 49
    const-string v2, "bypassRender"

    .line 50
    .line 51
    invoke-static {v2}, LG1/N;->a(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    :goto_0
    invoke-direct {p0, p1, p2, p3, p4}, LU1/A;->u0(JJ)Z

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    if-eqz v2, :cond_3

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_3
    invoke-static {}, LG1/N;->b()V

    .line 62
    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_4
    iget-object v2, p0, LU1/A;->c0:LU1/q;

    .line 66
    .line 67
    if-eqz v2, :cond_7

    .line 68
    .line 69
    invoke-virtual {p0}, Landroidx/media3/exoplayer/h;->U()LG1/i;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-interface {v2}, LG1/i;->e()J

    .line 74
    .line 75
    .line 76
    move-result-wide v2

    .line 77
    const-string v4, "drainAndFeed"

    .line 78
    .line 79
    invoke-static {v4}, LG1/N;->a(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    :goto_1
    invoke-direct {p0, p1, p2, p3, p4}, LU1/A;->G0(JJ)Z

    .line 83
    .line 84
    .line 85
    move-result v4

    .line 86
    if-eqz v4, :cond_5

    .line 87
    .line 88
    invoke-direct {p0, v2, v3}, LU1/A;->T1(J)Z

    .line 89
    .line 90
    .line 91
    move-result v4

    .line 92
    if-eqz v4, :cond_5

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_5
    :goto_2
    invoke-direct {p0}, LU1/A;->J0()Z

    .line 96
    .line 97
    .line 98
    move-result p1

    .line 99
    if-eqz p1, :cond_6

    .line 100
    .line 101
    invoke-direct {p0, v2, v3}, LU1/A;->T1(J)Z

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    if-eqz p1, :cond_6

    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_6
    invoke-static {}, LG1/N;->b()V

    .line 109
    .line 110
    .line 111
    goto :goto_3

    .line 112
    :cond_7
    iget-object p3, p0, LU1/A;->Q0:LL1/b;

    .line 113
    .line 114
    iget p4, p3, LL1/b;->d:I

    .line 115
    .line 116
    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/h;->r0(J)I

    .line 117
    .line 118
    .line 119
    move-result p1

    .line 120
    add-int/2addr p4, p1

    .line 121
    iput p4, p3, LL1/b;->d:I

    .line 122
    .line 123
    invoke-direct {p0, v0}, LU1/A;->E1(I)Z

    .line 124
    .line 125
    .line 126
    :goto_3
    iget-object p1, p0, LU1/A;->Q0:LL1/b;

    .line 127
    .line 128
    invoke-virtual {p1}, LL1/b;->c()V
    :try_end_0
    .catch Landroid/media/MediaCodec$CryptoException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 129
    .line 130
    .line 131
    return-void

    .line 132
    :goto_4
    invoke-static {p1}, LU1/A;->n1(Ljava/lang/IllegalStateException;)Z

    .line 133
    .line 134
    .line 135
    move-result p2

    .line 136
    if-eqz p2, :cond_b

    .line 137
    .line 138
    invoke-virtual {p0, p1}, LU1/A;->r1(Ljava/lang/Exception;)V

    .line 139
    .line 140
    .line 141
    instance-of p2, p1, Landroid/media/MediaCodec$CodecException;

    .line 142
    .line 143
    if-eqz p2, :cond_8

    .line 144
    .line 145
    move-object p2, p1

    .line 146
    check-cast p2, Landroid/media/MediaCodec$CodecException;

    .line 147
    .line 148
    invoke-virtual {p2}, Landroid/media/MediaCodec$CodecException;->isRecoverable()Z

    .line 149
    .line 150
    .line 151
    move-result p2

    .line 152
    if-eqz p2, :cond_8

    .line 153
    .line 154
    move v1, v0

    .line 155
    :cond_8
    if-eqz v1, :cond_9

    .line 156
    .line 157
    invoke-virtual {p0}, LU1/A;->G1()V

    .line 158
    .line 159
    .line 160
    :cond_9
    invoke-virtual {p0}, LU1/A;->Q0()LU1/t;

    .line 161
    .line 162
    .line 163
    move-result-object p2

    .line 164
    invoke-virtual {p0, p1, p2}, LU1/A;->B0(Ljava/lang/Throwable;LU1/t;)LU1/s;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    iget p2, p1, LU1/s;->s:I

    .line 169
    .line 170
    const/16 p3, 0x44d

    .line 171
    .line 172
    if-ne p2, p3, :cond_a

    .line 173
    .line 174
    const/16 p2, 0xfa6

    .line 175
    .line 176
    goto :goto_5

    .line 177
    :cond_a
    const/16 p2, 0xfa3

    .line 178
    .line 179
    :goto_5
    iget-object p3, p0, LU1/A;->T:LD1/v;

    .line 180
    .line 181
    invoke-virtual {p0, p1, p3, v1, p2}, Landroidx/media3/exoplayer/h;->T(Ljava/lang/Throwable;LD1/v;ZI)Landroidx/media3/exoplayer/s;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    throw p1

    .line 186
    :cond_b
    throw p1

    .line 187
    :goto_6
    iget-object p2, p0, LU1/A;->T:LD1/v;

    .line 188
    .line 189
    invoke-virtual {p1}, Landroid/media/MediaCodec$CryptoException;->getErrorCode()I

    .line 190
    .line 191
    .line 192
    move-result p3

    .line 193
    invoke-static {p3}, LG1/Y;->e0(I)I

    .line 194
    .line 195
    .line 196
    move-result p3

    .line 197
    invoke-virtual {p0, p1, p2, p3}, Landroidx/media3/exoplayer/h;->S(Ljava/lang/Throwable;LD1/v;I)Landroidx/media3/exoplayer/s;

    .line 198
    .line 199
    .line 200
    move-result-object p1

    .line 201
    throw p1

    .line 202
    :cond_c
    const/4 p1, 0x0

    .line 203
    iput-object p1, p0, LU1/A;->P0:Landroidx/media3/exoplayer/s;

    .line 204
    .line 205
    throw v0
.end method

.method protected k0()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-direct {p0}, LU1/A;->C0()V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0}, LU1/A;->G1()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    .line 8
    invoke-direct {p0, v0}, LU1/A;->S1(LQ1/m;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception v1

    .line 13
    invoke-direct {p0, v0}, LU1/A;->S1(LQ1/m;)V

    .line 14
    .line 15
    .line 16
    throw v1
.end method

.method protected final k1()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LU1/A;->z0:Z

    .line 2
    .line 3
    return v0
.end method

.method protected l0()V
    .locals 0

    .line 1
    return-void
.end method

.method protected final l1(LD1/v;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LU1/A;->W:LQ1/m;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LU1/A;->a2(LD1/v;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    return p1

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    return p1
.end method

.method protected m0()V
    .locals 0

    .line 1
    return-void
.end method

.method protected n0([LD1/v;JJLZ1/D$b;)V
    .locals 11

    .line 1
    iget-object p1, p0, LU1/A;->R0:LU1/A$e;

    .line 2
    .line 3
    iget-wide v0, p1, LU1/A$e;->c:J

    .line 4
    .line 5
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    cmp-long p1, v0, v2

    .line 11
    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    new-instance v4, LU1/A$e;

    .line 15
    .line 16
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    move-wide v7, p2

    .line 22
    move-wide v9, p4

    .line 23
    invoke-direct/range {v4 .. v10}, LU1/A$e;-><init>(JJJ)V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0, v4}, LU1/A;->P1(LU1/A$e;)V

    .line 27
    .line 28
    .line 29
    iget-boolean p1, p0, LU1/A;->U0:Z

    .line 30
    .line 31
    if-eqz p1, :cond_2

    .line 32
    .line 33
    invoke-virtual {p0}, LU1/A;->y1()V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    iget-object p1, p0, LU1/A;->R:Ljava/util/ArrayDeque;

    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-eqz p1, :cond_3

    .line 44
    .line 45
    iget-wide v0, p0, LU1/A;->J0:J

    .line 46
    .line 47
    cmp-long p1, v0, v2

    .line 48
    .line 49
    if-eqz p1, :cond_1

    .line 50
    .line 51
    iget-wide v4, p0, LU1/A;->S0:J

    .line 52
    .line 53
    cmp-long p1, v4, v2

    .line 54
    .line 55
    if-eqz p1, :cond_3

    .line 56
    .line 57
    cmp-long p1, v4, v0

    .line 58
    .line 59
    if-ltz p1, :cond_3

    .line 60
    .line 61
    :cond_1
    new-instance v4, LU1/A$e;

    .line 62
    .line 63
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    move-wide v7, p2

    .line 69
    move-wide v9, p4

    .line 70
    invoke-direct/range {v4 .. v10}, LU1/A$e;-><init>(JJJ)V

    .line 71
    .line 72
    .line 73
    invoke-direct {p0, v4}, LU1/A;->P1(LU1/A$e;)V

    .line 74
    .line 75
    .line 76
    iget-object p1, p0, LU1/A;->R0:LU1/A$e;

    .line 77
    .line 78
    iget-wide p1, p1, LU1/A$e;->c:J

    .line 79
    .line 80
    cmp-long p1, p1, v2

    .line 81
    .line 82
    if-eqz p1, :cond_2

    .line 83
    .line 84
    invoke-virtual {p0}, LU1/A;->y1()V

    .line 85
    .line 86
    .line 87
    :cond_2
    return-void

    .line 88
    :cond_3
    iget-object p1, p0, LU1/A;->R:Ljava/util/ArrayDeque;

    .line 89
    .line 90
    new-instance v0, LU1/A$e;

    .line 91
    .line 92
    iget-wide v1, p0, LU1/A;->J0:J

    .line 93
    .line 94
    move-wide v3, p2

    .line 95
    move-wide v5, p4

    .line 96
    invoke-direct/range {v0 .. v6}, LU1/A$e;-><init>(JJJ)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p1, v0}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    return-void
.end method

.method protected final o1()V
    .locals 3

    .line 1
    iget-object v0, p0, LU1/A;->c0:LU1/q;

    .line 2
    .line 3
    if-nez v0, :cond_6

    .line 4
    .line 5
    iget-boolean v0, p0, LU1/A;->z0:Z

    .line 6
    .line 7
    if-nez v0, :cond_6

    .line 8
    .line 9
    iget-object v0, p0, LU1/A;->T:LD1/v;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_3

    .line 14
    :cond_0
    invoke-virtual {p0, v0}, LU1/A;->l1(LD1/v;)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    invoke-direct {p0, v0}, LU1/A;->h1(LD1/v;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_1
    iget-object v1, p0, LU1/A;->W:LQ1/m;

    .line 25
    .line 26
    invoke-direct {p0, v1}, LU1/A;->O1(LQ1/m;)V

    .line 27
    .line 28
    .line 29
    iget-object v1, p0, LU1/A;->V:LQ1/m;

    .line 30
    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    invoke-direct {p0}, LU1/A;->j1()Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_5

    .line 38
    .line 39
    :cond_2
    :try_start_0
    iget-object v1, p0, LU1/A;->V:LQ1/m;

    .line 40
    .line 41
    if-eqz v1, :cond_4

    .line 42
    .line 43
    invoke-interface {v1}, LQ1/m;->getState()I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    const/4 v2, 0x3

    .line 48
    if-eq v1, v2, :cond_3

    .line 49
    .line 50
    iget-object v1, p0, LU1/A;->V:LQ1/m;

    .line 51
    .line 52
    invoke-interface {v1}, LQ1/m;->getState()I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    const/4 v2, 0x4

    .line 57
    if-ne v1, v2, :cond_4

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :catch_0
    move-exception v1

    .line 61
    goto :goto_2

    .line 62
    :cond_3
    :goto_0
    iget-object v1, p0, LU1/A;->V:LQ1/m;

    .line 63
    .line 64
    iget-object v2, v0, LD1/v;->o:Ljava/lang/String;

    .line 65
    .line 66
    invoke-static {v2}, LG1/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    check-cast v2, Ljava/lang/String;

    .line 71
    .line 72
    invoke-interface {v1, v2}, LQ1/m;->i(Ljava/lang/String;)Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-eqz v1, :cond_4

    .line 77
    .line 78
    const/4 v1, 0x1

    .line 79
    goto :goto_1

    .line 80
    :cond_4
    const/4 v1, 0x0

    .line 81
    :goto_1
    iget-object v2, p0, LU1/A;->Y:Landroid/media/MediaCrypto;

    .line 82
    .line 83
    invoke-direct {p0, v2, v1}, LU1/A;->p1(Landroid/media/MediaCrypto;Z)V
    :try_end_0
    .catch LU1/A$c; {:try_start_0 .. :try_end_0} :catch_0

    .line 84
    .line 85
    .line 86
    :cond_5
    iget-object v0, p0, LU1/A;->Y:Landroid/media/MediaCrypto;

    .line 87
    .line 88
    if-eqz v0, :cond_6

    .line 89
    .line 90
    iget-object v1, p0, LU1/A;->c0:LU1/q;

    .line 91
    .line 92
    if-nez v1, :cond_6

    .line 93
    .line 94
    invoke-virtual {v0}, Landroid/media/MediaCrypto;->release()V

    .line 95
    .line 96
    .line 97
    const/4 v0, 0x0

    .line 98
    iput-object v0, p0, LU1/A;->Y:Landroid/media/MediaCrypto;

    .line 99
    .line 100
    return-void

    .line 101
    :goto_2
    const/16 v2, 0xfa1

    .line 102
    .line 103
    invoke-virtual {p0, v1, v0, v2}, Landroidx/media3/exoplayer/h;->S(Ljava/lang/Throwable;LD1/v;I)Landroidx/media3/exoplayer/s;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    throw v0

    .line 108
    :cond_6
    :goto_3
    return-void
.end method

.method protected q1(LD1/v;)Z
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method protected abstract r1(Ljava/lang/Exception;)V
.end method

.method protected abstract s1(Ljava/lang/String;LU1/q$a;JJ)V
.end method

.method protected abstract t1(Ljava/lang/String;)V
.end method

.method protected u1(LL1/F;)LL1/c;
    .locals 11

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LU1/A;->N0:Z

    .line 3
    .line 4
    iget-object v1, p1, LL1/F;->b:LD1/v;

    .line 5
    .line 6
    invoke-static {v1}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    check-cast v1, LD1/v;

    .line 11
    .line 12
    iget-object v2, v1, LD1/v;->o:Ljava/lang/String;

    .line 13
    .line 14
    if-eqz v2, :cond_13

    .line 15
    .line 16
    const-string v3, "video/av01"

    .line 17
    .line 18
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    const/4 v3, 0x0

    .line 23
    if-nez v2, :cond_0

    .line 24
    .line 25
    iget-object v2, v1, LD1/v;->o:Ljava/lang/String;

    .line 26
    .line 27
    const-string v4, "video/x-vnd.on2.vp9"

    .line 28
    .line 29
    invoke-static {v2, v4}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_1

    .line 34
    .line 35
    :cond_0
    iget-object v2, v1, LD1/v;->r:Ljava/util/List;

    .line 36
    .line 37
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-nez v2, :cond_1

    .line 42
    .line 43
    invoke-virtual {v1}, LD1/v;->b()LD1/v$b;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {v1, v3}, LD1/v$b;->k0(Ljava/util/List;)LD1/v$b;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v1}, LD1/v$b;->P()LD1/v;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    :cond_1
    move-object v7, v1

    .line 56
    iget-object p1, p1, LL1/F;->a:LQ1/m;

    .line 57
    .line 58
    invoke-direct {p0, p1}, LU1/A;->S1(LQ1/m;)V

    .line 59
    .line 60
    .line 61
    iput-object v7, p0, LU1/A;->T:LD1/v;

    .line 62
    .line 63
    iget-boolean p1, p0, LU1/A;->z0:Z

    .line 64
    .line 65
    if-eqz p1, :cond_2

    .line 66
    .line 67
    iput-boolean v0, p0, LU1/A;->B0:Z

    .line 68
    .line 69
    return-object v3

    .line 70
    :cond_2
    iget-object p1, p0, LU1/A;->c0:LU1/q;

    .line 71
    .line 72
    if-nez p1, :cond_3

    .line 73
    .line 74
    iput-object v3, p0, LU1/A;->h0:Ljava/util/ArrayDeque;

    .line 75
    .line 76
    invoke-virtual {p0}, LU1/A;->o1()V

    .line 77
    .line 78
    .line 79
    return-object v3

    .line 80
    :cond_3
    iget-object v1, p0, LU1/A;->j0:LU1/t;

    .line 81
    .line 82
    invoke-static {v1}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    check-cast v1, LU1/t;

    .line 87
    .line 88
    iget-object v2, p0, LU1/A;->d0:LD1/v;

    .line 89
    .line 90
    invoke-static {v2}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    move-object v6, v2

    .line 95
    check-cast v6, LD1/v;

    .line 96
    .line 97
    iget-object v2, p0, LU1/A;->V:LQ1/m;

    .line 98
    .line 99
    iget-object v3, p0, LU1/A;->W:LQ1/m;

    .line 100
    .line 101
    invoke-direct {p0, v1, v7, v2, v3}, LU1/A;->H0(LU1/t;LD1/v;LQ1/m;LQ1/m;)Z

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    if-eqz v2, :cond_4

    .line 106
    .line 107
    invoke-direct {p0}, LU1/A;->E0()V

    .line 108
    .line 109
    .line 110
    new-instance v4, LL1/c;

    .line 111
    .line 112
    iget-object v5, v1, LU1/t;->a:Ljava/lang/String;

    .line 113
    .line 114
    const/4 v8, 0x0

    .line 115
    const/16 v9, 0x80

    .line 116
    .line 117
    invoke-direct/range {v4 .. v9}, LL1/c;-><init>(Ljava/lang/String;LD1/v;LD1/v;II)V

    .line 118
    .line 119
    .line 120
    return-object v4

    .line 121
    :cond_4
    iget-object v2, p0, LU1/A;->W:LQ1/m;

    .line 122
    .line 123
    iget-object v3, p0, LU1/A;->V:LQ1/m;

    .line 124
    .line 125
    const/4 v4, 0x0

    .line 126
    if-eq v2, v3, :cond_5

    .line 127
    .line 128
    move v2, v0

    .line 129
    goto :goto_0

    .line 130
    :cond_5
    move v2, v4

    .line 131
    :goto_0
    invoke-static {v0}, LG1/a;->g(Z)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {p0, v1, v6, v7}, LU1/A;->v0(LU1/t;LD1/v;LD1/v;)LL1/c;

    .line 135
    .line 136
    .line 137
    move-result-object v3

    .line 138
    iget v5, v3, LL1/c;->d:I

    .line 139
    .line 140
    const/4 v8, 0x3

    .line 141
    if-eqz v5, :cond_f

    .line 142
    .line 143
    const/16 v9, 0x10

    .line 144
    .line 145
    const/4 v10, 0x2

    .line 146
    if-eq v5, v0, :cond_c

    .line 147
    .line 148
    if-eq v5, v10, :cond_8

    .line 149
    .line 150
    if-ne v5, v8, :cond_7

    .line 151
    .line 152
    invoke-direct {p0, v7}, LU1/A;->e2(LD1/v;)Z

    .line 153
    .line 154
    .line 155
    move-result v0

    .line 156
    if-nez v0, :cond_6

    .line 157
    .line 158
    goto :goto_3

    .line 159
    :cond_6
    iput-object v7, p0, LU1/A;->d0:LD1/v;

    .line 160
    .line 161
    if-eqz v2, :cond_10

    .line 162
    .line 163
    invoke-direct {p0}, LU1/A;->F0()Z

    .line 164
    .line 165
    .line 166
    move-result v0

    .line 167
    if-nez v0, :cond_10

    .line 168
    .line 169
    :goto_1
    move v9, v10

    .line 170
    goto :goto_3

    .line 171
    :cond_7
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 172
    .line 173
    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 174
    .line 175
    .line 176
    throw p1

    .line 177
    :cond_8
    invoke-direct {p0, v7}, LU1/A;->e2(LD1/v;)Z

    .line 178
    .line 179
    .line 180
    move-result v5

    .line 181
    if-nez v5, :cond_9

    .line 182
    .line 183
    goto :goto_3

    .line 184
    :cond_9
    iput-boolean v0, p0, LU1/A;->C0:Z

    .line 185
    .line 186
    iput v0, p0, LU1/A;->D0:I

    .line 187
    .line 188
    iget v5, p0, LU1/A;->k0:I

    .line 189
    .line 190
    if-eq v5, v10, :cond_b

    .line 191
    .line 192
    if-ne v5, v0, :cond_a

    .line 193
    .line 194
    iget v5, v7, LD1/v;->v:I

    .line 195
    .line 196
    iget v9, v6, LD1/v;->v:I

    .line 197
    .line 198
    if-ne v5, v9, :cond_a

    .line 199
    .line 200
    iget v5, v7, LD1/v;->w:I

    .line 201
    .line 202
    iget v9, v6, LD1/v;->w:I

    .line 203
    .line 204
    if-ne v5, v9, :cond_a

    .line 205
    .line 206
    goto :goto_2

    .line 207
    :cond_a
    move v0, v4

    .line 208
    :cond_b
    :goto_2
    iput-boolean v0, p0, LU1/A;->o0:Z

    .line 209
    .line 210
    iput-object v7, p0, LU1/A;->d0:LD1/v;

    .line 211
    .line 212
    if-eqz v2, :cond_10

    .line 213
    .line 214
    invoke-direct {p0}, LU1/A;->F0()Z

    .line 215
    .line 216
    .line 217
    move-result v0

    .line 218
    if-nez v0, :cond_10

    .line 219
    .line 220
    goto :goto_1

    .line 221
    :cond_c
    invoke-direct {p0, v7}, LU1/A;->e2(LD1/v;)Z

    .line 222
    .line 223
    .line 224
    move-result v0

    .line 225
    if-nez v0, :cond_d

    .line 226
    .line 227
    goto :goto_3

    .line 228
    :cond_d
    iput-object v7, p0, LU1/A;->d0:LD1/v;

    .line 229
    .line 230
    if-eqz v2, :cond_e

    .line 231
    .line 232
    invoke-direct {p0}, LU1/A;->F0()Z

    .line 233
    .line 234
    .line 235
    move-result v0

    .line 236
    if-nez v0, :cond_10

    .line 237
    .line 238
    goto :goto_1

    .line 239
    :cond_e
    invoke-direct {p0}, LU1/A;->D0()Z

    .line 240
    .line 241
    .line 242
    move-result v0

    .line 243
    if-nez v0, :cond_10

    .line 244
    .line 245
    goto :goto_1

    .line 246
    :cond_f
    invoke-direct {p0}, LU1/A;->E0()V

    .line 247
    .line 248
    .line 249
    :cond_10
    move v9, v4

    .line 250
    :goto_3
    iget v0, v3, LL1/c;->d:I

    .line 251
    .line 252
    if-eqz v0, :cond_12

    .line 253
    .line 254
    iget-object v0, p0, LU1/A;->c0:LU1/q;

    .line 255
    .line 256
    if-ne v0, p1, :cond_11

    .line 257
    .line 258
    iget p1, p0, LU1/A;->F0:I

    .line 259
    .line 260
    if-ne p1, v8, :cond_12

    .line 261
    .line 262
    :cond_11
    new-instance v4, LL1/c;

    .line 263
    .line 264
    iget-object v5, v1, LU1/t;->a:Ljava/lang/String;

    .line 265
    .line 266
    const/4 v8, 0x0

    .line 267
    invoke-direct/range {v4 .. v9}, LL1/c;-><init>(Ljava/lang/String;LD1/v;LD1/v;II)V

    .line 268
    .line 269
    .line 270
    return-object v4

    .line 271
    :cond_12
    return-object v3

    .line 272
    :cond_13
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 273
    .line 274
    const-string v0, "Sample MIME type is null."

    .line 275
    .line 276
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 277
    .line 278
    .line 279
    const/16 v0, 0xfa5

    .line 280
    .line 281
    invoke-virtual {p0, p1, v1, v0}, Landroidx/media3/exoplayer/h;->S(Ljava/lang/Throwable;LD1/v;I)Landroidx/media3/exoplayer/s;

    .line 282
    .line 283
    .line 284
    move-result-object p1

    .line 285
    throw p1
.end method

.method public v(ILjava/lang/Object;)V
    .locals 1

    .line 1
    const/16 v0, 0xb

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    check-cast p2, Landroidx/media3/exoplayer/N0$a;

    .line 6
    .line 7
    invoke-static {p2}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Landroidx/media3/exoplayer/N0$a;

    .line 12
    .line 13
    iput-object p1, p0, LU1/A;->X:Landroidx/media3/exoplayer/N0$a;

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-super {p0, p1, p2}, Landroidx/media3/exoplayer/h;->v(ILjava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method protected abstract v0(LU1/t;LD1/v;LD1/v;)LL1/c;
.end method

.method protected abstract v1(LD1/v;Landroid/media/MediaFormat;)V
.end method

.method protected w1(J)V
    .locals 0

    .line 1
    return-void
.end method

.method protected x1(J)V
    .locals 2

    .line 1
    iput-wide p1, p0, LU1/A;->S0:J

    .line 2
    .line 3
    :goto_0
    iget-object v0, p0, LU1/A;->R:Ljava/util/ArrayDeque;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LU1/A;->R:Ljava/util/ArrayDeque;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, LU1/A$e;

    .line 18
    .line 19
    iget-wide v0, v0, LU1/A$e;->a:J

    .line 20
    .line 21
    cmp-long v0, p1, v0

    .line 22
    .line 23
    if-ltz v0, :cond_0

    .line 24
    .line 25
    iget-object v0, p0, LU1/A;->R:Ljava/util/ArrayDeque;

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->poll()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, LU1/A$e;

    .line 32
    .line 33
    invoke-static {v0}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, LU1/A$e;

    .line 38
    .line 39
    invoke-direct {p0, v0}, LU1/A;->P1(LU1/A$e;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, LU1/A;->y1()V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    return-void
.end method

.method protected y1()V
    .locals 0

    .line 1
    return-void
.end method

.method protected z1(LK1/f;)V
    .locals 0

    .line 1
    return-void
.end method
