.class public abstract Lv/j;
.super Lo0/m;
.source "SourceFile"

# interfaces
.implements Lo0/t0;


# instance fields
.field private G:Lv/s;

.field private H:Lkotlin/jvm/functions/Function1;

.field private I:Z

.field private J:Lw/k;

.field private final K:Lkotlin/jvm/functions/Function1;

.field private L:Lzc/g;

.field private M:Lw/b;

.field private N:Z

.field private O:J

.field private P:Li0/Q;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/functions/Function1;ZLw/k;Lv/s;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lo0/m;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p4, p0, Lv/j;->G:Lv/s;

    .line 5
    .line 6
    iput-object p1, p0, Lv/j;->H:Lkotlin/jvm/functions/Function1;

    .line 7
    .line 8
    iput-boolean p2, p0, Lv/j;->I:Z

    .line 9
    .line 10
    iput-object p3, p0, Lv/j;->J:Lw/k;

    .line 11
    .line 12
    new-instance p1, Lv/d;

    .line 13
    .line 14
    invoke-direct {p1, p0}, Lv/d;-><init>(Lv/j;)V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, Lv/j;->K:Lkotlin/jvm/functions/Function1;

    .line 18
    .line 19
    sget-object p1, LZ/e;->b:LZ/e$a;

    .line 20
    .line 21
    invoke-virtual {p1}, LZ/e$a;->c()J

    .line 22
    .line 23
    .line 24
    move-result-wide p1

    .line 25
    iput-wide p1, p0, Lv/j;->O:J

    .line 26
    .line 27
    return-void
.end method

