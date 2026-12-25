.class public LE/Y;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LE/Y$a;
    }
.end annotation


# static fields
.field public static final q:LE/Y$a;


# instance fields
.field private final a:Ls/i;

.field private final b:Lkotlin/jvm/functions/Function1;

.field private final c:LG/z0;

.field private final d:LG/z0;

.field private final e:LG/z0;

.field private final f:LG/z0;

.field private final g:LG/z0;

.field private final h:LG/z0;

.field private final i:LG/z0;

.field private final j:LAc/c;

.field private k:F

.field private l:F

.field private final m:LG/z0;

.field private final n:LG/z0;

.field private final o:LG/z0;

.field private final p:Lv/p;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LE/Y$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LE/Y$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LE/Y;->q:LE/Y$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;Ls/i;Lkotlin/jvm/functions/Function1;)V
    .locals 2

    .line 1
    const-string v0, "animationSpec"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "confirmStateChange"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p2, p0, LE/Y;->a:Ls/i;

    .line 15
    .line 16
    iput-object p3, p0, LE/Y;->b:Lkotlin/jvm/functions/Function1;

    .line 17
    .line 18
    const/4 p2, 0x0

    .line 19
    const/4 p3, 0x2

    .line 20
    invoke-static {p1, p2, p3, p2}, LG/Q1;->f(Ljava/lang/Object;LG/P1;ILjava/lang/Object;)LG/z0;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iput-object p1, p0, LE/Y;->c:LG/z0;

    .line 25
    .line 26
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 27
    .line 28
    invoke-static {p1, p2, p3, p2}, LG/Q1;->f(Ljava/lang/Object;LG/P1;ILjava/lang/Object;)LG/z0;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iput-object p1, p0, LE/Y;->d:LG/z0;

    .line 33
    .line 34
    const/4 p1, 0x0

    .line 35
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-static {p1, p2, p3, p2}, LG/Q1;->f(Ljava/lang/Object;LG/P1;ILjava/lang/Object;)LG/z0;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iput-object v0, p0, LE/Y;->e:LG/z0;

    .line 44
    .line 45
    invoke-static {p1, p2, p3, p2}, LG/Q1;->f(Ljava/lang/Object;LG/P1;ILjava/lang/Object;)LG/z0;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    iput-object v0, p0, LE/Y;->f:LG/z0;

    .line 50
    .line 51
    invoke-static {p1, p2, p3, p2}, LG/Q1;->f(Ljava/lang/Object;LG/P1;ILjava/lang/Object;)LG/z0;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    iput-object v0, p0, LE/Y;->g:LG/z0;

    .line 56
    .line 57
    invoke-static {p2, p2, p3, p2}, LG/Q1;->f(Ljava/lang/Object;LG/P1;ILjava/lang/Object;)LG/z0;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    iput-object v0, p0, LE/Y;->h:LG/z0;

    .line 62
    .line 63
    invoke-static {}, LNa/O;->i()Ljava/util/Map;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-static {v0, p2, p3, p2}, LG/Q1;->f(Ljava/lang/Object;LG/P1;ILjava/lang/Object;)LG/z0;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    iput-object v0, p0, LE/Y;->i:LG/z0;

    .line 72
    .line 73
    new-instance v0, LE/Y$e;

    .line 74
    .line 75
    invoke-direct {v0, p0}, LE/Y$e;-><init>(LE/Y;)V

    .line 76
    .line 77
    .line 78
    invoke-static {v0}, LG/Q1;->j(Lab/a;)LAc/c;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    new-instance v1, LE/Y$i;

    .line 83
    .line 84
    invoke-direct {v1, v0}, LE/Y$i;-><init>(LAc/c;)V

    .line 85
    .line 86
    .line 87
    const/4 v0, 0x1

    .line 88
    invoke-static {v1, v0}, LAc/e;->r(LAc/c;I)LAc/c;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    iput-object v0, p0, LE/Y;->j:LAc/c;

    .line 93
    .line 94
    const/high16 v0, -0x800000    # Float.NEGATIVE_INFINITY

    .line 95
    .line 96
    iput v0, p0, LE/Y;->k:F

    .line 97
    .line 98
    const/high16 v0, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 99
    .line 100
    iput v0, p0, LE/Y;->l:F

    .line 101
    .line 102
    sget-object v0, LE/Y$j;->r:LE/Y$j;

    .line 103
    .line 104
    invoke-static {v0, p2, p3, p2}, LG/Q1;->f(Ljava/lang/Object;LG/P1;ILjava/lang/Object;)LG/z0;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    iput-object v0, p0, LE/Y;->m:LG/z0;

    .line 109
    .line 110
    invoke-static {p1, p2, p3, p2}, LG/Q1;->f(Ljava/lang/Object;LG/P1;ILjava/lang/Object;)LG/z0;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    iput-object p1, p0, LE/Y;->n:LG/z0;

    .line 115
    .line 116
    invoke-static {p2, p2, p3, p2}, LG/Q1;->f(Ljava/lang/Object;LG/P1;ILjava/lang/Object;)LG/z0;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    iput-object p1, p0, LE/Y;->o:LG/z0;

    .line 121
    .line 122
    new-instance p1, LE/Y$d;

    .line 123
    .line 124
    invoke-direct {p1, p0}, LE/Y$d;-><init>(LE/Y;)V

    .line 125
    .line 126
    .line 127
    invoke-static {p1}, Lv/m;->a(Lkotlin/jvm/functions/Function1;)Lv/p;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    iput-object p1, p0, LE/Y;->p:Lv/p;

    .line 132
    .line 133
    return-void
