.class final Landroidx/compose/ui/tooling/PreviewActivity$b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/tooling/PreviewActivity$b;->a(LG/m;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic q:[Ljava/lang/Object;

.field final synthetic r:LG/x0;


# direct methods
.method constructor <init>([Ljava/lang/Object;LG/x0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/compose/ui/tooling/PreviewActivity$b$a;->q:[Ljava/lang/Object;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/compose/ui/tooling/PreviewActivity$b$a;->r:LG/x0;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic a(LG/x0;[Ljava/lang/Object;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/tooling/PreviewActivity$b$a;->d(LG/x0;[Ljava/lang/Object;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method private static final d(LG/x0;[Ljava/lang/Object;)LMa/D;
    .locals 1

    .line 1
    invoke-interface {p0}, LG/x0;->d()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, 0x1

    .line 6
    .line 7
    array-length p1, p1

    .line 8
    rem-int/2addr v0, p1

    .line 9
    invoke-interface {p0, v0}, LG/x0;->f(I)V

    .line 10
    .line 11
    .line 12
    sget-object p0, LMa/D;->a:LMa/D;

    .line 13
    .line 14
    return-object p0
.end method


# virtual methods
.method public final b(LG/m;I)V
    .locals 14

    .line 1
    move-object v11, p1

    .line 2
    move/from16 v0, p2

    .line 3
    .line 4
    and-int/lit8 v1, v0, 0x3

    .line 5
    .line 6
    const/4 v2, 0x2

    .line 7
    if-eq v1, v2, :cond_0

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v1, 0x0

    .line 12
    :goto_0
    and-int/lit8 v2, v0, 0x1

    .line 13
    .line 14
    invoke-interface {p1, v1, v2}, LG/m;->p(ZI)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_5

    .line 19
    .line 20
    invoke-static {}, LG/w;->L()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    const/4 v1, -0x1

    .line 27
    const-string v2, "androidx.compose.ui.tooling.PreviewActivity.setParameterizedContent.<anonymous>.<anonymous> (PreviewActivity.android.kt:117)"

    .line 28
    .line 29
    const v3, 0x392326a5

    .line 30
    .line 31
    .line 32
    invoke-static {v3, v0, v1, v2}, LG/w;->U(IIILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    sget-object v0, LJ0/b;->a:LJ0/b;

    .line 36
    .line 37
    invoke-virtual {v0}, LJ0/b;->a()Lkotlin/jvm/functions/Function2;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    iget-object v1, p0, Landroidx/compose/ui/tooling/PreviewActivity$b$a;->q:[Ljava/lang/Object;

    .line 42
    .line 43
    invoke-interface {p1, v1}, LG/m;->E(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    iget-object v2, p0, Landroidx/compose/ui/tooling/PreviewActivity$b$a;->r:LG/x0;

    .line 48
    .line 49
    iget-object v3, p0, Landroidx/compose/ui/tooling/PreviewActivity$b$a;->q:[Ljava/lang/Object;

    .line 50
    .line 51
    invoke-interface {p1}, LG/m;->C()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    if-nez v1, :cond_2

    .line 56
    .line 57
    sget-object v1, LG/m;->a:LG/m$a;

    .line 58
    .line 59
    invoke-virtual {v1}, LG/m$a;->a()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    if-ne v4, v1, :cond_3

    .line 64
    .line 65
    :cond_2
    new-instance v4, Landroidx/compose/ui/tooling/a;

    .line 66
    .line 67
    invoke-direct {v4, v2, v3}, Landroidx/compose/ui/tooling/a;-><init>(LG/x0;[Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    invoke-interface {p1, v4}, LG/m;->u(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    :cond_3
    move-object v1, v4

    .line 74
    check-cast v1, Lab/a;

    .line 75
    .line 76
    const/4 v12, 0x6

    .line 77
    const/16 v13, 0x1fc

    .line 78
    .line 79
    const/4 v2, 0x0

    .line 80
    const/4 v3, 0x0

    .line 81
    const/4 v4, 0x0

    .line 82
    const/4 v5, 0x0

    .line 83
    const-wide/16 v6, 0x0

    .line 84
    .line 85
    const-wide/16 v8, 0x0

    .line 86
    .line 87
    const/4 v10, 0x0

    .line 88
    invoke-static/range {v0 .. v13}, LE/E;->a(Lkotlin/jvm/functions/Function2;Lab/a;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;Lw/k;La0/x0;JJLE/D;LG/m;II)V

    .line 89
    .line 90
    .line 91
    invoke-static {}, LG/w;->L()Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-eqz v0, :cond_4

    .line 96
    .line 97
    invoke-static {}, LG/w;->T()V

    .line 98
    .line 99
    .line 100
    :cond_4
    return-void

    .line 101
    :cond_5
    invoke-interface {p1}, LG/m;->M()V

    .line 102
    .line 103
    .line 104
    return-void
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LG/m;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/tooling/PreviewActivity$b$a;->b(LG/m;I)V

    .line 10
    .line 11
    .line 12
    sget-object p1, LMa/D;->a:LMa/D;

    .line 13
    .line 14
    return-object p1
.end method
