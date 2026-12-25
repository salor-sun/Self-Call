.class public final Lo0/E;
.super Lo0/d0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo0/E$a;,
        Lo0/E$b;
    }
.end annotation


# static fields
.field public static final q0:Lo0/E$a;

.field private static final r0:La0/m0;


# instance fields
.field private m0:Lo0/D;

.field private n0:LK0/b;

.field private o0:Lo0/T;

.field private p0:Landroidx/compose/ui/layout/b;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lo0/E$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lo0/E$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lo0/E;->q0:Lo0/E$a;

    .line 8
    .line 9
    invoke-static {}, La0/K;->a()La0/m0;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget-object v1, La0/Z;->b:La0/Z$a;

    .line 14
    .line 15
    invoke-virtual {v1}, La0/Z$a;->b()J

    .line 16
    .line 17
    .line 18
    move-result-wide v1

    .line 19
    invoke-interface {v0, v1, v2}, La0/m0;->t(J)V

    .line 20
    .line 21
    .line 22
    const/high16 v1, 0x3f800000    # 1.0f

    .line 23
    .line 24
    invoke-interface {v0, v1}, La0/m0;->E(F)V

    .line 25
    .line 26
    .line 27
    sget-object v1, La0/n0;->a:La0/n0$a;

    .line 28
    .line 29
    invoke-virtual {v1}, La0/n0$a;->b()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    invoke-interface {v0, v1}, La0/m0;->D(I)V

    .line 34
    .line 35
    .line 36
    sput-object v0, Lo0/E;->r0:La0/m0;

    .line 37
    .line 38
    return-void
.end method

.method public constructor <init>(Lo0/I;Lo0/D;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Lo0/d0;-><init>(Lo0/I;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lo0/E;->m0:Lo0/D;

    .line 5
    .line 6
    invoke-virtual {p1}, Lo0/I;->h0()Lo0/I;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const/4 v0, 0x0

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    new-instance p1, Lo0/E$b;

    .line 14
    .line 15
    invoke-direct {p1, p0}, Lo0/E$b;-><init>(Lo0/E;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object p1, v0

    .line 20
    :goto_0
    iput-object p1, p0, Lo0/E;->o0:Lo0/T;

    .line 21
    .line 22
    invoke-interface {p2}, Lo0/j;->e0()Landroidx/compose/ui/e$c;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    const/16 v1, 0x200

    .line 27
    .line 28
    invoke-static {v1}, Lo0/f0;->a(I)I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    invoke-virtual {p1}, Landroidx/compose/ui/e$c;->o1()I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    and-int/2addr p1, v1

    .line 37
    if-eqz p1, :cond_1

    .line 38
    .line 39
    new-instance p1, Landroidx/compose/ui/layout/b;

    .line 40
    .line 41
    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.layout.ApproachLayoutModifierNode"

    .line 42
    .line 43
    invoke-static {p2, v1}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-static {p2}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    invoke-direct {p1, p0, v0}, Landroidx/compose/ui/layout/b;-><init>(Lo0/E;Landroidx/compose/ui/layout/a;)V

    .line 50
    .line 51
    .line 52
    move-object v0, p1

    .line 53
    :cond_1
    iput-object v0, p0, Lo0/E;->p0:Landroidx/compose/ui/layout/b;

    .line 54
    .line 55
    return-void
.end method

.method public static final synthetic m3(Lo0/E;)Landroidx/compose/ui/layout/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lo0/E;->p0:Landroidx/compose/ui/layout/b;

    .line 2
    .line 3
    return-object p0
.end method

.method private final p3()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lo0/S;->z1()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0}, Lo0/d0;->M2()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lo0/E;->p0:Landroidx/compose/ui/layout/b;

    .line 12
    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0}, Lo0/d0;->q1()Lm0/t;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v0}, Lm0/t;->z()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lo0/E;->o3()Lo0/d0;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-virtual {v0, v1}, Lo0/d0;->W2(Z)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_1
    invoke-virtual {v0}, Landroidx/compose/ui/layout/b;->a()Landroidx/compose/ui/layout/a;

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Lo0/S;->s1()Landroidx/compose/ui/layout/m$a;

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, Lo0/E;->m2()Lo0/T;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Lo0/T;->N1()Lm0/p;

    .line 45
    .line 46
    .line 47
    const/4 v0, 0x0

    .line 48
    throw v0
.end method