.end method

.method private final A(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LE/Y;->d:LG/z0;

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

.method private final B(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, LE/Y;->c:LG/z0;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LG/z0;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private final H(FLQa/e;)Ljava/lang/Object;
    .locals 6

    .line 1
    invoke-virtual {p0}, LE/Y;->p()Lv/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v2, LE/Y$h;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v2, p1, p0, v1}, LE/Y$h;-><init>(FLE/Y;LQa/e;)V

    .line 9
    .line 10
    .line 11
    const/4 v4, 0x1

    .line 12
    const/4 v5, 0x0

    .line 13
    move-object v3, p2

    .line 14
    invoke-static/range {v0 .. v5}, Lv/p$a;->a(Lv/p;Lu/q;Lkotlin/jvm/functions/Function2;LQa/e;ILjava/lang/Object;)Ljava/lang/Object;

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

.method public static final synthetic a(LE/Y;FLs/i;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, LE/Y;->h(FLs/i;LQa/e;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b(LE/Y;)LG/z0;
    .locals 0

    .line 1
    iget-object p0, p0, LE/Y;->g:LG/z0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic c(LE/Y;)LG/z0;
    .locals 0

    .line 1
    iget-object p0, p0, LE/Y;->h:LG/z0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic d(LE/Y;)LG/z0;
    .locals 0

    .line 1
    iget-object p0, p0, LE/Y;->e:LG/z0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic e(LE/Y;)LG/z0;
    .locals 0

    .line 1
    iget-object p0, p0, LE/Y;->f:LG/z0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic f(LE/Y;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LE/Y;->A(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic g(LE/Y;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LE/Y;->B(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final h(FLs/i;LQa/e;)Ljava/lang/Object;
    .locals 6

    .line 1
    invoke-virtual {p0}, LE/Y;->p()Lv/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v2, LE/Y$b;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v2, p0, p1, p2, v1}, LE/Y$b;-><init>(LE/Y;FLs/i;LQa/e;)V

    .line 9
    .line 10
    .line 11
    const/4 v4, 0x1

    .line 12
    const/4 v5, 0x0

    .line 13
    move-object v3, p3

    .line 14
    invoke-static/range {v0 .. v5}, Lv/p$a;->a(Lv/p;Lu/q;Lkotlin/jvm/functions/Function2;LQa/e;ILjava/lang/Object;)Ljava/lang/Object;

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

.method public static synthetic j(LE/Y;Ljava/lang/Object;Ls/i;LQa/e;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    if-nez p5, :cond_1

    .line 2
    .line 3
    and-int/lit8 p4, p4, 0x2

    .line 4
    .line 5
    if-eqz p4, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, LE/Y;->m()Ls/i;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, LE/Y;->i(Ljava/lang/Object;Ls/i;LQa/e;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 17
    .line 18
    const-string p1, "Super calls with default arguments not supported in this target, function: animateTo"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0
.end method


# virtual methods
.method public final C(F)V
    .locals 0

    .line 1
    iput p1, p0, LE/Y;->l:F

    .line 2
    .line 3
    return-void
.end method

.method public final D(F)V
    .locals 0

    .line 1
    iput p1, p0, LE/Y;->k:F

    .line 2
    .line 3
    return-void
.end method

.method public final E(LE/H;)V
    .locals 1

    .line 1
    iget-object v0, p0, LE/Y;->o:LG/z0;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LG/z0;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final F(Lkotlin/jvm/functions/Function2;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LE/Y;->m:LG/z0;

    .line 7
    .line 8
    invoke-interface {v0, p1}, LG/z0;->setValue(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final G(F)V
    .locals 1

    .line 1
    iget-object v0, p0, LE/Y;->n:LG/z0;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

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

.method public final i(Ljava/lang/Object;Ls/i;LQa/e;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LE/Y;->j:LAc/c;

    .line 2
    .line 3
    new-instance v1, LE/Y$c;

    .line 4
    .line 5
    invoke-direct {v1, p1, p0, p2}, LE/Y$c;-><init>(Ljava/lang/Object;LE/Y;Ls/i;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1, p3}, LAc/c;->a(LAc/d;LQa/e;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    if-ne p1, p2, :cond_0

    .line 17
    .line 18
    return-object p1

    .line 19
    :cond_0
    sget-object p1, LMa/D;->a:LMa/D;

    .line 20
    .line 21
    return-object p1
.end method

.method public final k(Ljava/util/Map;)V
    .locals 1

    .line 1
    const-string v0, "newAnchors"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LE/Y;->l()Ljava/util/Map;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0}, LE/Y;->o()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {p1, v0}, LE/X;->b(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Float;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    iget-object v0, p0, LE/Y;->e:LG/z0;

    .line 27
    .line 28
    invoke-interface {v0, p1}, LG/z0;->setValue(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, LE/Y;->g:LG/z0;

    .line 32
    .line 33
    invoke-interface {v0, p1}, LG/z0;->setValue(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 38
    .line 39
    const-string v0, "The initial value must have an associated anchor."

    .line 40
    .line 41
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw p1

    .line 45
    :cond_1
    return-void
.end method

.method public final l()Ljava/util/Map;
    .locals 1

    .line 1
    iget-object v0, p0, LE/Y;->i:LG/z0;

    .line 2
    .line 3
    invoke-interface {v0}, LG/c2;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/Map;

    .line 8
    .line 9
    return-object v0
.end method

.method public final m()Ls/i;
    .locals 1

    .line 1
    iget-object v0, p0, LE/Y;->a:Ls/i;

    .line 2
    .line 3
    return-object v0
.end method

.method public final n()Lkotlin/jvm/functions/Function1;
    .locals 1

    .line 1
    iget-object v0, p0, LE/Y;->b:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final o()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LE/Y;->c:LG/z0;

    .line 2
    .line 3
    invoke-interface {v0}, LG/c2;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final p()Lv/p;
    .locals 1

    .line 1
    iget-object v0, p0, LE/Y;->p:Lv/p;

    .line 2
    .line 3
    return-object v0
.end method

.method public final q()F
    .locals 1

    .line 1
    iget v0, p0, LE/Y;->l:F

    .line 2
    .line 3
    return v0
.end method

.method public final r()F
    .locals 1

    .line 1
    iget v0, p0, LE/Y;->k:F

    .line 2
    .line 3
    return v0
.end method

.method public final s()LG/c2;
    .locals 1

    .line 1
    iget-object v0, p0, LE/Y;->e:LG/z0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final t()LE/H;
    .locals 1

    .line 1
    iget-object v0, p0, LE/Y;->o:LG/z0;

    .line 2
    .line 3
    invoke-interface {v0}, LG/c2;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LE/H;

    .line 8
    .line 9
    return-object v0
.end method

.method public final u()Lkotlin/jvm/functions/Function2;
    .locals 1

    .line 1
    iget-object v0, p0, LE/Y;->m:LG/z0;

    .line 2
    .line 3
    invoke-interface {v0}, LG/c2;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lkotlin/jvm/functions/Function2;

    .line 8
    .line 9
    return-object v0
.end method

.method public final v()F
    .locals 1

    .line 1
    iget-object v0, p0, LE/Y;->n:LG/z0;

    .line 2
    .line 3
    invoke-interface {v0}, LG/c2;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final w()Z
    .locals 1

    .line 1
    iget-object v0, p0, LE/Y;->d:LG/z0;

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

.method public final x(FLQa/e;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LE/Y;->j:LAc/c;

    .line 2
    .line 3
    new-instance v1, LE/Y$f;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, LE/Y$f;-><init>(LE/Y;F)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1, p2}, LAc/c;->a(LAc/d;LQa/e;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    if-ne p1, p2, :cond_0

    .line 17
    .line 18
    return-object p1

    .line 19
    :cond_0
    sget-object p1, LMa/D;->a:LMa/D;

    .line 20
    .line 21
    return-object p1
.end method

.method public final y(Ljava/util/Map;Ljava/util/Map;LQa/e;)Ljava/lang/Object;
    .locals 9

    instance-of v0, p3, LE/Y$g;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, LE/Y$g;

    iget v1, v0, LE/Y$g;->y:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LE/Y$g;->y:I

    goto :goto_0

    :cond_0
    new-instance v0, LE/Y$g;

    invoke-direct {v0, p0, p3}, LE/Y$g;-><init>(LE/Y;LQa/e;)V

    :goto_0
    iget-object p3, v0, LE/Y$g;->w:Ljava/lang/Object;

    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    move-result-object v1

    .line 1
    iget v2, v0, LE/Y$g;->y:I

    const/4 v3, 0x3

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v2, :cond_4

    if-eq v2, v5, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget p1, v0, LE/Y$g;->v:F

    iget-object p2, v0, LE/Y$g;->u:Ljava/lang/Object;

    check-cast p2, Ljava/util/Map;

    iget-object v0, v0, LE/Y$g;->t:Ljava/lang/Object;

    check-cast v0, LE/Y;

    :try_start_0
    invoke-static {p3}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_7

    :catchall_0
    move-exception p3

    goto/16 :goto_8

    .line 2
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_2
    iget p1, v0, LE/Y$g;->v:F

    iget-object p2, v0, LE/Y$g;->u:Ljava/lang/Object;

    check-cast p2, Ljava/util/Map;

    iget-object v2, v0, LE/Y$g;->t:Ljava/lang/Object;

    check-cast v2, LE/Y;

    :try_start_1
    invoke-static {p3}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto/16 :goto_5

    :catchall_1
    move-exception p3

    move-object v0, v2

    goto/16 :goto_8

    :cond_3
    invoke-static {p3}, LMa/r;->b(Ljava/lang/Object;)V

    goto :goto_1

    :cond_4
    invoke-static {p3}, LMa/r;->b(Ljava/lang/Object;)V

    .line 4
    invoke-interface {p1}, Ljava/util/Map;->isEmpty()Z

    move-result p3

    if-eqz p3, :cond_7

    .line 5
    invoke-interface {p2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    invoke-static {p1}, LNa/u;->B0(Ljava/lang/Iterable;)Ljava/lang/Float;

    move-result-object p1

    invoke-static {p1}, Lbb/n;->d(Ljava/lang/Object;)V

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    invoke-virtual {p0, p1}, LE/Y;->D(F)V

    .line 6
    invoke-interface {p2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    invoke-static {p1}, LNa/u;->z0(Ljava/lang/Iterable;)Ljava/lang/Float;

    move-result-object p1

    invoke-static {p1}, Lbb/n;->d(Ljava/lang/Object;)V

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    invoke-virtual {p0, p1}, LE/Y;->C(F)V

    .line 7
    invoke-virtual {p0}, LE/Y;->o()Ljava/lang/Object;

    move-result-object p1

    invoke-static {p2, p1}, LE/X;->b(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Float;

    move-result-object p1

    if-eqz p1, :cond_6

    .line 8
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    iput v5, v0, LE/Y$g;->y:I

    invoke-direct {p0, p1, v0}, LE/Y;->H(FLQa/e;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    goto/16 :goto_6

    .line 9
    :cond_5
    :goto_1
    sget-object p1, LMa/D;->a:LMa/D;

    return-object p1

    .line 10
    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "The initial value must have an associated anchor."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 11
    :cond_7
    invoke-static {p2, p1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p3

    if-nez p3, :cond_16

    const/high16 p3, -0x800000    # Float.NEGATIVE_INFINITY

    .line 12
    invoke-virtual {p0, p3}, LE/Y;->D(F)V

    const/high16 p3, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 13
    invoke-virtual {p0, p3}, LE/Y;->C(F)V

    .line 14
    iget-object p3, p0, LE/Y;->h:LG/z0;

    invoke-interface {p3}, LG/z0;->getValue()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/Float;

    const/4 v2, 0x0

    if-eqz p3, :cond_d

    .line 15
    invoke-interface {p1, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    .line 16
    invoke-static {p2, p1}, LE/X;->b(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Float;

    move-result-object p1

    if-nez p1, :cond_c

    .line 17
    invoke-interface {p2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    .line 18
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    .line 19
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-nez p1, :cond_8

    goto :goto_2

    .line 20
    :cond_8
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    .line 21
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-nez p1, :cond_9

    goto :goto_2

    .line 22
    :cond_9
    move-object p1, v2

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result p1

    .line 23
    invoke-virtual {p3}, Ljava/lang/Float;->floatValue()F

    move-result v6

    sub-float/2addr p1, v6

    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    move-result p1

    invoke-static {p1}, LSa/b;->b(F)Ljava/lang/Float;

    move-result-object p1

    .line 24
    :cond_a
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    .line 25
    move-object v7, v6

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    move-result v7

    .line 26
    invoke-virtual {p3}, Ljava/lang/Float;->floatValue()F

    move-result v8

    sub-float/2addr v7, v8

    invoke-static {v7}, Ljava/lang/Math;->abs(F)F

    move-result v7

    invoke-static {v7}, LSa/b;->b(F)Ljava/lang/Float;

    move-result-object v7

    .line 27
    invoke-interface {p1, v7}, Ljava/lang/Comparable;->compareTo(Ljava/lang/Object;)I

    move-result v8

    if-lez v8, :cond_b

    move-object v2, v6

    move-object p1, v7

    .line 28
    :cond_b
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-nez v6, :cond_a

    .line 29
    :goto_2
    check-cast v2, Ljava/lang/Float;

    invoke-static {v2}, Lbb/n;->d(Ljava/lang/Object;)V

    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    move-result p1

    goto/16 :goto_4

    :cond_c
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    goto/16 :goto_4

    .line 30
    :cond_d
    invoke-virtual {p0}, LE/Y;->s()LG/c2;

    move-result-object p3

    invoke-interface {p3}, LG/c2;->getValue()Ljava/lang/Object;

    move-result-object p3

    invoke-interface {p1, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    .line 31
    invoke-virtual {p0}, LE/Y;->o()Ljava/lang/Object;

    move-result-object p3

    invoke-static {p1, p3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_e

    invoke-virtual {p0}, LE/Y;->o()Ljava/lang/Object;

    move-result-object p1

    .line 32
    :cond_e
    invoke-static {p2, p1}, LE/X;->b(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Float;

    move-result-object p1

    if-nez p1, :cond_13

    .line 33
    invoke-interface {p2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    .line 34
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p3

    .line 35
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-nez p1, :cond_f

    goto :goto_3

    .line 36
    :cond_f
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    .line 37
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-nez p1, :cond_10

    goto :goto_3

    .line 38
    :cond_10
    move-object p1, v2

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result p1

    .line 39
    invoke-virtual {p0}, LE/Y;->s()LG/c2;

    move-result-object v5

    invoke-interface {v5}, LG/c2;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v5

    sub-float/2addr p1, v5

    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    move-result p1

    invoke-static {p1}, LSa/b;->b(F)Ljava/lang/Float;

    move-result-object p1

    .line 40
    :cond_11
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    .line 41
    move-object v6, v5

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    move-result v6

    .line 42
    invoke-virtual {p0}, LE/Y;->s()LG/c2;

    move-result-object v7

    invoke-interface {v7}, LG/c2;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    move-result v7

    sub-float/2addr v6, v7

    invoke-static {v6}, Ljava/lang/Math;->abs(F)F

    move-result v6

    invoke-static {v6}, LSa/b;->b(F)Ljava/lang/Float;

    move-result-object v6

    .line 43
    invoke-interface {p1, v6}, Ljava/lang/Comparable;->compareTo(Ljava/lang/Object;)I

    move-result v7

    if-lez v7, :cond_12

    move-object v2, v5

    move-object p1, v6

    .line 44
    :cond_12
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-nez v5, :cond_11

    .line 45
    :goto_3
    check-cast v2, Ljava/lang/Float;

    invoke-static {v2}, Lbb/n;->d(Ljava/lang/Object;)V

    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    move-result p1

    goto :goto_4

    .line 46
    :cond_13
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    .line 47
    :goto_4
    :try_start_2
    invoke-virtual {p0}, LE/Y;->m()Ls/i;

    move-result-object p3

    iput-object p0, v0, LE/Y$g;->t:Ljava/lang/Object;

    iput-object p2, v0, LE/Y$g;->u:Ljava/lang/Object;

    iput p1, v0, LE/Y$g;->v:F

    iput v4, v0, LE/Y$g;->y:I

    invoke-direct {p0, p1, p3, v0}, LE/Y;->h(FLs/i;LQa/e;)Ljava/lang/Object;

    move-result-object p3
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    if-ne p3, v1, :cond_14

    goto :goto_6

    :cond_14
    move-object v2, p0

    .line 48
    :goto_5
    invoke-static {p1}, LSa/b;->b(F)Ljava/lang/Float;

    move-result-object p1

    invoke-static {p2, p1}, LNa/O;->j(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-direct {v2, p1}, LE/Y;->B(Ljava/lang/Object;)V

    .line 49
    invoke-interface {p2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    invoke-static {p1}, LNa/u;->B0(Ljava/lang/Iterable;)Ljava/lang/Float;

    move-result-object p1

    invoke-static {p1}, Lbb/n;->d(Ljava/lang/Object;)V

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    invoke-virtual {v2, p1}, LE/Y;->D(F)V

    .line 50
    invoke-interface {p2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    invoke-static {p1}, LNa/u;->z0(Ljava/lang/Iterable;)Ljava/lang/Float;

    move-result-object p1

    invoke-static {p1}, Lbb/n;->d(Ljava/lang/Object;)V

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    invoke-virtual {v2, p1}, LE/Y;->C(F)V

    goto/16 :goto_9

    :catchall_2
    move-exception p3

    move-object v0, p0

    goto :goto_8

    :catch_0
    move-object v2, p0

    .line 51
    :catch_1
    :try_start_3
    iput-object v2, v0, LE/Y$g;->t:Ljava/lang/Object;

    iput-object p2, v0, LE/Y$g;->u:Ljava/lang/Object;

    iput p1, v0, LE/Y$g;->v:F

    iput v3, v0, LE/Y$g;->y:I

    invoke-direct {v2, p1, v0}, LE/Y;->H(FLQa/e;)Ljava/lang/Object;

    move-result-object p3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    if-ne p3, v1, :cond_15

    :goto_6
    return-object v1

    :cond_15
    move-object v0, v2

    .line 52
    :goto_7
    invoke-static {p1}, LSa/b;->b(F)Ljava/lang/Float;

    move-result-object p1

    invoke-static {p2, p1}, LNa/O;->j(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-direct {v0, p1}, LE/Y;->B(Ljava/lang/Object;)V

    .line 53
    invoke-interface {p2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    invoke-static {p1}, LNa/u;->B0(Ljava/lang/Iterable;)Ljava/lang/Float;

    move-result-object p1

    invoke-static {p1}, Lbb/n;->d(Ljava/lang/Object;)V

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    invoke-virtual {v0, p1}, LE/Y;->D(F)V

    .line 54
    invoke-interface {p2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    invoke-static {p1}, LNa/u;->z0(Ljava/lang/Iterable;)Ljava/lang/Float;

    move-result-object p1

    invoke-static {p1}, Lbb/n;->d(Ljava/lang/Object;)V

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    invoke-virtual {v0, p1}, LE/Y;->C(F)V

    goto :goto_9

    .line 55
    :goto_8
    invoke-static {p1}, LSa/b;->b(F)Ljava/lang/Float;

    move-result-object p1

    invoke-static {p2, p1}, LNa/O;->j(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-direct {v0, p1}, LE/Y;->B(Ljava/lang/Object;)V

    .line 56
    invoke-interface {p2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    invoke-static {p1}, LNa/u;->B0(Ljava/lang/Iterable;)Ljava/lang/Float;

    move-result-object p1

    invoke-static {p1}, Lbb/n;->d(Ljava/lang/Object;)V

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    invoke-virtual {v0, p1}, LE/Y;->D(F)V

    .line 57
    invoke-interface {p2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    invoke-static {p1}, LNa/u;->z0(Ljava/lang/Iterable;)Ljava/lang/Float;

    move-result-object p1

    invoke-static {p1}, Lbb/n;->d(Ljava/lang/Object;)V

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    invoke-virtual {v0, p1}, LE/Y;->C(F)V

    throw p3

    .line 58
    :cond_16
    :goto_9
    sget-object p1, LMa/D;->a:LMa/D;

    return-object p1
.end method

.method public final z(Ljava/util/Map;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LE/Y;->i:LG/z0;

    .line 7
    .line 8
    invoke-interface {v0, p1}, LG/z0;->setValue(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
