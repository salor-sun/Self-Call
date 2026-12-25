.class public final Lu/k;
.super Lo0/m;
.source "SourceFile"

# interfaces
.implements Lo0/x0;
.implements Lo0/v;
.implements Lo0/h;
.implements Lo0/h0;
.implements Lo0/F0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lu/k$a;
    }
.end annotation


# static fields
.field private static final M:Lu/k$a;

.field public static final N:I


# instance fields
.field private G:Lw/k;

.field private final H:Lkotlin/jvm/functions/Function1;

.field private final I:Z

.field private J:Lw/d;

.field private K:Lm0/i;

.field private final L:Landroidx/compose/ui/focus/i;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lu/k$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lu/k$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lu/k;->M:Lu/k$a;

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    sput v0, Lu/k;->N:I

    .line 12
    .line 13
    return-void
.end method

.method private constructor <init>(Lw/k;ILkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lo0/m;-><init>()V

    .line 3
    iput-object p1, p0, Lu/k;->G:Lw/k;

    .line 4
    iput-object p3, p0, Lu/k;->H:Lkotlin/jvm/functions/Function1;

    .line 5
    new-instance p1, Lu/k$d;

    invoke-direct {p1, p0}, Lu/k$d;-><init>(Ljava/lang/Object;)V

    .line 6
    invoke-static {p2, p1}, Landroidx/compose/ui/focus/j;->a(ILkotlin/jvm/functions/Function2;)Landroidx/compose/ui/focus/i;

    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Lo0/m;->M1(Lo0/j;)Lo0/j;

    move-result-object p1

    check-cast p1, Landroidx/compose/ui/focus/i;

    iput-object p1, p0, Lu/k;->L:Landroidx/compose/ui/focus/i;

    return-void
.end method

.method public synthetic constructor <init>(Lw/k;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lu/k;-><init>(Lw/k;ILkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public static synthetic S1(Lbb/D;Lu/k;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lu/k;->e2(Lbb/D;Lu/k;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic T1(Lw/k;Lw/h;Ljava/lang/Throwable;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lu/k;->Y1(Lw/k;Lw/h;Ljava/lang/Throwable;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic U1(Lu/k;LY/n;LY/n;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lu/k;->b2(LY/n;LY/n;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final V1()V
    .locals 3

    .line 1
    iget-object v0, p0, Lu/k;->G:Lw/k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lu/k;->J:Lw/d;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    new-instance v2, Lw/e;

    .line 10
    .line 11
    invoke-direct {v2, v1}, Lw/e;-><init>(Lw/d;)V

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
    iput-object v0, p0, Lu/k;->J:Lw/d;

    .line 19
    .line 20
    return-void
.end method

.method private final W1(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lu/k;->G:Lw/k;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_1

    .line 7
    .line 8
    iget-object p1, p0, Lu/k;->J:Lw/d;

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    new-instance v2, Lw/e;

    .line 13
    .line 14
    invoke-direct {v2, p1}, Lw/e;-><init>(Lw/d;)V

    .line 15
    .line 16
    .line 17
    invoke-direct {p0, v0, v2}, Lu/k;->X1(Lw/k;Lw/h;)V

    .line 18
    .line 19
    .line 20
    iput-object v1, p0, Lu/k;->J:Lw/d;

    .line 21
    .line 22
    :cond_0
    new-instance p1, Lw/d;

    .line 23
    .line 24
    invoke-direct {p1}, Lw/d;-><init>()V

    .line 25
    .line 26
    .line 27
    invoke-direct {p0, v0, p1}, Lu/k;->X1(Lw/k;Lw/h;)V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, Lu/k;->J:Lw/d;

    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    iget-object p1, p0, Lu/k;->J:Lw/d;

    .line 34
    .line 35
    if-eqz p1, :cond_2

    .line 36
    .line 37
    new-instance v2, Lw/e;

    .line 38
    .line 39
    invoke-direct {v2, p1}, Lw/e;-><init>(Lw/d;)V

    .line 40
    .line 41
    .line 42
    invoke-direct {p0, v0, v2}, Lu/k;->X1(Lw/k;Lw/h;)V

    .line 43
    .line 44
    .line 45
    iput-object v1, p0, Lu/k;->J:Lw/d;

    .line 46
    .line 47
    :cond_2
    return-void
.end method

.method private final X1(Lw/k;Lw/h;)V
    .locals 8

    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/e$c;->t1()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/compose/ui/e$c;->m1()Lxc/N;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Lxc/N;->getCoroutineContext()LQa/i;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sget-object v1, Lxc/w0;->o:Lxc/w0$b;

    .line 16
    .line 17
    invoke-interface {v0, v1}, LQa/i;->m(LQa/i$c;)LQa/i$b;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Lxc/w0;

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    new-instance v2, Lu/i;

    .line 27
    .line 28
    invoke-direct {v2, p1, p2}, Lu/i;-><init>(Lw/k;Lw/h;)V

    .line 29
    .line 30
    .line 31
    invoke-interface {v0, v2}, Lxc/w0;->S(Lkotlin/jvm/functions/Function1;)Lxc/d0;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    move-object v0, v1

    .line 37
    :goto_0
    invoke-virtual {p0}, Landroidx/compose/ui/e$c;->m1()Lxc/N;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    new-instance v5, Lu/k$c;

    .line 42
    .line 43
    invoke-direct {v5, p1, p2, v0, v1}, Lu/k$c;-><init>(Lw/k;Lw/h;Lxc/d0;LQa/e;)V

    .line 44
    .line 45
    .line 46
    const/4 v6, 0x3

    .line 47
    const/4 v7, 0x0

    .line 48
    const/4 v3, 0x0

    .line 49
    const/4 v4, 0x0

    .line 50
    invoke-static/range {v2 .. v7}, Lxc/i;->d(Lxc/N;LQa/i;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxc/w0;

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_1
    invoke-interface {p1, p2}, Lw/k;->c(Lw/h;)Z

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method private static final Y1(Lw/k;Lw/h;Ljava/lang/Throwable;)LMa/D;
    .locals 0

    .line 1
    invoke-interface {p0, p1}, Lw/k;->c(Lw/h;)Z

    .line 2
    .line 3
    .line 4
    sget-object p0, LMa/D;->a:LMa/D;

    .line 5
    .line 6
    return-object p0
.end method

.method private final Z1()Lu/l;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/e$c;->t1()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    sget-object v0, Lu/l;->E:Lu/l$a;

    .line 9
    .line 10
    invoke-static {p0, v0}, Lo0/G0;->a(Lo0/j;Ljava/lang/Object;)Lo0/F0;

    .line 11
    .line 12
    .line 13
    :cond_0
    return-object v1
.end method

.method private final a2()V
    .locals 1

    .line 1
    iget-object v0, p0, Lu/k;->K:Lm0/i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0}, Lm0/i;->a()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-direct {p0}, Lu/k;->Z1()Lu/l;

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method private final b2(LY/n;LY/n;)V
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/e$c;->t1()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-interface {p2}, LY/n;->a()Z

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    invoke-interface {p1}, LY/n;->a()Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-ne p2, p1, :cond_1

    .line 17
    .line 18
    :goto_0
    return-void

    .line 19
    :cond_1
    iget-object p1, p0, Lu/k;->H:Lkotlin/jvm/functions/Function1;

    .line 20
    .line 21
    if-eqz p1, :cond_2

    .line 22
    .line 23
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    :cond_2
    if-eqz p2, :cond_3

    .line 31
    .line 32
    invoke-virtual {p0}, Landroidx/compose/ui/e$c;->m1()Lxc/N;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    new-instance v4, Lu/k$e;

    .line 37
    .line 38
    const/4 p1, 0x0

    .line 39
    invoke-direct {v4, p0, p1}, Lu/k$e;-><init>(Lu/k;LQa/e;)V

    .line 40
    .line 41
    .line 42
    const/4 v5, 0x3

    .line 43
    const/4 v6, 0x0

    .line 44
    const/4 v2, 0x0

    .line 45
    const/4 v3, 0x0

    .line 46
    invoke-static/range {v1 .. v6}, Lxc/i;->d(Lxc/N;LQa/i;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxc/w0;

    .line 47
    .line 48
    .line 49
    invoke-direct {p0}, Lu/k;->d2()Lm0/w;

    .line 50
    .line 51
    .line 52
    invoke-direct {p0}, Lu/k;->a2()V

    .line 53
    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_3
    invoke-direct {p0}, Lu/k;->Z1()Lu/l;

    .line 57
    .line 58
    .line 59
    :goto_1
    invoke-static {p0}, Lo0/y0;->b(Lo0/x0;)V

    .line 60
    .line 61
    .line 62
    invoke-direct {p0, p2}, Lu/k;->W1(Z)V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method private final d2()Lm0/w;
    .locals 2

    .line 1
    new-instance v0, Lbb/D;

    .line 2
    .line 3
    invoke-direct {v0}, Lbb/D;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lu/j;

    .line 7
    .line 8
    invoke-direct {v1, v0, p0}, Lu/j;-><init>(Lbb/D;Lu/k;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0, v1}, Lo0/i0;->a(Landroidx/compose/ui/e$c;Lab/a;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, v0, Lbb/D;->q:Ljava/lang/Object;

    .line 15
    .line 16
    invoke-static {v0}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    return-object v0
.end method

.method private static final e2(Lbb/D;Lu/k;)LMa/D;
    .locals 1

    .line 1
    invoke-static {}, Lm0/x;->a()LG/W0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p1, v0}, Lo0/i;->a(Lo0/h;LG/D;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Lbb/D;->q:Ljava/lang/Object;

    .line 10
    .line 11
    sget-object p0, LMa/D;->a:LMa/D;

    .line 12
    .line 13
    return-object p0
.end method


# virtual methods
.method public I()Ljava/lang/Object;
    .locals 1

    .line 1
    sget-object v0, Lu/k;->M:Lu/k$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public K(Lm0/i;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lu/k;->K:Lm0/i;

    .line 2
    .line 3
    iget-object v0, p0, Lu/k;->L:Landroidx/compose/ui/focus/i;

    .line 4
    .line 5
    invoke-interface {v0}, Landroidx/compose/ui/focus/i;->N()LY/n;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, LY/n;->a()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-interface {p1}, Lm0/i;->a()Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    invoke-direct {p0}, Lu/k;->a2()V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    invoke-direct {p0}, Lu/k;->Z1()Lu/l;

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public P(Lv0/C;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lu/k;->L:Landroidx/compose/ui/focus/i;

    .line 2
    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/focus/i;->N()LY/n;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, LY/n;->a()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-static {p1, v0}, Lv0/A;->n(Lv0/C;Z)V

    .line 12
    .line 13
    .line 14
    new-instance v0, Lu/k$b;

    .line 15
    .line 16
    invoke-direct {v0, p0}, Lu/k$b;-><init>(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-static {p1, v2, v0, v1, v2}, Lv0/A;->l(Lv0/C;Ljava/lang/String;Lab/a;ILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final c2()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lu/k;->L:Landroidx/compose/ui/focus/i;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    invoke-static {v0, v3, v1, v2}, Landroidx/compose/ui/focus/i;->b0(Landroidx/compose/ui/focus/i;IILjava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public final f2(Lw/k;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lu/k;->G:Lw/k;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-direct {p0}, Lu/k;->V1()V

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, Lu/k;->G:Lw/k;

    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public g0()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lu/k;->d2()Lm0/w;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lu/k;->L:Landroidx/compose/ui/focus/i;

    .line 5
    .line 6
    invoke-interface {v0}, Landroidx/compose/ui/focus/i;->N()LY/n;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0}, LY/n;->a()Z

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public r1()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lu/k;->I:Z

    .line 2
    .line 3
    return v0
.end method

.method public y1()V
    .locals 0

    .line 1
    return-void
.end method
