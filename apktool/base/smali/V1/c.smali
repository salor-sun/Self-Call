.class public final LV1/c;
.super Landroidx/media3/exoplayer/h;
.source "SourceFile"

# interfaces
.implements Landroid/os/Handler$Callback;


# instance fields
.field private final I:LV1/a;

.field private final J:LV1/b;

.field private final K:Landroid/os/Handler;

.field private final L:Lq2/b;

.field private final M:Z

.field private N:Lq2/a;

.field private O:Z

.field private P:Z

.field private Q:J

.field private R:LD1/H;

.field private S:J


# direct methods
.method public constructor <init>(LV1/b;Landroid/os/Looper;)V
    .locals 1

    .line 1
    sget-object v0, LV1/a;->a:LV1/a;

    invoke-direct {p0, p1, p2, v0}, LV1/c;-><init>(LV1/b;Landroid/os/Looper;LV1/a;)V

    return-void
.end method

.method public constructor <init>(LV1/b;Landroid/os/Looper;LV1/a;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, p3, v0}, LV1/c;-><init>(LV1/b;Landroid/os/Looper;LV1/a;Z)V

    return-void
.end method

.method public constructor <init>(LV1/b;Landroid/os/Looper;LV1/a;Z)V
    .locals 1

    const/4 v0, 0x5

    .line 3
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/h;-><init>(I)V

    .line 4
    invoke-static {p1}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LV1/b;

    iput-object p1, p0, LV1/c;->J:LV1/b;

    if-nez p2, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    .line 5
    :cond_0
    invoke-static {p2, p0}, LG1/Y;->B(Landroid/os/Looper;Landroid/os/Handler$Callback;)Landroid/os/Handler;

    move-result-object p1

    :goto_0
    iput-object p1, p0, LV1/c;->K:Landroid/os/Handler;

    .line 6
    invoke-static {p3}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LV1/a;

    iput-object p1, p0, LV1/c;->I:LV1/a;

    .line 7
    iput-boolean p4, p0, LV1/c;->M:Z

    .line 8
    new-instance p1, Lq2/b;

    invoke-direct {p1}, Lq2/b;-><init>()V

    iput-object p1, p0, LV1/c;->L:Lq2/b;

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 9
    iput-wide p1, p0, LV1/c;->S:J

    return-void
.end method

