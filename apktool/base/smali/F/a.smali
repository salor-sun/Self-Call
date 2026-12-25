.class public final LF/a;
.super LF/l;
.source "SourceFile"

# interfaces
.implements LG/q1;


# instance fields
.field private final A:Lab/a;

.field private final r:Z

.field private final s:F

.field private final t:LG/c2;

.field private final u:LG/c2;

.field private final v:LF/i;

.field private final w:LG/z0;

.field private final x:LG/z0;

.field private y:J

.field private z:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method private constructor <init>(ZFLG/c2;LG/c2;LF/i;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p4}, LF/l;-><init>(ZLG/c2;)V

    .line 3
    iput-boolean p1, p0, LF/a;->r:Z

    .line 4
    iput p2, p0, LF/a;->s:F

    .line 5
    iput-object p3, p0, LF/a;->t:LG/c2;

    .line 6
    iput-object p4, p0, LF/a;->u:LG/c2;

    .line 7
    iput-object p5, p0, LF/a;->v:LF/i;

    const/4 p1, 0x0

    const/4 p2, 0x2

    .line 8
    invoke-static {p1, p1, p2, p1}, LG/Q1;->f(Ljava/lang/Object;LG/P1;ILjava/lang/Object;)LG/z0;

    move-result-object p3

    iput-object p3, p0, LF/a;->w:LG/z0;

    .line 9
    sget-object p3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p3, p1, p2, p1}, LG/Q1;->f(Ljava/lang/Object;LG/P1;ILjava/lang/Object;)LG/z0;

    move-result-object p1

    iput-object p1, p0, LF/a;->x:LG/z0;

    .line 10
    sget-object p1, LZ/k;->b:LZ/k$a;

    invoke-virtual {p1}, LZ/k$a;->b()J

    move-result-wide p1

    iput-wide p1, p0, LF/a;->y:J

    const/4 p1, -0x1

    .line 11
    iput p1, p0, LF/a;->z:I

    .line 12
    new-instance p1, LF/a$a;

    invoke-direct {p1, p0}, LF/a$a;-><init>(LF/a;)V

    iput-object p1, p0, LF/a;->A:Lab/a;

    return-void
.end method

