.class public abstract Landroidx/compose/foundation/a;
.super Lo0/m;
.source "SourceFile"

# interfaces
.implements Lo0/t0;
.implements Lh0/e;
.implements Lo0/x0;
.implements Lo0/F0;
.implements Lo0/h;
.implements Lo0/h0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/a$a;
    }
.end annotation


# static fields
.field public static final a0:Landroidx/compose/foundation/a$a;

.field public static final b0:I


# instance fields
.field private G:Lw/k;

.field private H:Lu/p;

.field private I:Z

.field private J:Ljava/lang/String;

.field private K:Lv0/g;

.field private L:Z

.field private M:Lab/a;

.field private final N:Z

.field private final O:Lu/k;

.field private P:Lu/p;

.field private Q:Li0/Q;

.field private R:Lo0/j;

.field private S:Lw/n;

.field private T:Lw/f;

.field private final U:Lq/I;

.field private V:J

.field private W:Lw/k;

.field private X:Z

.field private Y:Lxc/w0;

.field private final Z:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Landroidx/compose/foundation/a$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Landroidx/compose/foundation/a$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Landroidx/compose/foundation/a;->a0:Landroidx/compose/foundation/a$a;

    const/16 v0, 0x8

    sput v0, Landroidx/compose/foundation/a;->b0:I

    return-void
.end method

