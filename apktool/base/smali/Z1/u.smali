.class final LZ1/u;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ1/C;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LZ1/u$a;
    }
.end annotation


# instance fields
.field private final q:Landroid/net/Uri;

.field private final r:LZ1/n0;

.field private final s:[B

.field private final t:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private final u:Ljava/util/concurrent/atomic/AtomicReference;

.field private final v:Ljava/util/ArrayList;

.field private w:Lcom/google/common/util/concurrent/o;


# direct methods
.method public constructor <init>(Landroid/net/Uri;Ljava/lang/String;LZ1/t;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LZ1/u;->q:Landroid/net/Uri;

    .line 5
    .line 6
    new-instance p3, LD1/v$b;

    .line 7
    .line 8
    invoke-direct {p3}, LD1/v$b;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p3, p2}, LD1/v$b;->y0(Ljava/lang/String;)LD1/v$b;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-virtual {p2}, LD1/v$b;->P()LD1/v;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    new-instance p3, LZ1/n0;

    .line 20
    .line 21
    new-instance v0, LD1/X;

    .line 22
    .line 23
    filled-new-array {p2}, [LD1/v;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    invoke-direct {v0, p2}, LD1/X;-><init>([LD1/v;)V

    .line 28
    .line 29
    .line 30
    filled-new-array {v0}, [LD1/X;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-direct {p3, p2}, LZ1/n0;-><init>([LD1/X;)V

    .line 35
    .line 36
    .line 37
    iput-object p3, p0, LZ1/u;->r:LZ1/n0;

    .line 38
    .line 39
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    sget-object p2, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 44
    .line 45
    invoke-virtual {p1, p2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iput-object p1, p0, LZ1/u;->s:[B

    .line 50
    .line 51
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 52
    .line 53
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    .line 54
    .line 55
    .line 56
    iput-object p1, p0, LZ1/u;->t:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 57
    .line 58
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 59
    .line 60
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 61
    .line 62
    .line 63
    iput-object p1, p0, LZ1/u;->u:Ljava/util/concurrent/atomic/AtomicReference;

    .line 64
    .line 65
    new-instance p1, Ljava/util/ArrayList;

    .line 66
    .line 67
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 68
    .line 69
    .line 70
    iput-object p1, p0, LZ1/u;->v:Ljava/util/ArrayList;

    .line 71
    .line 72
    return-void
.end method

.method static synthetic b(LZ1/u;)Ljava/util/concurrent/atomic/AtomicBoolean;
    .locals 0

    .line 1
    iget-object p0, p0, LZ1/u;->t:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic f(LZ1/u;)Ljava/util/concurrent/atomic/AtomicReference;
    .locals 0

    .line 1
    iget-object p0, p0, LZ1/u;->u:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic g(LZ1/u;)LZ1/n0;
    .locals 0

    .line 1
    iget-object p0, p0, LZ1/u;->r:LZ1/n0;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic n(LZ1/u;)[B
    .locals 0

    .line 1
    iget-object p0, p0, LZ1/u;->s:[B

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public a(Landroidx/media3/exoplayer/q0;)Z
    .locals 0

    .line 1
    iget-object p1, p0, LZ1/u;->t:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    xor-int/lit8 p1, p1, 0x1

    .line 8
    .line 9
    return p1
.end method

.method public c()J
    .locals 2

    .line 1
    iget-object v0, p0, LZ1/u;->t:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const-wide/high16 v0, -0x8000000000000000L

    .line 10
    .line 11
    return-wide v0

    .line 12
    :cond_0
    const-wide/16 v0, 0x0

    .line 13
    .line 14
    return-wide v0
.end method

.method public d()Z
    .locals 1

    .line 1
    iget-object v0, p0, LZ1/u;->t:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    xor-int/lit8 v0, v0, 0x1

    .line 8
    .line 9
    return v0
.end method

.method public e(JLL1/M;)J
    .locals 0

    .line 1
    return-wide p1
.end method

.method public h()J
    .locals 2

    .line 1
    iget-object v0, p0, LZ1/u;->t:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const-wide/high16 v0, -0x8000000000000000L

    .line 10
    .line 11
    return-wide v0

    .line 12
    :cond_0
    const-wide/16 v0, 0x0

    .line 13
    .line 14
    return-wide v0
.end method

.method public i(J)V
    .locals 0

    .line 1
    return-void
.end method

.method public j([Lc2/A;[Z[LZ1/c0;[ZJ)J
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    array-length v1, p1

    .line 3
    if-ge v0, v1, :cond_3

    .line 4
    .line 5
    aget-object v1, p3, v0

    .line 6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    aget-object v2, p1, v0

    .line 10
    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    aget-boolean v2, p2, v0

    .line 14
    .line 15
    if-nez v2, :cond_1

    .line 16
    .line 17
    :cond_0
    iget-object v2, p0, LZ1/u;->v:Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    aput-object v1, p3, v0

    .line 24
    .line 25
    :cond_1
    aget-object v1, p3, v0

    .line 26
    .line 27
    if-nez v1, :cond_2

    .line 28
    .line 29
    aget-object v1, p1, v0

    .line 30
    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    new-instance v1, LZ1/u$a;

    .line 34
    .line 35
    invoke-direct {v1, p0}, LZ1/u$a;-><init>(LZ1/u;)V

    .line 36
    .line 37
    .line 38
    iget-object v2, p0, LZ1/u;->v:Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    aput-object v1, p3, v0

    .line 44
    .line 45
    const/4 v1, 0x1

    .line 46
    aput-boolean v1, p4, v0

    .line 47
    .line 48
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_3
    return-wide p5
.end method

.method public k(J)J
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, LZ1/u;->v:Ljava/util/ArrayList;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, LZ1/u;->v:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, LZ1/u$a;

    .line 17
    .line 18
    invoke-virtual {v1}, LZ1/u$a;->a()V

    .line 19
    .line 20
    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-wide p1
.end method

.method public l()J
    .locals 2

    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    return-wide v0
.end method

.method public m(LZ1/C$a;J)V
    .locals 0

    .line 1
    invoke-interface {p1, p0}, LZ1/C$a;->n(LZ1/C;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, LZ1/t$a;

    .line 5
    .line 6
    iget-object p2, p0, LZ1/u;->q:Landroid/net/Uri;

    .line 7
    .line 8
    invoke-direct {p1, p2}, LZ1/t$a;-><init>(Landroid/net/Uri;)V

    .line 9
    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    throw p1
.end method

.method public o()V
    .locals 2

    .line 1
    iget-object v0, p0, LZ1/u;->w:Lcom/google/common/util/concurrent/o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {v0, v1}, Ljava/util/concurrent/Future;->cancel(Z)Z

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public q()V
    .locals 0

    .line 1
    return-void
.end method

.method public u()LZ1/n0;
    .locals 1

    .line 1
    iget-object v0, p0, LZ1/u;->r:LZ1/n0;

    .line 2
    .line 3
    return-object v0
.end method

.method public v(JZ)V
    .locals 0

    .line 1
    return-void
.end method
