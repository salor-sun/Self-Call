.class final Lv/j$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/compose/ui/input/pointer/PointerInputEventHandler;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv/j;->h2()Li0/Q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic a:Lv/j;


# direct methods
.method constructor <init>(Lv/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv/j$a;->a:Lv/j;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lj0/d;Li0/J;Lv/j;Li0/C;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lv/j$a;->g(Lj0/d;Li0/J;Lv/j;Li0/C;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic b(Lv/j;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lv/j$a;->i(Lv/j;)Z

    move-result p0

    return p0
.end method

.method public static synthetic c(Lv/j;Lbb/C;Lj0/d;Li0/C;LZ/e;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lv/j$a;->j(Lv/j;Lbb/C;Lj0/d;Li0/C;LZ/e;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic d(Lv/j;Lj0/d;Li0/C;Li0/C;LZ/e;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lv/j$a;->f(Lv/j;Lj0/d;Li0/C;Li0/C;LZ/e;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic e(Lv/j;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0}, Lv/j$a;->h(Lv/j;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method private static final f(Lv/j;Lj0/d;Li0/C;Li0/C;LZ/e;)LMa/D;
    .locals 3

    .line 1
    sget-object v0, LZ/e;->b:LZ/e$a;

    .line 2
    .line 3
    invoke-virtual {v0}, LZ/e$a;->c()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    invoke-static {p0, v0, v1}, Lv/j;->c2(Lv/j;J)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lv/j;->g2()Lkotlin/jvm/functions/Function1;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0, p2}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Ljava/lang/Boolean;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    invoke-static {p0}, Lv/j;->X1(Lv/j;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    const/4 v1, 0x0

    .line 31
    if-nez v0, :cond_1

    .line 32
    .line 33
    invoke-static {p0}, Lv/j;->U1(Lv/j;)Lzc/g;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-nez v0, :cond_0

    .line 38
    .line 39
    const v0, 0x7fffffff

    .line 40
    .line 41
    .line 42
    const/4 v2, 0x6

    .line 43
    invoke-static {v0, v1, v1, v2, v1}, Lzc/j;->b(ILzc/a;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lzc/g;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-static {p0, v0}, Lv/j;->b2(Lv/j;Lzc/g;)V

    .line 48
    .line 49
    .line 50
    :cond_0
    invoke-static {p0}, Lv/j;->d2(Lv/j;)V

    .line 51
    .line 52
    .line 53
    :cond_1
    invoke-static {p1, p2}, Lj0/e;->c(Lj0/d;Li0/C;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p3}, Li0/C;->h()J

    .line 57
    .line 58
    .line 59
    move-result-wide p1

    .line 60
    invoke-virtual {p4}, LZ/e;->t()J

    .line 61
    .line 62
    .line 63
    move-result-wide p3

    .line 64
    invoke-static {p1, p2, p3, p4}, LZ/e;->p(JJ)J

    .line 65
    .line 66
    .line 67
    move-result-wide p1

    .line 68
    invoke-static {p0}, Lv/j;->U1(Lv/j;)Lzc/g;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    if-eqz p0, :cond_2

    .line 73
    .line 74
    new-instance p3, Lv/b$c;

    .line 75
    .line 76
    invoke-direct {p3, p1, p2, v1}, Lv/b$c;-><init>(JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 77
    .line 78
    .line 79
    invoke-interface {p0, p3}, Lzc/w;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    invoke-static {p0}, Lzc/k;->b(Ljava/lang/Object;)Lzc/k;

    .line 84
    .line 85
    .line 86
    :cond_2
    sget-object p0, LMa/D;->a:LMa/D;

    .line 87
    .line 88
    return-object p0
.end method

.method private static final g(Lj0/d;Li0/J;Lv/j;Li0/C;)LMa/D;
    .locals 2

    .line 1
    invoke-static {p0, p3}, Lj0/e;->c(Lj0/d;Li0/C;)V

    .line 2
    .line 3
    .line 4
    invoke-interface {p1}, Li0/J;->getViewConfiguration()Landroidx/compose/ui/platform/d1;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-interface {p1}, Landroidx/compose/ui/platform/d1;->e()F

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    invoke-static {p1, p1}, LK0/z;->a(FF)J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    invoke-virtual {p0, v0, v1}, Lj0/d;->b(J)J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    invoke-virtual {p0}, Lj0/d;->e()V

    .line 21
    .line 22
    .line 23
    invoke-static {p2}, Lv/j;->U1(Lv/j;)Lzc/g;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    if-eqz p0, :cond_0

    .line 28
    .line 29
    new-instance p1, Lv/b$d;

    .line 30
    .line 31
    invoke-static {v0, v1}, Lv/m;->f(J)J

    .line 32
    .line 33
    .line 34
    move-result-wide p2

    .line 35
    const/4 v0, 0x0

    .line 36
    invoke-direct {p1, p2, p3, v0}, Lv/b$d;-><init>(JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 37
    .line 38
    .line 39
    invoke-interface {p0, p1}, Lzc/w;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-static {p0}, Lzc/k;->b(Ljava/lang/Object;)Lzc/k;

    .line 44
    .line 45
    .line 46
    :cond_0
    sget-object p0, LMa/D;->a:LMa/D;

    .line 47
    .line 48
    return-object p0
.end method

.method private static final h(Lv/j;)LMa/D;
    .locals 1

    .line 1
    invoke-static {p0}, Lv/j;->U1(Lv/j;)Lzc/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    sget-object v0, Lv/b$a;->a:Lv/b$a;

    .line 8
    .line 9
    invoke-interface {p0, v0}, Lzc/w;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-static {p0}, Lzc/k;->b(Ljava/lang/Object;)Lzc/k;

    .line 14
    .line 15
    .line 16
    :cond_0
    sget-object p0, LMa/D;->a:LMa/D;

    .line 17
    .line 18
    return-object p0
.end method

.method private static final i(Lv/j;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lv/j;->n2()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    xor-int/lit8 p0, p0, 0x1

    .line 6
    .line 7
    return p0
.end method

.method private static final j(Lv/j;Lbb/C;Lj0/d;Li0/C;LZ/e;)LMa/D;
    .locals 6

    .line 1
    sget-boolean v0, Lu/h;->i:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-static {p0}, Lo0/k;->k(Lo0/j;)Lm0/i;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lm0/j;->f(Lm0/i;)J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    iget-wide v2, p1, Lbb/C;->q:J

    .line 14
    .line 15
    invoke-static {v0, v1, v2, v3}, LZ/e;->j(JJ)Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-nez v2, :cond_0

    .line 20
    .line 21
    iget-wide v2, p1, Lbb/C;->q:J

    .line 22
    .line 23
    invoke-static {v0, v1, v2, v3}, LZ/e;->p(JJ)J

    .line 24
    .line 25
    .line 26
    move-result-wide v2

    .line 27
    invoke-static {p0}, Lv/j;->V1(Lv/j;)J

    .line 28
    .line 29
    .line 30
    move-result-wide v4

    .line 31
    invoke-static {v4, v5, v2, v3}, LZ/e;->q(JJ)J

    .line 32
    .line 33
    .line 34
    move-result-wide v2

    .line 35
    invoke-static {p0, v2, v3}, Lv/j;->c2(Lv/j;J)V

    .line 36
    .line 37
    .line 38
    :cond_0
    iput-wide v0, p1, Lbb/C;->q:J

    .line 39
    .line 40
    :cond_1
    invoke-static {p0}, Lv/j;->V1(Lv/j;)J

    .line 41
    .line 42
    .line 43
    move-result-wide v0

    .line 44
    invoke-static {p2, p3, v0, v1}, Lj0/e;->d(Lj0/d;Li0/C;J)V

    .line 45
    .line 46
    .line 47
    invoke-static {p0}, Lv/j;->U1(Lv/j;)Lzc/g;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    if-eqz p0, :cond_2

    .line 52
    .line 53
    new-instance p1, Lv/b$b;

    .line 54
    .line 55
    invoke-virtual {p4}, LZ/e;->t()J

    .line 56
    .line 57
    .line 58
    move-result-wide p2

    .line 59
    const/4 p4, 0x0

    .line 60
    invoke-direct {p1, p2, p3, p4}, Lv/b$b;-><init>(JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 61
    .line 62
    .line 63
    invoke-interface {p0, p1}, Lzc/w;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-static {p0}, Lzc/k;->b(Ljava/lang/Object;)Lzc/k;

    .line 68
    .line 69
    .line 70
    :cond_2
    sget-object p0, LMa/D;->a:LMa/D;

    .line 71
    .line 72
    return-object p0
.end method


# virtual methods
.method public final invoke(Li0/J;LQa/e;)Ljava/lang/Object;
    .locals 12

    .line 1
    new-instance v0, Lj0/d;

    .line 2
    .line 3
    invoke-direct {v0}, Lj0/d;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lbb/C;

    .line 7
    .line 8
    invoke-direct {v1}, Lbb/C;-><init>()V

    .line 9
    .line 10
    .line 11
    sget-boolean v2, Lu/h;->i:Z

    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    iget-object v2, p0, Lv/j$a;->a:Lv/j;

    .line 16
    .line 17
    invoke-static {v2}, Lo0/k;->k(Lo0/j;)Lm0/i;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-static {v2}, Lm0/j;->f(Lm0/i;)J

    .line 22
    .line 23
    .line 24
    move-result-wide v2

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    sget-object v2, LZ/e;->b:LZ/e$a;

    .line 27
    .line 28
    invoke-virtual {v2}, LZ/e$a;->c()J

    .line 29
    .line 30
    .line 31
    move-result-wide v2

    .line 32
    :goto_0
    iput-wide v2, v1, Lbb/C;->q:J

    .line 33
    .line 34
    iget-object v2, p0, Lv/j$a;->a:Lv/j;

    .line 35
    .line 36
    new-instance v6, Lv/e;

    .line 37
    .line 38
    invoke-direct {v6, v2, v0}, Lv/e;-><init>(Lv/j;Lj0/d;)V

    .line 39
    .line 40
    .line 41
    iget-object v2, p0, Lv/j$a;->a:Lv/j;

    .line 42
    .line 43
    new-instance v7, Lv/f;

    .line 44
    .line 45
    invoke-direct {v7, v0, p1, v2}, Lv/f;-><init>(Lj0/d;Li0/J;Lv/j;)V

    .line 46
    .line 47
    .line 48
    iget-object v2, p0, Lv/j$a;->a:Lv/j;

    .line 49
    .line 50
    new-instance v8, Lv/g;

    .line 51
    .line 52
    invoke-direct {v8, v2}, Lv/g;-><init>(Lv/j;)V

    .line 53
    .line 54
    .line 55
    iget-object v2, p0, Lv/j$a;->a:Lv/j;

    .line 56
    .line 57
    new-instance v9, Lv/h;

    .line 58
    .line 59
    invoke-direct {v9, v2}, Lv/h;-><init>(Lv/j;)V

    .line 60
    .line 61
    .line 62
    iget-object v2, p0, Lv/j$a;->a:Lv/j;

    .line 63
    .line 64
    new-instance v10, Lv/i;

    .line 65
    .line 66
    invoke-direct {v10, v2, v1, v0}, Lv/i;-><init>(Lv/j;Lbb/C;Lj0/d;)V

    .line 67
    .line 68
    .line 69
    new-instance v3, Lv/j$a$a;

    .line 70
    .line 71
    iget-object v5, p0, Lv/j$a;->a:Lv/j;

    .line 72
    .line 73
    const/4 v11, 0x0

    .line 74
    move-object v4, p1

    .line 75
    invoke-direct/range {v3 .. v11}, Lv/j$a$a;-><init>(Li0/J;Lv/j;Lab/o;Lkotlin/jvm/functions/Function1;Lab/a;Lab/a;Lkotlin/jvm/functions/Function2;LQa/e;)V

    .line 76
    .line 77
    .line 78
    invoke-static {v3, p2}, Lxc/O;->e(Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    if-ne p1, p2, :cond_1

    .line 87
    .line 88
    return-object p1

    .line 89
    :cond_1
    sget-object p1, LMa/D;->a:LMa/D;

    .line 90
    .line 91
    return-object p1
.end method