.method public synthetic constructor <init>(ZFLG/c2;LG/c2;LF/i;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, LF/a;-><init>(ZFLG/c2;LG/c2;LF/i;)V

    return-void
.end method

.method public static final synthetic i(LF/a;)Z
    .locals 0

    .line 1
    invoke-direct {p0}, LF/a;->l()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic j(LF/a;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LF/a;->o(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final k()V
    .locals 1

    .line 1
    iget-object v0, p0, LF/a;->v:LF/i;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, LF/i;->a(LF/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private final l()Z
    .locals 1

    .line 1
    iget-object v0, p0, LF/a;->x:LG/z0;

    .line 2
    .line 3
    invoke-interface {v0}, LG/c2;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method private final m()LF/k;
    .locals 1

    .line 1
    iget-object v0, p0, LF/a;->w:LG/z0;

    .line 2
    .line 3
    invoke-interface {v0}, LG/c2;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LF/k;

    .line 8
    .line 9
    return-object v0
.end method

.method private final o(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LF/a;->x:LG/z0;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LG/z0;->setValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private final p(LF/k;)V
    .locals 1

    .line 1
    iget-object v0, p0, LF/a;->w:LG/z0;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LG/z0;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()V
    .locals 0

    .line 1
    return-void
.end method

.method public b(Lc0/c;)V
    .locals 8

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Lc0/f;->B()J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    iput-wide v0, p0, LF/a;->y:J

    .line 11
    .line 12
    iget v0, p0, LF/a;->s:F

    .line 13
    .line 14
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    iget-boolean v0, p0, LF/a;->r:Z

    .line 21
    .line 22
    invoke-interface {p1}, Lc0/f;->B()J

    .line 23
    .line 24
    .line 25
    move-result-wide v1

    .line 26
    invoke-static {p1, v0, v1, v2}, LF/h;->a(LK0/d;ZJ)F

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    invoke-static {v0}, Ldb/a;->c(F)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    iget v0, p0, LF/a;->s:F

    .line 36
    .line 37
    invoke-interface {p1, v0}, LK0/d;->i0(F)I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    :goto_0
    iput v0, p0, LF/a;->z:I

    .line 42
    .line 43
    iget-object v0, p0, LF/a;->t:LG/c2;

    .line 44
    .line 45
    invoke-interface {v0}, LG/c2;->getValue()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    check-cast v0, La0/Z;

    .line 50
    .line 51
    invoke-virtual {v0}, La0/Z;->u()J

    .line 52
    .line 53
    .line 54
    move-result-wide v5

    .line 55
    iget-object v0, p0, LF/a;->u:LG/c2;

    .line 56
    .line 57
    invoke-interface {v0}, LG/c2;->getValue()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    check-cast v0, LF/f;

    .line 62
    .line 63
    invoke-virtual {v0}, LF/f;->b()F

    .line 64
    .line 65
    .line 66
    move-result v7

    .line 67
    invoke-interface {p1}, Lc0/c;->g1()V

    .line 68
    .line 69
    .line 70
    iget v0, p0, LF/a;->s:F

    .line 71
    .line 72
    invoke-virtual {p0, p1, v0, v5, v6}, LF/l;->f(Lc0/f;FJ)V

    .line 73
    .line 74
    .line 75
    invoke-interface {p1}, Lc0/f;->T0()Lc0/d;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-interface {v0}, Lc0/d;->F()La0/S;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-direct {p0}, LF/a;->l()Z

    .line 84
    .line 85
    .line 86
    invoke-direct {p0}, LF/a;->m()LF/k;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    if-nez v1, :cond_1

    .line 91
    .line 92
    return-void

    .line 93
    :cond_1
    invoke-interface {p1}, Lc0/f;->B()J

    .line 94
    .line 95
    .line 96
    move-result-wide v2

    .line 97
    iget v4, p0, LF/a;->z:I

    .line 98
    .line 99
    invoke-virtual/range {v1 .. v7}, LF/k;->h(JIJF)V

    .line 100
    .line 101
    .line 102
    invoke-static {v0}, La0/E;->c(La0/S;)Landroid/graphics/Canvas;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    invoke-virtual {v1, p1}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V

    .line 107
    .line 108
    .line 109
    return-void
.end method

.method public c()V
    .locals 0

    .line 1
    invoke-direct {p0}, LF/a;->k()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public d()V
    .locals 0

    .line 1
    invoke-direct {p0}, LF/a;->k()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public e(Lw/n;Lxc/N;)V
    .locals 10

    .line 1
    const-string v0, "interaction"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "scope"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p2, p0, LF/a;->v:LF/i;

    .line 12
    .line 13
    invoke-virtual {p2, p0}, LF/i;->b(LF/a;)LF/k;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-boolean v2, p0, LF/a;->r:Z

    .line 18
    .line 19
    iget-wide v3, p0, LF/a;->y:J

    .line 20
    .line 21
    iget v5, p0, LF/a;->z:I

    .line 22
    .line 23
    iget-object p2, p0, LF/a;->t:LG/c2;

    .line 24
    .line 25
    invoke-interface {p2}, LG/c2;->getValue()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    check-cast p2, La0/Z;

    .line 30
    .line 31
    invoke-virtual {p2}, La0/Z;->u()J

    .line 32
    .line 33
    .line 34
    move-result-wide v6

    .line 35
    iget-object p2, p0, LF/a;->u:LG/c2;

    .line 36
    .line 37
    invoke-interface {p2}, LG/c2;->getValue()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    check-cast p2, LF/f;

    .line 42
    .line 43
    invoke-virtual {p2}, LF/f;->b()F

    .line 44
    .line 45
    .line 46
    move-result v8

    .line 47
    iget-object v9, p0, LF/a;->A:Lab/a;

    .line 48
    .line 49
    move-object v1, p1

    .line 50
    invoke-virtual/range {v0 .. v9}, LF/k;->d(Lw/n;ZJIJFLab/a;)V

    .line 51
    .line 52
    .line 53
    invoke-direct {p0, v0}, LF/a;->p(LF/k;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public g(Lw/n;)V
    .locals 1

    .line 1
    const-string v0, "interaction"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, LF/a;->m()LF/k;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {p1}, LF/k;->g()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final n()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, LF/a;->p(LF/k;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method
