.class public abstract LF/m;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:Ls/U;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Ls/U;

    .line 2
    .line 3
    invoke-static {}, Ls/y;->d()Ls/w;

    .line 4
    .line 5
    .line 6
    move-result-object v3

    .line 7
    const/4 v4, 0x2

    .line 8
    const/4 v5, 0x0

    .line 9
    const/16 v1, 0xf

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-direct/range {v0 .. v5}, Ls/U;-><init>(IILs/w;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 13
    .line 14
    .line 15
    sput-object v0, LF/m;->a:Ls/U;

    .line 16
    .line 17
    return-void
.end method

.method public static final synthetic a(Lw/h;)Ls/i;
    .locals 0

    .line 1
    invoke-static {p0}, LF/m;->c(Lw/h;)Ls/i;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b(Lw/h;)Ls/i;
    .locals 0

    .line 1
    invoke-static {p0}, LF/m;->d(Lw/h;)Ls/i;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final c(Lw/h;)Ls/i;
    .locals 6

    .line 1
    instance-of p0, p0, Lw/b;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ls/U;

    .line 6
    .line 7
    invoke-static {}, Ls/y;->d()Ls/w;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    const/4 v4, 0x2

    .line 12
    const/4 v5, 0x0

    .line 13
    const/16 v1, 0x2d

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-direct/range {v0 .. v5}, Ls/U;-><init>(IILs/w;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 17
    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_0
    sget-object p0, LF/m;->a:Ls/U;

    .line 21
    .line 22
    return-object p0
.end method

.method private static final d(Lw/h;)Ls/i;
    .locals 6

    .line 1
    instance-of p0, p0, Lw/b;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ls/U;

    .line 6
    .line 7
    invoke-static {}, Ls/y;->d()Ls/w;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    const/4 v4, 0x2

    .line 12
    const/4 v5, 0x0

    .line 13
    const/16 v1, 0x96

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-direct/range {v0 .. v5}, Ls/U;-><init>(IILs/w;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 17
    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_0
    sget-object p0, LF/m;->a:Ls/U;

    .line 21
    .line 22
    return-object p0
.end method

.method public static final e(ZFJLG/m;II)Lu/m;
    .locals 1

    .line 1
    const v0, -0x59e695df

    .line 2
    .line 3
    .line 4
    invoke-interface {p4, v0}, LG/m;->B(I)V

    .line 5
    .line 6
    .line 7
    and-int/lit8 v0, p6, 0x1

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    :cond_0
    and-int/lit8 v0, p6, 0x2

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    sget-object p1, LK0/h;->r:LK0/h$a;

    .line 17
    .line 18
    invoke-virtual {p1}, LK0/h$a;->a()F

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    :cond_1
    and-int/lit8 p6, p6, 0x4

    .line 23
    .line 24
    if-eqz p6, :cond_2

    .line 25
    .line 26
    sget-object p2, La0/Z;->b:La0/Z$a;

    .line 27
    .line 28
    invoke-virtual {p2}, La0/Z$a;->e()J

    .line 29
    .line 30
    .line 31
    move-result-wide p2

    .line 32
    :cond_2
    invoke-static {p2, p3}, La0/Z;->g(J)La0/Z;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    shr-int/lit8 p3, p5, 0x6

    .line 37
    .line 38
    and-int/lit8 p3, p3, 0xe

    .line 39
    .line 40
    invoke-static {p2, p4, p3}, LG/Q1;->i(Ljava/lang/Object;LG/m;I)LG/c2;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 45
    .line 46
    .line 47
    move-result-object p3

    .line 48
    invoke-static {p1}, LK0/h;->f(F)LK0/h;

    .line 49
    .line 50
    .line 51
    move-result-object p5

    .line 52
    const p6, -0x384098

    .line 53
    .line 54
    .line 55
    invoke-interface {p4, p6}, LG/m;->B(I)V

    .line 56
    .line 57
    .line 58
    invoke-interface {p4, p3}, LG/m;->W(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result p3

    .line 62
    invoke-interface {p4, p5}, LG/m;->W(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result p5

    .line 66
    or-int/2addr p3, p5

    .line 67
    invoke-interface {p4}, LG/m;->C()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p5

    .line 71
    if-nez p3, :cond_3

    .line 72
    .line 73
    sget-object p3, LG/m;->a:LG/m$a;

    .line 74
    .line 75
    invoke-virtual {p3}, LG/m$a;->a()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p3

    .line 79
    if-ne p5, p3, :cond_4

    .line 80
    .line 81
    :cond_3
    new-instance p5, LF/d;

    .line 82
    .line 83
    const/4 p3, 0x0

    .line 84
    invoke-direct {p5, p0, p1, p2, p3}, LF/d;-><init>(ZFLG/c2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 85
    .line 86
    .line 87
    invoke-interface {p4, p5}, LG/m;->u(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    :cond_4
    invoke-interface {p4}, LG/m;->V()V

    .line 91
    .line 92
    .line 93
    check-cast p5, LF/d;

    .line 94
    .line 95
    invoke-interface {p4}, LG/m;->V()V

    .line 96
    .line 97
    .line 98
    return-object p5
.end method