.method public static synthetic S1(Lv/j;Li0/C;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lv/j;->T1(Lv/j;Li0/C;)Z

    move-result p0

    return p0
.end method

.method private static final T1(Lv/j;Li0/C;)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lv/j;->H:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public static final synthetic U1(Lv/j;)Lzc/g;
    .locals 0

    .line 1
    iget-object p0, p0, Lv/j;->L:Lzc/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic V1(Lv/j;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lv/j;->O:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static final synthetic W1(Lv/j;)Lv/s;
    .locals 0

    .line 1
    iget-object p0, p0, Lv/j;->G:Lv/s;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic X1(Lv/j;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lv/j;->N:Z

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic Y1(Lv/j;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lv/j;->k2(LQa/e;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic Z1(Lv/j;Lv/b$c;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lv/j;->l2(Lv/b$c;LQa/e;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic a2(Lv/j;Lv/b$d;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lv/j;->m2(Lv/b$d;LQa/e;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b2(Lv/j;Lzc/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv/j;->L:Lzc/g;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic c2(Lv/j;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lv/j;->O:J

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic d2(Lv/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lv/j;->o2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final h2()Li0/Q;
    .locals 1

    .line 1
    new-instance v0, Lv/j$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lv/j$a;-><init>(Lv/j;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Li0/O;->a(Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Li0/Q;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method private final k2(LQa/e;)Ljava/lang/Object;
    .locals 5

    .line 1
    instance-of v0, p1, Lv/j$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lv/j$b;

    .line 7
    .line 8
    iget v1, v0, Lv/j$b;->v:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lv/j$b;->v:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lv/j$b;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lv/j$b;-><init>(Lv/j;LQa/e;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lv/j$b;->t:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lv/j$b;->v:I

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v3, :cond_1

    .line 37
    .line 38
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p1

    .line 50
    :cond_2
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    iget-object p1, p0, Lv/j;->M:Lw/b;

    .line 54
    .line 55
    if-eqz p1, :cond_4

    .line 56
    .line 57
    iget-object v2, p0, Lv/j;->J:Lw/k;

    .line 58
    .line 59
    if-eqz v2, :cond_3

    .line 60
    .line 61
    new-instance v4, Lw/a;

    .line 62
    .line 63
    invoke-direct {v4, p1}, Lw/a;-><init>(Lw/b;)V

    .line 64
    .line 65
    .line 66
    iput v3, v0, Lv/j$b;->v:I

    .line 67
    .line 68
    invoke-interface {v2, v4, v0}, Lw/k;->a(Lw/h;LQa/e;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    if-ne p1, v1, :cond_3

    .line 73
    .line 74
    return-object v1

    .line 75
    :cond_3
    :goto_1
    const/4 p1, 0x0

    .line 76
    iput-object p1, p0, Lv/j;->M:Lw/b;

    .line 77
    .line 78
    :cond_4
    sget-object p1, LK0/y;->a:LK0/y$a;

    .line 79
    .line 80
    invoke-virtual {p1}, LK0/y$a;->a()J

    .line 81
    .line 82
    .line 83
    move-result-wide v0

    .line 84
    invoke-virtual {p0, v0, v1}, Lv/j;->j2(J)V

    .line 85
    .line 86
    .line 87
    sget-object p1, LMa/D;->a:LMa/D;

    .line 88
    .line 89
    return-object p1
.end method

.method private final l2(Lv/b$c;LQa/e;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p2, Lv/j$c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lv/j$c;

    .line 7
    .line 8
    iget v1, v0, Lv/j$c;->x:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lv/j$c;->x:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lv/j$c;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lv/j$c;-><init>(Lv/j;LQa/e;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lv/j$c;->v:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lv/j$c;->x:I

    .line 32
    .line 33
    const/4 v3, 0x2

    .line 34
    const/4 v4, 0x1

    .line 35
    if-eqz v2, :cond_3

    .line 36
    .line 37
    if-eq v2, v4, :cond_2

    .line 38
    .line 39
    if-ne v2, v3, :cond_1

    .line 40
    .line 41
    iget-object p1, v0, Lv/j$c;->u:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p1, Lw/b;

    .line 44
    .line 45
    iget-object v0, v0, Lv/j$c;->t:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v0, Lv/b$c;

    .line 48
    .line 49
    invoke-static {p2}, LMa/r;->b(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    goto :goto_3

    .line 53
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 54
    .line 55
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 56
    .line 57
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw p1

    .line 61
    :cond_2
    iget-object p1, v0, Lv/j$c;->t:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast p1, Lv/b$c;

    .line 64
    .line 65
    invoke-static {p2}, LMa/r;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_3
    invoke-static {p2}, LMa/r;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    iget-object p2, p0, Lv/j;->M:Lw/b;

    .line 73
    .line 74
    if-eqz p2, :cond_4

    .line 75
    .line 76
    iget-object v2, p0, Lv/j;->J:Lw/k;

    .line 77
    .line 78
    if-eqz v2, :cond_4

    .line 79
    .line 80
    new-instance v5, Lw/a;

    .line 81
    .line 82
    invoke-direct {v5, p2}, Lw/a;-><init>(Lw/b;)V

    .line 83
    .line 84
    .line 85
    iput-object p1, v0, Lv/j$c;->t:Ljava/lang/Object;

    .line 86
    .line 87
    iput v4, v0, Lv/j$c;->x:I

    .line 88
    .line 89
    invoke-interface {v2, v5, v0}, Lw/k;->a(Lw/h;LQa/e;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    if-ne p2, v1, :cond_4

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_4
    :goto_1
    new-instance p2, Lw/b;

    .line 97
    .line 98
    invoke-direct {p2}, Lw/b;-><init>()V

    .line 99
    .line 100
    .line 101
    iget-object v2, p0, Lv/j;->J:Lw/k;

    .line 102
    .line 103
    if-eqz v2, :cond_6

    .line 104
    .line 105
    iput-object p1, v0, Lv/j$c;->t:Ljava/lang/Object;

    .line 106
    .line 107
    iput-object p2, v0, Lv/j$c;->u:Ljava/lang/Object;

    .line 108
    .line 109
    iput v3, v0, Lv/j$c;->x:I

    .line 110
    .line 111
    invoke-interface {v2, p2, v0}, Lw/k;->a(Lw/h;LQa/e;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    if-ne v0, v1, :cond_5

    .line 116
    .line 117
    :goto_2
    return-object v1

    .line 118
    :cond_5
    move-object v0, p1

    .line 119
    move-object p1, p2

    .line 120
    :goto_3
    move-object p2, p1

    .line 121
    move-object p1, v0

    .line 122
    :cond_6
    iput-object p2, p0, Lv/j;->M:Lw/b;

    .line 123
    .line 124
    invoke-virtual {p1}, Lv/b$c;->a()J

    .line 125
    .line 126
    .line 127
    move-result-wide p1

    .line 128
    invoke-virtual {p0, p1, p2}, Lv/j;->i2(J)V

    .line 129
    .line 130
    .line 131
    sget-object p1, LMa/D;->a:LMa/D;

    .line 132
    .line 133
    return-object p1
.end method

.method private final m2(Lv/b$d;LQa/e;)Ljava/lang/Object;
    .locals 5

    .line 1
    instance-of v0, p2, Lv/j$d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lv/j$d;

    .line 7
    .line 8
    iget v1, v0, Lv/j$d;->w:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lv/j$d;->w:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lv/j$d;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lv/j$d;-><init>(Lv/j;LQa/e;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lv/j$d;->u:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lv/j$d;->w:I

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v3, :cond_1

    .line 37
    .line 38
    iget-object p1, v0, Lv/j$d;->t:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p1, Lv/b$d;

    .line 41
    .line 42
    invoke-static {p2}, LMa/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p1

    .line 54
    :cond_2
    invoke-static {p2}, LMa/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iget-object p2, p0, Lv/j;->M:Lw/b;

    .line 58
    .line 59
    if-eqz p2, :cond_4

    .line 60
    .line 61
    iget-object v2, p0, Lv/j;->J:Lw/k;

    .line 62
    .line 63
    if-eqz v2, :cond_3

    .line 64
    .line 65
    new-instance v4, Lw/c;

    .line 66
    .line 67
    invoke-direct {v4, p2}, Lw/c;-><init>(Lw/b;)V

    .line 68
    .line 69
    .line 70
    iput-object p1, v0, Lv/j$d;->t:Ljava/lang/Object;

    .line 71
    .line 72
    iput v3, v0, Lv/j$d;->w:I

    .line 73
    .line 74
    invoke-interface {v2, v4, v0}, Lw/k;->a(Lw/h;LQa/e;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    if-ne p2, v1, :cond_3

    .line 79
    .line 80
    return-object v1

    .line 81
    :cond_3
    :goto_1
    const/4 p2, 0x0

    .line 82
    iput-object p2, p0, Lv/j;->M:Lw/b;

    .line 83
    .line 84
    :cond_4
    invoke-virtual {p1}, Lv/b$d;->a()J

    .line 85
    .line 86
    .line 87
    move-result-wide p1

    .line 88
    invoke-virtual {p0, p1, p2}, Lv/j;->j2(J)V

    .line 89
    .line 90
    .line 91
    sget-object p1, LMa/D;->a:LMa/D;

    .line 92
    .line 93
    return-object p1
.end method

.method private final o2()V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lv/j;->N:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/compose/ui/e$c;->m1()Lxc/N;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    new-instance v4, Lv/j$e;

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-direct {v4, p0, v0}, Lv/j$e;-><init>(Lv/j;LQa/e;)V

    .line 12
    .line 13
    .line 14
    const/4 v5, 0x3

    .line 15
    const/4 v6, 0x0

    .line 16
    const/4 v2, 0x0

    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-static/range {v1 .. v6}, Lxc/i;->d(Lxc/N;LQa/i;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxc/w0;

    .line 19
    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public I0(Li0/q;Li0/s;J)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lv/j;->I:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lv/j;->P:Li0/Q;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-direct {p0}, Lv/j;->h2()Li0/Q;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p0, v0}, Lo0/m;->M1(Lo0/j;)Lo0/j;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Li0/Q;

    .line 18
    .line 19
    iput-object v0, p0, Lv/j;->P:Li0/Q;

    .line 20
    .line 21
    :cond_0
    iget-object v0, p0, Lv/j;->P:Li0/Q;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-interface {v0, p1, p2, p3, p4}, Lo0/t0;->I0(Li0/q;Li0/s;J)V

    .line 26
    .line 27
    .line 28
    :cond_1
    return-void
.end method

.method public J0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lv/j;->P:Li0/Q;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lo0/t0;->J0()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final e2()V
    .locals 3

    .line 1
    iget-object v0, p0, Lv/j;->M:Lw/b;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v1, p0, Lv/j;->J:Lw/k;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    new-instance v2, Lw/a;

    .line 10
    .line 11
    invoke-direct {v2, v0}, Lw/a;-><init>(Lw/b;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v1, v2}, Lw/k;->c(Lw/h;)Z

    .line 15
    .line 16
    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    iput-object v0, p0, Lv/j;->M:Lw/b;

    .line 19
    .line 20
    :cond_1
    return-void
.end method

.method public abstract f2(Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;
.end method

.method protected final g2()Lkotlin/jvm/functions/Function1;
    .locals 1

    .line 1
    iget-object v0, p0, Lv/j;->H:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract i2(J)V
.end method

.method public abstract j2(J)V
.end method

.method public abstract n2()Z
.end method

.method public final p2(Lkotlin/jvm/functions/Function1;ZLw/k;Lv/s;Z)V
    .locals 1

    .line 1
    iput-object p1, p0, Lv/j;->H:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    iget-boolean p1, p0, Lv/j;->I:Z

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    if-eq p1, p2, :cond_2

    .line 7
    .line 8
    iput-boolean p2, p0, Lv/j;->I:Z

    .line 9
    .line 10
    if-nez p2, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Lv/j;->e2()V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lv/j;->P:Li0/Q;

    .line 16
    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Lo0/m;->P1(Lo0/j;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    iput-object p1, p0, Lv/j;->P:Li0/Q;

    .line 24
    .line 25
    :cond_1
    move p5, v0

    .line 26
    :cond_2
    iget-object p1, p0, Lv/j;->J:Lw/k;

    .line 27
    .line 28
    invoke-static {p1, p3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-nez p1, :cond_3

    .line 33
    .line 34
    invoke-virtual {p0}, Lv/j;->e2()V

    .line 35
    .line 36
    .line 37
    iput-object p3, p0, Lv/j;->J:Lw/k;

    .line 38
    .line 39
    :cond_3
    iget-object p1, p0, Lv/j;->G:Lv/s;

    .line 40
    .line 41
    if-eq p1, p4, :cond_4

    .line 42
    .line 43
    iput-object p4, p0, Lv/j;->G:Lv/s;

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_4
    move v0, p5

    .line 47
    :goto_0
    if-eqz v0, :cond_5

    .line 48
    .line 49
    iget-object p1, p0, Lv/j;->P:Li0/Q;

    .line 50
    .line 51
    if-eqz p1, :cond_5

    .line 52
    .line 53
    invoke-interface {p1}, Li0/Q;->r0()V

    .line 54
    .line 55
    .line 56
    :cond_5
    return-void
.end method

.method public x1()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lv/j;->N:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Lv/j;->e2()V

    .line 5
    .line 6
    .line 7
    sget-object v0, LZ/e;->b:LZ/e$a;

    .line 8
    .line 9
    invoke-virtual {v0}, LZ/e$a;->c()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    iput-wide v0, p0, Lv/j;->O:J

    .line 14
    .line 15
    return-void
.end method