# virtual methods
.method protected I0(JFLd0/c;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lo0/d0;->I0(JFLd0/c;)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lo0/E;->p3()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method protected J0(JFLkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lo0/d0;->J0(JFLkotlin/jvm/functions/Function1;)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lo0/E;->p3()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public Q2(La0/S;Ld0/c;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lo0/E;->o3()Lo0/d0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2}, Lo0/d0;->Y1(La0/S;Ld0/c;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lo0/d0;->p1()Lo0/I;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    invoke-static {p2}, Lo0/M;->b(Lo0/I;)Lo0/n0;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    invoke-interface {p2}, Lo0/n0;->getShowLayoutBounds()Z

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    if-eqz p2, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0}, Lo0/d0;->s2()Lo0/d0;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    if-eqz p2, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0}, Lo0/d0;->g()J

    .line 29
    .line 30
    .line 31
    move-result-wide v0

    .line 32
    invoke-virtual {p2}, Lo0/d0;->g()J

    .line 33
    .line 34
    .line 35
    move-result-wide v2

    .line 36
    invoke-static {v0, v1, v2, v3}, LK0/r;->e(JJ)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_0

    .line 41
    .line 42
    invoke-virtual {p2}, Lo0/d0;->t1()J

    .line 43
    .line 44
    .line 45
    move-result-wide v0

    .line 46
    sget-object p2, LK0/n;->b:LK0/n$a;

    .line 47
    .line 48
    invoke-virtual {p2}, LK0/n$a;->b()J

    .line 49
    .line 50
    .line 51
    move-result-wide v2

    .line 52
    invoke-static {v0, v1, v2, v3}, LK0/n;->f(JJ)Z

    .line 53
    .line 54
    .line 55
    move-result p2

    .line 56
    if-nez p2, :cond_1

    .line 57
    .line 58
    :cond_0
    sget-object p2, Lo0/E;->r0:La0/m0;

    .line 59
    .line 60
    invoke-virtual {p0, p1, p2}, Lo0/d0;->Z1(La0/S;La0/m0;)V

    .line 61
    .line 62
    .line 63
    :cond_1
    return-void
.end method

.method public U(J)Landroidx/compose/ui/layout/m;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lo0/d0;->i2()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object p1, p0, Lo0/E;->n0:LK0/b;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, LK0/b;->q()J

    .line 12
    .line 13
    .line 14
    move-result-wide p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 17
    .line 18
    const-string p2, "Lookahead constraints cannot be null in approach pass."

    .line 19
    .line 20
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p1

    .line 24
    :cond_1
    :goto_0
    invoke-static {p0, p1, p2}, Lo0/d0;->T1(Lo0/d0;J)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0}, Lo0/E;->m3(Lo0/E;)Landroidx/compose/ui/layout/b;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    if-nez v0, :cond_2

    .line 32
    .line 33
    invoke-virtual {p0}, Lo0/E;->n3()Lo0/D;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {p0}, Lo0/E;->o3()Lo0/d0;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-interface {v0, p0, v1, p1, p2}, Lo0/D;->d0(Landroidx/compose/ui/layout/j;Lm0/r;J)Lm0/t;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p0, p1}, Lo0/d0;->X2(Lm0/t;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, Lo0/d0;->L2()V

    .line 49
    .line 50
    .line 51
    return-object p0

    .line 52
    :cond_2
    invoke-virtual {v0}, Landroidx/compose/ui/layout/b;->a()Landroidx/compose/ui/layout/a;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0}, Landroidx/compose/ui/layout/b;->o()J

    .line 56
    .line 57
    .line 58
    const/4 p1, 0x0

    .line 59
    throw p1
.end method

.method public b2()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo0/E;->m2()Lo0/T;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lo0/E$b;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lo0/E$b;-><init>(Lo0/E;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, Lo0/E;->s3(Lo0/T;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public c1(Lm0/a;)I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo0/E;->m2()Lo0/T;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lo0/T;->J1(Lm0/a;)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1

    .line 12
    :cond_0
    invoke-static {p0, p1}, Lo0/F;->a(Lo0/S;Lm0/a;)I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    return p1
.end method

.method public m2()Lo0/T;
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/E;->o0:Lo0/T;

    .line 2
    .line 3
    return-object v0
.end method

.method public final n3()Lo0/D;
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/E;->m0:Lo0/D;

    .line 2
    .line 3
    return-object v0
.end method

.method public final o3()Lo0/d0;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo0/d0;->s2()Lo0/d0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public final q3(Lo0/D;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lo0/E;->m0:Lo0/D;

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_2

    .line 8
    .line 9
    invoke-interface {p1}, Lo0/j;->e0()Landroidx/compose/ui/e$c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/16 v1, 0x200

    .line 14
    .line 15
    invoke-static {v1}, Lo0/f0;->a(I)I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-virtual {v0}, Landroidx/compose/ui/e$c;->o1()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    and-int/2addr v0, v1

    .line 24
    const/4 v1, 0x0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    const-string v0, "null cannot be cast to non-null type androidx.compose.ui.layout.ApproachLayoutModifierNode"

    .line 28
    .line 29
    invoke-static {p1, v0}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-static {p1}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lo0/E;->p0:Landroidx/compose/ui/layout/b;

    .line 36
    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    invoke-static {p1}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v1}, Landroidx/compose/ui/layout/b;->y(Landroidx/compose/ui/layout/a;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    new-instance v0, Landroidx/compose/ui/layout/b;

    .line 47
    .line 48
    invoke-static {p1}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-direct {v0, p0, v1}, Landroidx/compose/ui/layout/b;-><init>(Lo0/E;Landroidx/compose/ui/layout/a;)V

    .line 52
    .line 53
    .line 54
    :goto_0
    iput-object v0, p0, Lo0/E;->p0:Landroidx/compose/ui/layout/b;

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_1
    iput-object v1, p0, Lo0/E;->p0:Landroidx/compose/ui/layout/b;

    .line 58
    .line 59
    :cond_2
    :goto_1
    iput-object p1, p0, Lo0/E;->m0:Lo0/D;

    .line 60
    .line 61
    return-void
.end method

.method public r2()Landroidx/compose/ui/e$c;
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/E;->m0:Lo0/D;

    .line 2
    .line 3
    invoke-interface {v0}, Lo0/j;->e0()Landroidx/compose/ui/e$c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final r3(LK0/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo0/E;->n0:LK0/b;

    .line 2
    .line 3
    return-void
.end method

.method protected s3(Lo0/T;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo0/E;->o0:Lo0/T;

    .line 2
    .line 3
    return-void
.end method