.method private constructor <init>(Lw/k;Lu/p;ZZLjava/lang/String;Lv0/g;Lab/a;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lo0/m;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/compose/foundation/a;->G:Lw/k;

    .line 4
    iput-object p2, p0, Landroidx/compose/foundation/a;->H:Lu/p;

    .line 5
    iput-boolean p3, p0, Landroidx/compose/foundation/a;->I:Z

    .line 6
    iput-object p5, p0, Landroidx/compose/foundation/a;->J:Ljava/lang/String;

    .line 7
    iput-object p6, p0, Landroidx/compose/foundation/a;->K:Lv0/g;

    .line 8
    iput-boolean p4, p0, Landroidx/compose/foundation/a;->L:Z

    .line 9
    iput-object p7, p0, Landroidx/compose/foundation/a;->M:Lab/a;

    .line 10
    new-instance p1, Lu/k;

    .line 11
    iget-object p2, p0, Landroidx/compose/foundation/a;->G:Lw/k;

    .line 12
    sget-object p3, Landroidx/compose/ui/focus/n;->a:Landroidx/compose/ui/focus/n$a;

    invoke-virtual {p3}, Landroidx/compose/ui/focus/n$a;->c()I

    move-result p3

    .line 13
    new-instance p4, Landroidx/compose/foundation/a$d;

    invoke-direct {p4, p0}, Landroidx/compose/foundation/a$d;-><init>(Ljava/lang/Object;)V

    const/4 p5, 0x0

    .line 14
    invoke-direct {p1, p2, p3, p4, p5}, Lu/k;-><init>(Lw/k;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object p1, p0, Landroidx/compose/foundation/a;->O:Lu/k;

    .line 15
    invoke-static {}, Lq/u;->a()Lq/I;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/a;->U:Lq/I;

    .line 16
    sget-object p1, LZ/e;->b:LZ/e$a;

    invoke-virtual {p1}, LZ/e$a;->c()J

    move-result-wide p1

    iput-wide p1, p0, Landroidx/compose/foundation/a;->V:J

    .line 17
    iget-object p1, p0, Landroidx/compose/foundation/a;->G:Lw/k;

    iput-object p1, p0, Landroidx/compose/foundation/a;->W:Lw/k;

    .line 18
    invoke-direct {p0}, Landroidx/compose/foundation/a;->x2()Z

    move-result p1

    iput-boolean p1, p0, Landroidx/compose/foundation/a;->X:Z

    .line 19
    sget-object p1, Landroidx/compose/foundation/a;->a0:Landroidx/compose/foundation/a$a;

    iput-object p1, p0, Landroidx/compose/foundation/a;->Z:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lw/k;Lu/p;ZZLjava/lang/String;Lv0/g;Lab/a;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p7}, Landroidx/compose/foundation/a;-><init>(Lw/k;Lu/p;ZZLjava/lang/String;Lv0/g;Lab/a;)V

    return-void
.end method

.method public static synthetic S1(Landroidx/compose/foundation/a;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/a;->u2(Landroidx/compose/foundation/a;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic T1(Landroidx/compose/foundation/a;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/a;->d2(Landroidx/compose/foundation/a;)Z

    move-result p0

    return p0
.end method

.method public static final synthetic U1(Landroidx/compose/foundation/a;)Z
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/a;->f2()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic V1(Landroidx/compose/foundation/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/a;->h2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic W1(Landroidx/compose/foundation/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/a;->i2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic X1(Landroidx/compose/foundation/a;)Lxc/w0;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/a;->Y:Lxc/w0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic Y1(Landroidx/compose/foundation/a;)Lw/k;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/a;->G:Lw/k;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic Z1(Landroidx/compose/foundation/a;)Lw/n;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/a;->S:Lw/n;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic a2(Landroidx/compose/foundation/a;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/a;->t2(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic b2(Landroidx/compose/foundation/a;Lw/n;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/a;->S:Lw/n;

    .line 2
    .line 3
    return-void
.end method

.method private static final d2(Landroidx/compose/foundation/a;)Z
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/a;->M:Lab/a;

    .line 2
    .line 3
    invoke-interface {p0}, Lab/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    return p0
.end method

.method private final f2()Z
    .locals 1

    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/e;->h(Lo0/F0;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-static {p0}, Lu/g;->b(Lo0/j;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return v0

    .line 16
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 17
    return v0
.end method

.method private final h2()V
    .locals 8

    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/a;->T:Lw/f;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    new-instance v0, Lw/f;

    .line 6
    .line 7
    invoke-direct {v0}, Lw/f;-><init>()V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Landroidx/compose/foundation/a;->G:Lw/k;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Landroidx/compose/ui/e$c;->m1()Lxc/N;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    new-instance v5, Landroidx/compose/foundation/a$b;

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-direct {v5, v1, v0, v3}, Landroidx/compose/foundation/a$b;-><init>(Lw/k;Lw/f;LQa/e;)V

    .line 22
    .line 23
    .line 24
    const/4 v6, 0x3

    .line 25
    const/4 v7, 0x0

    .line 26
    const/4 v4, 0x0

    .line 27
    invoke-static/range {v2 .. v7}, Lxc/i;->d(Lxc/N;LQa/i;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxc/w0;

    .line 28
    .line 29
    .line 30
    :cond_0
    iput-object v0, p0, Landroidx/compose/foundation/a;->T:Lw/f;

    .line 31
    .line 32
    :cond_1
    return-void
.end method

.method private final i2()V
    .locals 9

    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/a;->T:Lw/f;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    new-instance v1, Lw/g;

    .line 6
    .line 7
    invoke-direct {v1, v0}, Lw/g;-><init>(Lw/f;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Landroidx/compose/foundation/a;->G:Lw/k;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Landroidx/compose/ui/e$c;->m1()Lxc/N;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    new-instance v6, Landroidx/compose/foundation/a$c;

    .line 20
    .line 21
    invoke-direct {v6, v0, v1, v2}, Landroidx/compose/foundation/a$c;-><init>(Lw/k;Lw/g;LQa/e;)V

    .line 22
    .line 23
    .line 24
    const/4 v7, 0x3

    .line 25
    const/4 v8, 0x0

    .line 26
    const/4 v4, 0x0

    .line 27
    const/4 v5, 0x0

    .line 28
    invoke-static/range {v3 .. v8}, Lxc/i;->d(Lxc/N;LQa/i;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxc/w0;

    .line 29
    .line 30
    .line 31
    :cond_0
    iput-object v2, p0, Landroidx/compose/foundation/a;->T:Lw/f;

    .line 32
    .line 33
    :cond_1
    return-void
.end method

.method private final p2()V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/a;->R:Lo0/j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    iget-boolean v0, p0, Landroidx/compose/foundation/a;->I:Z

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    iget-object v0, p0, Landroidx/compose/foundation/a;->P:Lu/p;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_1
    iget-object v0, p0, Landroidx/compose/foundation/a;->H:Lu/p;

    .line 14
    .line 15
    :goto_0
    if-eqz v0, :cond_3

    .line 16
    .line 17
    iget-object v1, p0, Landroidx/compose/foundation/a;->G:Lw/k;

    .line 18
    .line 19
    if-nez v1, :cond_2

    .line 20
    .line 21
    invoke-static {}, Lw/j;->a()Lw/k;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iput-object v1, p0, Landroidx/compose/foundation/a;->G:Lw/k;

    .line 26
    .line 27
    :cond_2
    iget-object v1, p0, Landroidx/compose/foundation/a;->O:Lu/k;

    .line 28
    .line 29
    iget-object v2, p0, Landroidx/compose/foundation/a;->G:Lw/k;

    .line 30
    .line 31
    invoke-virtual {v1, v2}, Lu/k;->f2(Lw/k;)V

    .line 32
    .line 33
    .line 34
    iget-object v1, p0, Landroidx/compose/foundation/a;->G:Lw/k;

    .line 35
    .line 36
    invoke-static {v1}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    invoke-interface {v0, v1}, Lu/p;->b(Lw/i;)Lo0/j;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {p0, v0}, Lo0/m;->M1(Lo0/j;)Lo0/j;

    .line 44
    .line 45
    .line 46
    iput-object v0, p0, Landroidx/compose/foundation/a;->R:Lo0/j;

    .line 47
    .line 48
    :cond_3
    :goto_1
    return-void
.end method

.method private final t2(Z)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-direct {v0}, Landroidx/compose/foundation/a;->p2()V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v1, v0, Landroidx/compose/foundation/a;->G:Lw/k;

    .line 10
    .line 11
    if-eqz v1, :cond_4

    .line 12
    .line 13
    iget-object v1, v0, Landroidx/compose/foundation/a;->U:Lq/I;

    .line 14
    .line 15
    iget-object v2, v1, Lq/t;->c:[Ljava/lang/Object;

    .line 16
    .line 17
    iget-object v1, v1, Lq/t;->a:[J

    .line 18
    .line 19
    array-length v3, v1

    .line 20
    add-int/lit8 v3, v3, -0x2

    .line 21
    .line 22
    if-ltz v3, :cond_4

    .line 23
    .line 24
    const/4 v4, 0x0

    .line 25
    move v5, v4

    .line 26
    :goto_0
    aget-wide v6, v1, v5

    .line 27
    .line 28
    not-long v8, v6

    .line 29
    const/4 v10, 0x7

    .line 30
    shl-long/2addr v8, v10

    .line 31
    and-long/2addr v8, v6

    .line 32
    const-wide v10, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    and-long/2addr v8, v10

    .line 38
    cmp-long v8, v8, v10

    .line 39
    .line 40
    if-eqz v8, :cond_3

    .line 41
    .line 42
    sub-int v8, v5, v3

    .line 43
    .line 44
    not-int v8, v8

    .line 45
    ushr-int/lit8 v8, v8, 0x1f

    .line 46
    .line 47
    const/16 v9, 0x8

    .line 48
    .line 49
    rsub-int/lit8 v8, v8, 0x8

    .line 50
    .line 51
    move v10, v4

    .line 52
    :goto_1
    if-ge v10, v8, :cond_2

    .line 53
    .line 54
    const-wide/16 v11, 0xff

    .line 55
    .line 56
    and-long/2addr v11, v6

    .line 57
    const-wide/16 v13, 0x80

    .line 58
    .line 59
    cmp-long v11, v11, v13

    .line 60
    .line 61
    if-gez v11, :cond_1

    .line 62
    .line 63
    shl-int/lit8 v11, v5, 0x3

    .line 64
    .line 65
    add-int/2addr v11, v10

    .line 66
    aget-object v11, v2, v11

    .line 67
    .line 68
    check-cast v11, Lw/n;

    .line 69
    .line 70
    invoke-virtual {v0}, Landroidx/compose/ui/e$c;->m1()Lxc/N;

    .line 71
    .line 72
    .line 73
    move-result-object v12

    .line 74
    new-instance v15, Landroidx/compose/foundation/a$k;

    .line 75
    .line 76
    const/4 v13, 0x0

    .line 77
    invoke-direct {v15, v0, v11, v13}, Landroidx/compose/foundation/a$k;-><init>(Landroidx/compose/foundation/a;Lw/n;LQa/e;)V

    .line 78
    .line 79
    .line 80
    const/16 v16, 0x3

    .line 81
    .line 82
    const/16 v17, 0x0

    .line 83
    .line 84
    const/4 v14, 0x0

    .line 85
    invoke-static/range {v12 .. v17}, Lxc/i;->d(Lxc/N;LQa/i;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxc/w0;

    .line 86
    .line 87
    .line 88
    :cond_1
    shr-long/2addr v6, v9

    .line 89
    add-int/lit8 v10, v10, 0x1

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_2
    if-ne v8, v9, :cond_4

    .line 93
    .line 94
    :cond_3
    if-eq v5, v3, :cond_4

    .line 95
    .line 96
    add-int/lit8 v5, v5, 0x1

    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_4
    iget-object v1, v0, Landroidx/compose/foundation/a;->U:Lq/I;

    .line 100
    .line 101
    invoke-virtual {v1}, Lq/I;->g()V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0}, Landroidx/compose/foundation/a;->q2()V

    .line 105
    .line 106
    .line 107
    return-void
.end method

.method private static final u2(Landroidx/compose/foundation/a;)LMa/D;
    .locals 2

    .line 1
    invoke-static {}, Landroidx/compose/foundation/p;->c()LG/W0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0, v0}, Lo0/i;->a(Lo0/h;LG/D;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lu/m;

    .line 10
    .line 11
    instance-of v1, v0, Lu/p;

    .line 12
    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    invoke-static {v0}, Landroidx/compose/foundation/e;->d(Lu/m;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-static {v1}, Lx/a;->a(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-object v1, p0, Landroidx/compose/foundation/a;->P:Lu/p;

    .line 23
    .line 24
    check-cast v0, Lu/p;

    .line 25
    .line 26
    iput-object v0, p0, Landroidx/compose/foundation/a;->P:Lu/p;

    .line 27
    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    invoke-static {v0, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_1

    .line 35
    .line 36
    invoke-direct {p0}, Landroidx/compose/foundation/a;->v2()V

    .line 37
    .line 38
    .line 39
    :cond_1
    sget-object p0, LMa/D;->a:LMa/D;

    .line 40
    .line 41
    return-object p0
.end method

.method private final v2()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/a;->R:Lo0/j;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-boolean v1, p0, Landroidx/compose/foundation/a;->X:Z

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    return-void

    .line 11
    :cond_1
    :goto_0
    if-eqz v0, :cond_2

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lo0/m;->P1(Lo0/j;)V

    .line 14
    .line 15
    .line 16
    :cond_2
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, Landroidx/compose/foundation/a;->R:Lo0/j;

    .line 18
    .line 19
    invoke-direct {p0}, Landroidx/compose/foundation/a;->p2()V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private final x2()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/a;->W:Lw/k;

    .line 2
    .line 3
    if-nez v0, :cond_0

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


# virtual methods
.method public final E0(Landroid/view/KeyEvent;)Z
    .locals 12

    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/a;->p2()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lh0/d;->a(Landroid/view/KeyEvent;)J

    .line 5
    .line 6
    .line 7
    move-result-wide v0

    .line 8
    iget-boolean v2, p0, Landroidx/compose/foundation/a;->L:Z

    .line 9
    .line 10
    const/4 v3, 0x1

    .line 11
    const/4 v4, 0x0

    .line 12
    const/4 v5, 0x0

    .line 13
    if-eqz v2, :cond_4

    .line 14
    .line 15
    invoke-static {p1}, Landroidx/compose/foundation/e;->c(Landroid/view/KeyEvent;)Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_4

    .line 20
    .line 21
    iget-object v2, p0, Landroidx/compose/foundation/a;->U:Lq/I;

    .line 22
    .line 23
    invoke-virtual {v2, v0, v1}, Lq/t;->a(J)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-nez v2, :cond_1

    .line 28
    .line 29
    new-instance v2, Lw/n;

    .line 30
    .line 31
    iget-wide v6, p0, Landroidx/compose/foundation/a;->V:J

    .line 32
    .line 33
    invoke-direct {v2, v6, v7, v4}, Lw/n;-><init>(JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 34
    .line 35
    .line 36
    iget-object v6, p0, Landroidx/compose/foundation/a;->U:Lq/I;

    .line 37
    .line 38
    invoke-virtual {v6, v0, v1, v2}, Lq/I;->q(JLjava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Landroidx/compose/foundation/a;->G:Lw/k;

    .line 42
    .line 43
    if-eqz v0, :cond_0

    .line 44
    .line 45
    invoke-virtual {p0}, Landroidx/compose/ui/e$c;->m1()Lxc/N;

    .line 46
    .line 47
    .line 48
    move-result-object v6

    .line 49
    new-instance v9, Landroidx/compose/foundation/a$l;

    .line 50
    .line 51
    invoke-direct {v9, p0, v2, v4}, Landroidx/compose/foundation/a$l;-><init>(Landroidx/compose/foundation/a;Lw/n;LQa/e;)V

    .line 52
    .line 53
    .line 54
    const/4 v10, 0x3

    .line 55
    const/4 v11, 0x0

    .line 56
    const/4 v7, 0x0

    .line 57
    const/4 v8, 0x0

    .line 58
    invoke-static/range {v6 .. v11}, Lxc/i;->d(Lxc/N;LQa/i;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxc/w0;

    .line 59
    .line 60
    .line 61
    :cond_0
    move v0, v3

    .line 62
    goto :goto_0

    .line 63
    :cond_1
    move v0, v5

    .line 64
    :goto_0
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/a;->r2(Landroid/view/KeyEvent;)Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    if-nez p1, :cond_3

    .line 69
    .line 70
    if-eqz v0, :cond_2

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_2
    return v5

    .line 74
    :cond_3
    :goto_1
    return v3

    .line 75
    :cond_4
    iget-boolean v2, p0, Landroidx/compose/foundation/a;->L:Z

    .line 76
    .line 77
    if-eqz v2, :cond_7

    .line 78
    .line 79
    invoke-static {p1}, Landroidx/compose/foundation/e;->b(Landroid/view/KeyEvent;)Z

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    if-eqz v2, :cond_7

    .line 84
    .line 85
    iget-object v2, p0, Landroidx/compose/foundation/a;->U:Lq/I;

    .line 86
    .line 87
    invoke-virtual {v2, v0, v1}, Lq/I;->n(J)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    check-cast v0, Lw/n;

    .line 92
    .line 93
    if-eqz v0, :cond_6

    .line 94
    .line 95
    iget-object v1, p0, Landroidx/compose/foundation/a;->G:Lw/k;

    .line 96
    .line 97
    if-eqz v1, :cond_5

    .line 98
    .line 99
    invoke-virtual {p0}, Landroidx/compose/ui/e$c;->m1()Lxc/N;

    .line 100
    .line 101
    .line 102
    move-result-object v6

    .line 103
    new-instance v9, Landroidx/compose/foundation/a$m;

    .line 104
    .line 105
    invoke-direct {v9, p0, v0, v4}, Landroidx/compose/foundation/a$m;-><init>(Landroidx/compose/foundation/a;Lw/n;LQa/e;)V

    .line 106
    .line 107
    .line 108
    const/4 v10, 0x3

    .line 109
    const/4 v11, 0x0

    .line 110
    const/4 v7, 0x0

    .line 111
    const/4 v8, 0x0

    .line 112
    invoke-static/range {v6 .. v11}, Lxc/i;->d(Lxc/N;LQa/i;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxc/w0;

    .line 113
    .line 114
    .line 115
    :cond_5
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/a;->s2(Landroid/view/KeyEvent;)Z

    .line 116
    .line 117
    .line 118
    :cond_6
    if-eqz v0, :cond_7

    .line 119
    .line 120
    return v3

    .line 121
    :cond_7
    return v5
.end method

.method public I()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/a;->Z:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public I0(Li0/q;Li0/s;J)V
    .locals 10

    .line 1
    invoke-static {p3, p4}, LK0/s;->a(J)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, LK0/n;->g(J)I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    int-to-float v2, v2

    .line 10
    invoke-static {v0, v1}, LK0/n;->h(J)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    int-to-float v0, v0

    .line 15
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    int-to-long v1, v1

    .line 20
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    int-to-long v3, v0

    .line 25
    const/16 v0, 0x20

    .line 26
    .line 27
    shl-long v0, v1, v0

    .line 28
    .line 29
    const-wide v5, 0xffffffffL

    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    and-long v2, v3, v5

    .line 35
    .line 36
    or-long/2addr v0, v2

    .line 37
    invoke-static {v0, v1}, LZ/e;->e(J)J

    .line 38
    .line 39
    .line 40
    move-result-wide v0

    .line 41
    iput-wide v0, p0, Landroidx/compose/foundation/a;->V:J

    .line 42
    .line 43
    invoke-direct {p0}, Landroidx/compose/foundation/a;->p2()V

    .line 44
    .line 45
    .line 46
    iget-boolean v0, p0, Landroidx/compose/foundation/a;->L:Z

    .line 47
    .line 48
    if-eqz v0, :cond_1

    .line 49
    .line 50
    sget-object v0, Li0/s;->r:Li0/s;

    .line 51
    .line 52
    if-ne p2, v0, :cond_1

    .line 53
    .line 54
    invoke-virtual {p1}, Li0/q;->f()I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    sget-object v1, Li0/u;->a:Li0/u$a;

    .line 59
    .line 60
    invoke-virtual {v1}, Li0/u$a;->a()I

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    invoke-static {v0, v2}, Li0/u;->i(II)Z

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    const/4 v3, 0x0

    .line 69
    if-eqz v2, :cond_0

    .line 70
    .line 71
    invoke-virtual {p0}, Landroidx/compose/ui/e$c;->m1()Lxc/N;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    new-instance v7, Landroidx/compose/foundation/a$n;

    .line 76
    .line 77
    invoke-direct {v7, p0, v3}, Landroidx/compose/foundation/a$n;-><init>(Landroidx/compose/foundation/a;LQa/e;)V

    .line 78
    .line 79
    .line 80
    const/4 v8, 0x3

    .line 81
    const/4 v9, 0x0

    .line 82
    const/4 v5, 0x0

    .line 83
    const/4 v6, 0x0

    .line 84
    invoke-static/range {v4 .. v9}, Lxc/i;->d(Lxc/N;LQa/i;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxc/w0;

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_0
    invoke-virtual {v1}, Li0/u$a;->b()I

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    invoke-static {v0, v1}, Li0/u;->i(II)Z

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    if-eqz v0, :cond_1

    .line 97
    .line 98
    invoke-virtual {p0}, Landroidx/compose/ui/e$c;->m1()Lxc/N;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    new-instance v7, Landroidx/compose/foundation/a$o;

    .line 103
    .line 104
    invoke-direct {v7, p0, v3}, Landroidx/compose/foundation/a$o;-><init>(Landroidx/compose/foundation/a;LQa/e;)V

    .line 105
    .line 106
    .line 107
    const/4 v8, 0x3

    .line 108
    const/4 v9, 0x0

    .line 109
    const/4 v5, 0x0

    .line 110
    const/4 v6, 0x0

    .line 111
    invoke-static/range {v4 .. v9}, Lxc/i;->d(Lxc/N;LQa/i;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxc/w0;

    .line 112
    .line 113
    .line 114
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/compose/foundation/a;->Q:Li0/Q;

    .line 115
    .line 116
    if-nez v0, :cond_2

    .line 117
    .line 118
    invoke-virtual {p0}, Landroidx/compose/foundation/a;->e2()Li0/Q;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    if-eqz v0, :cond_2

    .line 123
    .line 124
    invoke-virtual {p0, v0}, Lo0/m;->M1(Lo0/j;)Lo0/j;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    check-cast v0, Li0/Q;

    .line 129
    .line 130
    iput-object v0, p0, Landroidx/compose/foundation/a;->Q:Li0/Q;

    .line 131
    .line 132
    :cond_2
    iget-object v0, p0, Landroidx/compose/foundation/a;->Q:Li0/Q;

    .line 133
    .line 134
    if-eqz v0, :cond_3

    .line 135
    .line 136
    invoke-interface {v0, p1, p2, p3, p4}, Lo0/t0;->I0(Li0/q;Li0/s;J)V

    .line 137
    .line 138
    .line 139
    :cond_3
    return-void
.end method

.method public J0()V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/a;->G:Lw/k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Landroidx/compose/foundation/a;->T:Lw/f;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    new-instance v2, Lw/g;

    .line 10
    .line 11
    invoke-direct {v2, v1}, Lw/g;-><init>(Lw/f;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, v2}, Lw/k;->c(Lw/h;)Z

    .line 15
    .line 16
    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    iput-object v0, p0, Landroidx/compose/foundation/a;->T:Lw/f;

    .line 19
    .line 20
    iget-object v0, p0, Landroidx/compose/foundation/a;->Q:Li0/Q;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-interface {v0}, Lo0/t0;->J0()V

    .line 25
    .line 26
    .line 27
    :cond_1
    return-void
.end method

.method public final P(Lv0/C;)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/a;->K:Lv0/g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Lv0/g;->p()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-static {p1, v0}, Lv0/A;->q(Lv0/C;I)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/a;->J:Ljava/lang/String;

    .line 16
    .line 17
    new-instance v1, Lu/b;

    .line 18
    .line 19
    invoke-direct {v1, p0}, Lu/b;-><init>(Landroidx/compose/foundation/a;)V

    .line 20
    .line 21
    .line 22
    invoke-static {p1, v0, v1}, Lv0/A;->h(Lv0/C;Ljava/lang/String;Lab/a;)V

    .line 23
    .line 24
    .line 25
    iget-boolean v0, p0, Landroidx/compose/foundation/a;->L:Z

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    iget-object v0, p0, Landroidx/compose/foundation/a;->O:Lu/k;

    .line 30
    .line 31
    invoke-virtual {v0, p1}, Lu/k;->P(Lv0/C;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    invoke-static {p1}, Lv0/A;->c(Lv0/C;)V

    .line 36
    .line 37
    .line 38
    :goto_0
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/a;->c2(Lv0/C;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public c2(Lv0/C;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final d1()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    return v0
.end method

.method public abstract e2()Li0/Q;
.end method

.method public g0()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/a;->I:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lu/a;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lu/a;-><init>(Landroidx/compose/foundation/a;)V

    .line 8
    .line 9
    .line 10
    invoke-static {p0, v0}, Lo0/i0;->a(Landroidx/compose/ui/e$c;Lab/a;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method protected final g2()V
    .locals 15

    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/a;->G:Lw/k;

    .line 2
    .line 3
    if-eqz v0, :cond_5

    .line 4
    .line 5
    iget-object v1, p0, Landroidx/compose/foundation/a;->S:Lw/n;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    new-instance v2, Lw/m;

    .line 10
    .line 11
    invoke-direct {v2, v1}, Lw/m;-><init>(Lw/n;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, v2}, Lw/k;->c(Lw/h;)Z

    .line 15
    .line 16
    .line 17
    :cond_0
    iget-object v1, p0, Landroidx/compose/foundation/a;->T:Lw/f;

    .line 18
    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    new-instance v2, Lw/g;

    .line 22
    .line 23
    invoke-direct {v2, v1}, Lw/g;-><init>(Lw/f;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {v0, v2}, Lw/k;->c(Lw/h;)Z

    .line 27
    .line 28
    .line 29
    :cond_1
    iget-object v1, p0, Landroidx/compose/foundation/a;->U:Lq/I;

    .line 30
    .line 31
    iget-object v2, v1, Lq/t;->c:[Ljava/lang/Object;

    .line 32
    .line 33
    iget-object v1, v1, Lq/t;->a:[J

    .line 34
    .line 35
    array-length v3, v1

    .line 36
    add-int/lit8 v3, v3, -0x2

    .line 37
    .line 38
    if-ltz v3, :cond_5

    .line 39
    .line 40
    const/4 v4, 0x0

    .line 41
    move v5, v4

    .line 42
    :goto_0
    aget-wide v6, v1, v5

    .line 43
    .line 44
    not-long v8, v6

    .line 45
    const/4 v10, 0x7

    .line 46
    shl-long/2addr v8, v10

    .line 47
    and-long/2addr v8, v6

    .line 48
    const-wide v10, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    and-long/2addr v8, v10

    .line 54
    cmp-long v8, v8, v10

    .line 55
    .line 56
    if-eqz v8, :cond_4

    .line 57
    .line 58
    sub-int v8, v5, v3

    .line 59
    .line 60
    not-int v8, v8

    .line 61
    ushr-int/lit8 v8, v8, 0x1f

    .line 62
    .line 63
    const/16 v9, 0x8

    .line 64
    .line 65
    rsub-int/lit8 v8, v8, 0x8

    .line 66
    .line 67
    move v10, v4

    .line 68
    :goto_1
    if-ge v10, v8, :cond_3

    .line 69
    .line 70
    const-wide/16 v11, 0xff

    .line 71
    .line 72
    and-long/2addr v11, v6

    .line 73
    const-wide/16 v13, 0x80

    .line 74
    .line 75
    cmp-long v11, v11, v13

    .line 76
    .line 77
    if-gez v11, :cond_2

    .line 78
    .line 79
    shl-int/lit8 v11, v5, 0x3

    .line 80
    .line 81
    add-int/2addr v11, v10

    .line 82
    aget-object v11, v2, v11

    .line 83
    .line 84
    check-cast v11, Lw/n;

    .line 85
    .line 86
    new-instance v12, Lw/m;

    .line 87
    .line 88
    invoke-direct {v12, v11}, Lw/m;-><init>(Lw/n;)V

    .line 89
    .line 90
    .line 91
    invoke-interface {v0, v12}, Lw/k;->c(Lw/h;)Z

    .line 92
    .line 93
    .line 94
    :cond_2
    shr-long/2addr v6, v9

    .line 95
    add-int/lit8 v10, v10, 0x1

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_3
    if-ne v8, v9, :cond_5

    .line 99
    .line 100
    :cond_4
    if-eq v5, v3, :cond_5

    .line 101
    .line 102
    add-int/lit8 v5, v5, 0x1

    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_5
    const/4 v0, 0x0

    .line 106
    iput-object v0, p0, Landroidx/compose/foundation/a;->S:Lw/n;

    .line 107
    .line 108
    iput-object v0, p0, Landroidx/compose/foundation/a;->T:Lw/f;

    .line 109
    .line 110
    iget-object v0, p0, Landroidx/compose/foundation/a;->U:Lq/I;

    .line 111
    .line 112
    invoke-virtual {v0}, Lq/I;->g()V

    .line 113
    .line 114
    .line 115
    return-void
.end method

.method protected final j2()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/a;->L:Z

    .line 2
    .line 3
    return v0
.end method

.method protected final k2()Lab/a;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/a;->M:Lab/a;

    .line 2
    .line 3
    return-object v0
.end method

.method protected final l2(Lv/t;JLQa/e;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v4, p0, Landroidx/compose/foundation/a;->G:Lw/k;

    .line 2
    .line 3
    if-eqz v4, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroidx/compose/foundation/a$e;

    .line 6
    .line 7
    const/4 v6, 0x0

    .line 8
    move-object v5, p0

    .line 9
    move-object v1, p1

    .line 10
    move-wide v2, p2

    .line 11
    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/a$e;-><init>(Lv/t;JLw/k;Landroidx/compose/foundation/a;LQa/e;)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0, p4}, Lxc/O;->e(Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    if-ne p1, p2, :cond_0

    .line 23
    .line 24
    return-object p1

    .line 25
    :cond_0
    sget-object p1, LMa/D;->a:LMa/D;

    .line 26
    .line 27
    return-object p1
.end method

.method protected final m2()V
    .locals 9

    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/a;->G:Lw/k;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-object v1, p0, Landroidx/compose/foundation/a;->Y:Lxc/w0;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-interface {v1}, Lxc/w0;->b()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const/4 v3, 0x1

    .line 15
    if-ne v1, v3, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Landroidx/compose/foundation/a;->Y:Lxc/w0;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-static {v0, v2, v3, v2}, Lxc/w0$a;->a(Lxc/w0;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object v1, p0, Landroidx/compose/foundation/a;->S:Lw/n;

    .line 26
    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    invoke-virtual {p0}, Landroidx/compose/ui/e$c;->m1()Lxc/N;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    new-instance v6, Landroidx/compose/foundation/a$f;

    .line 34
    .line 35
    invoke-direct {v6, v1, v0, v2}, Landroidx/compose/foundation/a$f;-><init>(Lw/n;Lw/k;LQa/e;)V

    .line 36
    .line 37
    .line 38
    const/4 v7, 0x3

    .line 39
    const/4 v8, 0x0

    .line 40
    const/4 v4, 0x0

    .line 41
    const/4 v5, 0x0

    .line 42
    invoke-static/range {v3 .. v8}, Lxc/i;->d(Lxc/N;LQa/i;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxc/w0;

    .line 43
    .line 44
    .line 45
    :cond_1
    :goto_0
    iput-object v2, p0, Landroidx/compose/foundation/a;->S:Lw/n;

    .line 46
    .line 47
    :cond_2
    return-void
.end method

.method protected final n2(J)V
    .locals 13

    .line 1
    iget-object v4, p0, Landroidx/compose/foundation/a;->G:Lw/k;

    .line 2
    .line 3
    if-eqz v4, :cond_2

    .line 4
    .line 5
    iget-object v0, p0, Landroidx/compose/foundation/a;->Y:Lxc/w0;

    .line 6
    .line 7
    const/4 v6, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-interface {v0}, Lxc/w0;->b()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x1

    .line 15
    if-ne v0, v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/compose/ui/e$c;->m1()Lxc/N;

    .line 18
    .line 19
    .line 20
    move-result-object v7

    .line 21
    new-instance v0, Landroidx/compose/foundation/a$g;

    .line 22
    .line 23
    const/4 v5, 0x0

    .line 24
    move-object v1, p0

    .line 25
    move-wide v2, p1

    .line 26
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/a$g;-><init>(Landroidx/compose/foundation/a;JLw/k;LQa/e;)V

    .line 27
    .line 28
    .line 29
    const/4 v11, 0x3

    .line 30
    const/4 v12, 0x0

    .line 31
    const/4 v8, 0x0

    .line 32
    const/4 v9, 0x0

    .line 33
    move-object v10, v0

    .line 34
    invoke-static/range {v7 .. v12}, Lxc/i;->d(Lxc/N;LQa/i;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxc/w0;

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    move-object v1, p0

    .line 39
    iget-object p1, v1, Landroidx/compose/foundation/a;->S:Lw/n;

    .line 40
    .line 41
    if-eqz p1, :cond_1

    .line 42
    .line 43
    invoke-virtual {p0}, Landroidx/compose/ui/e$c;->m1()Lxc/N;

    .line 44
    .line 45
    .line 46
    move-result-object v7

    .line 47
    new-instance v10, Landroidx/compose/foundation/a$h;

    .line 48
    .line 49
    invoke-direct {v10, p1, v4, v6}, Landroidx/compose/foundation/a$h;-><init>(Lw/n;Lw/k;LQa/e;)V

    .line 50
    .line 51
    .line 52
    const/4 v11, 0x3

    .line 53
    const/4 v12, 0x0

    .line 54
    const/4 v8, 0x0

    .line 55
    const/4 v9, 0x0

    .line 56
    invoke-static/range {v7 .. v12}, Lxc/i;->d(Lxc/N;LQa/i;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxc/w0;

    .line 57
    .line 58
    .line 59
    :cond_1
    :goto_0
    iput-object v6, v1, Landroidx/compose/foundation/a;->S:Lw/n;

    .line 60
    .line 61
    return-void

    .line 62
    :cond_2
    move-object v1, p0

    .line 63
    return-void
.end method

.method protected final o2(J)V
    .locals 9

    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/a;->G:Lw/k;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    new-instance v1, Lw/n;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p1, p2, v2}, Lw/n;-><init>(JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Landroidx/compose/foundation/a;->f2()Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/compose/ui/e$c;->m1()Lxc/N;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    new-instance v6, Landroidx/compose/foundation/a$i;

    .line 22
    .line 23
    invoke-direct {v6, v0, v1, p0, v2}, Landroidx/compose/foundation/a$i;-><init>(Lw/k;Lw/n;Landroidx/compose/foundation/a;LQa/e;)V

    .line 24
    .line 25
    .line 26
    const/4 v7, 0x3

    .line 27
    const/4 v8, 0x0

    .line 28
    const/4 v4, 0x0

    .line 29
    const/4 v5, 0x0

    .line 30
    invoke-static/range {v3 .. v8}, Lxc/i;->d(Lxc/N;LQa/i;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxc/w0;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, Landroidx/compose/foundation/a;->Y:Lxc/w0;

    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    iput-object v1, p0, Landroidx/compose/foundation/a;->S:Lw/n;

    .line 38
    .line 39
    move-object p1, v0

    .line 40
    invoke-virtual {p0}, Landroidx/compose/ui/e$c;->m1()Lxc/N;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    new-instance v3, Landroidx/compose/foundation/a$j;

    .line 45
    .line 46
    invoke-direct {v3, p1, v1, v2}, Landroidx/compose/foundation/a$j;-><init>(Lw/k;Lw/n;LQa/e;)V

    .line 47
    .line 48
    .line 49
    const/4 v4, 0x3

    .line 50
    const/4 v5, 0x0

    .line 51
    const/4 v1, 0x0

    .line 52
    const/4 v2, 0x0

    .line 53
    invoke-static/range {v0 .. v5}, Lxc/i;->d(Lxc/N;LQa/i;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxc/w0;

    .line 54
    .line 55
    .line 56
    :cond_1
    return-void
.end method

.method protected q2()V
    .locals 0

    .line 1
    return-void
.end method

.method public final r1()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/a;->N:Z

    .line 2
    .line 3
    return v0
.end method

.method protected abstract r2(Landroid/view/KeyEvent;)Z
.end method

.method public final s0(Landroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    return p1
.end method

.method protected abstract s2(Landroid/view/KeyEvent;)Z
.end method

.method public final w1()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/a;->g0()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Landroidx/compose/foundation/a;->X:Z

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    invoke-direct {p0}, Landroidx/compose/foundation/a;->p2()V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-boolean v0, p0, Landroidx/compose/foundation/a;->L:Z

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget-object v0, p0, Landroidx/compose/foundation/a;->O:Lu/k;

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Lo0/m;->M1(Lo0/j;)Lo0/j;

    .line 18
    .line 19
    .line 20
    :cond_1
    return-void
.end method

.method protected final w2()LMa/D;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/a;->Q:Li0/Q;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Li0/Q;->r0()V

    .line 6
    .line 7
    .line 8
    sget-object v0, LMa/D;->a:LMa/D;

    .line 9
    .line 10
    return-object v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return-object v0
.end method

.method public final x1()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/a;->g2()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Landroidx/compose/foundation/a;->W:Lw/k;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iput-object v1, p0, Landroidx/compose/foundation/a;->G:Lw/k;

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/a;->R:Lo0/j;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Lo0/m;->P1(Lo0/j;)V

    .line 16
    .line 17
    .line 18
    :cond_1
    iput-object v1, p0, Landroidx/compose/foundation/a;->R:Lo0/j;

    .line 19
    .line 20
    return-void
.end method

.method protected final y2(Lw/k;Lu/p;ZZLjava/lang/String;Lv0/g;Lab/a;)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/a;->W:Lw/k;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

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
    invoke-virtual {p0}, Landroidx/compose/foundation/a;->g2()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Landroidx/compose/foundation/a;->W:Lw/k;

    .line 14
    .line 15
    iput-object p1, p0, Landroidx/compose/foundation/a;->G:Lw/k;

    .line 16
    .line 17
    move p1, v1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    :goto_0
    iget-object v0, p0, Landroidx/compose/foundation/a;->H:Lu/p;

    .line 21
    .line 22
    invoke-static {v0, p2}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    iput-object p2, p0, Landroidx/compose/foundation/a;->H:Lu/p;

    .line 29
    .line 30
    move p1, v1

    .line 31
    :cond_1
    iget-boolean p2, p0, Landroidx/compose/foundation/a;->I:Z

    .line 32
    .line 33
    if-eq p2, p3, :cond_3

    .line 34
    .line 35
    iput-boolean p3, p0, Landroidx/compose/foundation/a;->I:Z

    .line 36
    .line 37
    if-eqz p3, :cond_2

    .line 38
    .line 39
    invoke-virtual {p0}, Landroidx/compose/foundation/a;->g0()V

    .line 40
    .line 41
    .line 42
    :cond_2
    move p1, v1

    .line 43
    :cond_3
    iget-boolean p2, p0, Landroidx/compose/foundation/a;->L:Z

    .line 44
    .line 45
    if-eq p2, p4, :cond_5

    .line 46
    .line 47
    if-eqz p4, :cond_4

    .line 48
    .line 49
    iget-object p2, p0, Landroidx/compose/foundation/a;->O:Lu/k;

    .line 50
    .line 51
    invoke-virtual {p0, p2}, Lo0/m;->M1(Lo0/j;)Lo0/j;

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_4
    iget-object p2, p0, Landroidx/compose/foundation/a;->O:Lu/k;

    .line 56
    .line 57
    invoke-virtual {p0, p2}, Lo0/m;->P1(Lo0/j;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0}, Landroidx/compose/foundation/a;->g2()V

    .line 61
    .line 62
    .line 63
    :goto_1
    invoke-static {p0}, Lo0/y0;->b(Lo0/x0;)V

    .line 64
    .line 65
    .line 66
    iput-boolean p4, p0, Landroidx/compose/foundation/a;->L:Z

    .line 67
    .line 68
    :cond_5
    iget-object p2, p0, Landroidx/compose/foundation/a;->J:Ljava/lang/String;

    .line 69
    .line 70
    invoke-static {p2, p5}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result p2

    .line 74
    if-nez p2, :cond_6

    .line 75
    .line 76
    iput-object p5, p0, Landroidx/compose/foundation/a;->J:Ljava/lang/String;

    .line 77
    .line 78
    invoke-static {p0}, Lo0/y0;->b(Lo0/x0;)V

    .line 79
    .line 80
    .line 81
    :cond_6
    iget-object p2, p0, Landroidx/compose/foundation/a;->K:Lv0/g;

    .line 82
    .line 83
    invoke-static {p2, p6}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result p2

    .line 87
    if-nez p2, :cond_7

    .line 88
    .line 89
    iput-object p6, p0, Landroidx/compose/foundation/a;->K:Lv0/g;

    .line 90
    .line 91
    invoke-static {p0}, Lo0/y0;->b(Lo0/x0;)V

    .line 92
    .line 93
    .line 94
    :cond_7
    iput-object p7, p0, Landroidx/compose/foundation/a;->M:Lab/a;

    .line 95
    .line 96
    iget-boolean p2, p0, Landroidx/compose/foundation/a;->X:Z

    .line 97
    .line 98
    invoke-direct {p0}, Landroidx/compose/foundation/a;->x2()Z

    .line 99
    .line 100
    .line 101
    move-result p3

    .line 102
    if-eq p2, p3, :cond_8

    .line 103
    .line 104
    invoke-direct {p0}, Landroidx/compose/foundation/a;->x2()Z

    .line 105
    .line 106
    .line 107
    move-result p2

    .line 108
    iput-boolean p2, p0, Landroidx/compose/foundation/a;->X:Z

    .line 109
    .line 110
    if-nez p2, :cond_8

    .line 111
    .line 112
    iget-object p2, p0, Landroidx/compose/foundation/a;->R:Lo0/j;

    .line 113
    .line 114
    if-nez p2, :cond_8

    .line 115
    .line 116
    goto :goto_2

    .line 117
    :cond_8
    move v1, p1

    .line 118
    :goto_2
    if-eqz v1, :cond_9

    .line 119
    .line 120
    invoke-direct {p0}, Landroidx/compose/foundation/a;->v2()V

    .line 121
    .line 122
    .line 123
    :cond_9
    iget-object p1, p0, Landroidx/compose/foundation/a;->O:Lu/k;

    .line 124
    .line 125
    iget-object p2, p0, Landroidx/compose/foundation/a;->G:Lw/k;

    .line 126
    .line 127
    invoke-virtual {p1, p2}, Lu/k;->f2(Lw/k;)V

    .line 128
    .line 129
    .line 130
    return-void
.end method