.method private s0(LD1/H;Ljava/util/List;)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-virtual {p1}, LD1/H;->e()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-ge v0, v1, :cond_2

    .line 7
    .line 8
    invoke-virtual {p1, v0}, LD1/H;->d(I)LD1/H$a;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-interface {v1}, LD1/H$a;->a()LD1/v;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    iget-object v2, p0, LV1/c;->I:LV1/a;

    .line 19
    .line 20
    invoke-interface {v2, v1}, LV1/a;->b(LD1/v;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    iget-object v2, p0, LV1/c;->I:LV1/a;

    .line 27
    .line 28
    invoke-interface {v2, v1}, LV1/a;->a(LD1/v;)Lq2/a;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {p1, v0}, LD1/H;->d(I)LD1/H$a;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-interface {v2}, LD1/H$a;->c()[B

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-static {v2}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    check-cast v2, [B

    .line 45
    .line 46
    iget-object v3, p0, LV1/c;->L:Lq2/b;

    .line 47
    .line 48
    invoke-virtual {v3}, LK1/f;->l()V

    .line 49
    .line 50
    .line 51
    iget-object v3, p0, LV1/c;->L:Lq2/b;

    .line 52
    .line 53
    array-length v4, v2

    .line 54
    invoke-virtual {v3, v4}, LK1/f;->y(I)V

    .line 55
    .line 56
    .line 57
    iget-object v3, p0, LV1/c;->L:Lq2/b;

    .line 58
    .line 59
    iget-object v3, v3, LK1/f;->t:Ljava/nio/ByteBuffer;

    .line 60
    .line 61
    invoke-static {v3}, LG1/Y;->l(Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    check-cast v3, Ljava/nio/ByteBuffer;

    .line 66
    .line 67
    invoke-virtual {v3, v2}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 68
    .line 69
    .line 70
    iget-object v2, p0, LV1/c;->L:Lq2/b;

    .line 71
    .line 72
    invoke-virtual {v2}, LK1/f;->z()V

    .line 73
    .line 74
    .line 75
    iget-object v2, p0, LV1/c;->L:Lq2/b;

    .line 76
    .line 77
    invoke-interface {v1, v2}, Lq2/a;->a(Lq2/b;)LD1/H;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    if-eqz v1, :cond_1

    .line 82
    .line 83
    invoke-direct {p0, v1, p2}, LV1/c;->s0(LD1/H;Ljava/util/List;)V

    .line 84
    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_0
    invoke-virtual {p1, v0}, LD1/H;->d(I)LD1/H$a;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-interface {p2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    :cond_1
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_2
    return-void
.end method

.method private t0(J)J
    .locals 7

    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    cmp-long v2, p1, v0

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, 0x1

    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    move v2, v4

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v2, v3

    .line 15
    :goto_0
    invoke-static {v2}, LG1/a;->g(Z)V

    .line 16
    .line 17
    .line 18
    iget-wide v5, p0, LV1/c;->S:J

    .line 19
    .line 20
    cmp-long v0, v5, v0

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    move v3, v4

    .line 25
    :cond_1
    invoke-static {v3}, LG1/a;->g(Z)V

    .line 26
    .line 27
    .line 28
    iget-wide v0, p0, LV1/c;->S:J

    .line 29
    .line 30
    sub-long/2addr p1, v0

    .line 31
    return-wide p1
.end method

.method private u0(LD1/H;)V
    .locals 2

    .line 1
    iget-object v0, p0, LV1/c;->K:Landroid/os/Handler;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {v0, v1, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-direct {p0, p1}, LV1/c;->v0(LD1/H;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private v0(LD1/H;)V
    .locals 1

    .line 1
    iget-object v0, p0, LV1/c;->J:LV1/b;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LV1/b;->z(LD1/H;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private w0(J)Z
    .locals 4

    .line 1
    iget-object v0, p0, LV1/c;->R:LD1/H;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    iget-boolean v2, p0, LV1/c;->M:Z

    .line 7
    .line 8
    if-nez v2, :cond_0

    .line 9
    .line 10
    iget-wide v2, v0, LD1/H;->b:J

    .line 11
    .line 12
    invoke-direct {p0, p1, p2}, LV1/c;->t0(J)J

    .line 13
    .line 14
    .line 15
    move-result-wide p1

    .line 16
    cmp-long p1, v2, p1

    .line 17
    .line 18
    if-gtz p1, :cond_1

    .line 19
    .line 20
    :cond_0
    iget-object p1, p0, LV1/c;->R:LD1/H;

    .line 21
    .line 22
    invoke-direct {p0, p1}, LV1/c;->u0(LD1/H;)V

    .line 23
    .line 24
    .line 25
    const/4 p1, 0x0

    .line 26
    iput-object p1, p0, LV1/c;->R:LD1/H;

    .line 27
    .line 28
    move p1, v1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/4 p1, 0x0

    .line 31
    :goto_0
    iget-boolean p2, p0, LV1/c;->O:Z

    .line 32
    .line 33
    if-eqz p2, :cond_2

    .line 34
    .line 35
    iget-object p2, p0, LV1/c;->R:LD1/H;

    .line 36
    .line 37
    if-nez p2, :cond_2

    .line 38
    .line 39
    iput-boolean v1, p0, LV1/c;->P:Z

    .line 40
    .line 41
    :cond_2
    return p1
.end method

.method private x0()V
    .locals 4

    .line 1
    iget-boolean v0, p0, LV1/c;->O:Z

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    iget-object v0, p0, LV1/c;->R:LD1/H;

    .line 6
    .line 7
    if-nez v0, :cond_2

    .line 8
    .line 9
    iget-object v0, p0, LV1/c;->L:Lq2/b;

    .line 10
    .line 11
    invoke-virtual {v0}, LK1/f;->l()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Landroidx/media3/exoplayer/h;->W()LL1/F;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, LV1/c;->L:Lq2/b;

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-virtual {p0, v0, v1, v2}, Landroidx/media3/exoplayer/h;->p0(LL1/F;LK1/f;I)I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    const/4 v2, -0x4

    .line 26
    if-ne v1, v2, :cond_1

    .line 27
    .line 28
    iget-object v0, p0, LV1/c;->L:Lq2/b;

    .line 29
    .line 30
    invoke-virtual {v0}, LK1/a;->o()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    const/4 v0, 0x1

    .line 37
    iput-boolean v0, p0, LV1/c;->O:Z

    .line 38
    .line 39
    return-void

    .line 40
    :cond_0
    iget-object v0, p0, LV1/c;->L:Lq2/b;

    .line 41
    .line 42
    iget-wide v0, v0, LK1/f;->v:J

    .line 43
    .line 44
    invoke-virtual {p0}, Landroidx/media3/exoplayer/h;->Y()J

    .line 45
    .line 46
    .line 47
    move-result-wide v2

    .line 48
    cmp-long v0, v0, v2

    .line 49
    .line 50
    if-ltz v0, :cond_2

    .line 51
    .line 52
    iget-object v0, p0, LV1/c;->L:Lq2/b;

    .line 53
    .line 54
    iget-wide v1, p0, LV1/c;->Q:J

    .line 55
    .line 56
    iput-wide v1, v0, Lq2/b;->z:J

    .line 57
    .line 58
    invoke-virtual {v0}, LK1/f;->z()V

    .line 59
    .line 60
    .line 61
    iget-object v0, p0, LV1/c;->N:Lq2/a;

    .line 62
    .line 63
    invoke-static {v0}, LG1/Y;->l(Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    check-cast v0, Lq2/a;

    .line 68
    .line 69
    iget-object v1, p0, LV1/c;->L:Lq2/b;

    .line 70
    .line 71
    invoke-interface {v0, v1}, Lq2/a;->a(Lq2/b;)LD1/H;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    if-eqz v0, :cond_2

    .line 76
    .line 77
    new-instance v1, Ljava/util/ArrayList;

    .line 78
    .line 79
    invoke-virtual {v0}, LD1/H;->e()I

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 84
    .line 85
    .line 86
    invoke-direct {p0, v0, v1}, LV1/c;->s0(LD1/H;Ljava/util/List;)V

    .line 87
    .line 88
    .line 89
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    if-nez v0, :cond_2

    .line 94
    .line 95
    new-instance v0, LD1/H;

    .line 96
    .line 97
    iget-object v2, p0, LV1/c;->L:Lq2/b;

    .line 98
    .line 99
    iget-wide v2, v2, LK1/f;->v:J

    .line 100
    .line 101
    invoke-direct {p0, v2, v3}, LV1/c;->t0(J)J

    .line 102
    .line 103
    .line 104
    move-result-wide v2

    .line 105
    invoke-direct {v0, v2, v3, v1}, LD1/H;-><init>(JLjava/util/List;)V

    .line 106
    .line 107
    .line 108
    iput-object v0, p0, LV1/c;->R:LD1/H;

    .line 109
    .line 110
    return-void

    .line 111
    :cond_1
    const/4 v2, -0x5

    .line 112
    if-ne v1, v2, :cond_2

    .line 113
    .line 114
    iget-object v0, v0, LL1/F;->b:LD1/v;

    .line 115
    .line 116
    invoke-static {v0}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    check-cast v0, LD1/v;

    .line 121
    .line 122
    iget-wide v0, v0, LD1/v;->t:J

    .line 123
    .line 124
    iput-wide v0, p0, LV1/c;->Q:J

    .line 125
    .line 126
    :cond_2
    return-void
.end method


# virtual methods
.method public b(LD1/v;)I
    .locals 1

    .line 1
    iget-object v0, p0, LV1/c;->I:LV1/a;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LV1/a;->b(LD1/v;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget p1, p1, LD1/v;->P:I

    .line 10
    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x4

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x2

    .line 16
    :goto_0
    invoke-static {p1}, Landroidx/media3/exoplayer/O0;->t(I)I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    return p1

    .line 21
    :cond_1
    const/4 p1, 0x0

    .line 22
    invoke-static {p1}, Landroidx/media3/exoplayer/O0;->t(I)I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    return p1
.end method

.method public c()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LV1/c;->P:Z

    .line 2
    .line 3
    return v0
.end method

.method protected e0()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LV1/c;->R:LD1/H;

    .line 3
    .line 4
    iput-object v0, p0, LV1/c;->N:Lq2/a;

    .line 5
    .line 6
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    iput-wide v0, p0, LV1/c;->S:J

    .line 12
    .line 13
    return-void
.end method

.method public g()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "MetadataRenderer"

    .line 2
    .line 3
    return-object v0
.end method

.method protected h0(JZ)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, LV1/c;->R:LD1/H;

    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput-boolean p1, p0, LV1/c;->O:Z

    .line 6
    .line 7
    iput-boolean p1, p0, LV1/c;->P:Z

    .line 8
    .line 9
    return-void
.end method

.method public handleMessage(Landroid/os/Message;)Z
    .locals 2

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, LD1/H;

    .line 9
    .line 10
    invoke-direct {p0, p1}, LV1/c;->v0(LD1/H;)V

    .line 11
    .line 12
    .line 13
    return v1

    .line 14
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 17
    .line 18
    .line 19
    throw p1
.end method

.method public i(JJ)V
    .locals 0

    .line 1
    const/4 p3, 0x1

    .line 2
    :goto_0
    if-eqz p3, :cond_0

    .line 3
    .line 4
    invoke-direct {p0}, LV1/c;->x0()V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0, p1, p2}, LV1/c;->w0(J)Z

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    return-void
.end method

.method protected n0([LD1/v;JJLZ1/D$b;)V
    .locals 2

    .line 1
    iget-object p2, p0, LV1/c;->I:LV1/a;

    .line 2
    .line 3
    const/4 p3, 0x0

    .line 4
    aget-object p1, p1, p3

    .line 5
    .line 6
    invoke-interface {p2, p1}, LV1/a;->a(LD1/v;)Lq2/a;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, LV1/c;->N:Lq2/a;

    .line 11
    .line 12
    iget-object p1, p0, LV1/c;->R:LD1/H;

    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    iget-wide p2, p1, LD1/H;->b:J

    .line 17
    .line 18
    iget-wide v0, p0, LV1/c;->S:J

    .line 19
    .line 20
    add-long/2addr p2, v0

    .line 21
    sub-long/2addr p2, p4

    .line 22
    invoke-virtual {p1, p2, p3}, LD1/H;->c(J)LD1/H;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iput-object p1, p0, LV1/c;->R:LD1/H;

    .line 27
    .line 28
    :cond_0
    iput-wide p4, p0, LV1/c;->S:J

    .line 29
    .line 30
    return-void
.end method
