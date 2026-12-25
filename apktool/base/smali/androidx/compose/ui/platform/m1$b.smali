.class public final Landroidx/compose/ui/platform/m1$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/platform/m1;->b(Landroid/view/View;LQa/i;Landroidx/lifecycle/k;)LG/j1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/platform/m1$b$a;
    }
.end annotation


# instance fields
.field final synthetic q:Lxc/N;

.field final synthetic r:LG/M0;

.field final synthetic s:LG/j1;

.field final synthetic t:Lbb/D;

.field final synthetic u:Landroid/view/View;


# direct methods
.method constructor <init>(Lxc/N;LG/M0;LG/j1;Lbb/D;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/compose/ui/platform/m1$b;->q:Lxc/N;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/compose/ui/platform/m1$b;->r:LG/M0;

    .line 4
    .line 5
    iput-object p3, p0, Landroidx/compose/ui/platform/m1$b;->s:LG/j1;

    .line 6
    .line 7
    iput-object p4, p0, Landroidx/compose/ui/platform/m1$b;->t:Lbb/D;

    .line 8
    .line 9
    iput-object p5, p0, Landroidx/compose/ui/platform/m1$b;->u:Landroid/view/View;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public j(Landroidx/lifecycle/r;Landroidx/lifecycle/k$a;)V
    .locals 10

    .line 1
    sget-object v0, Landroidx/compose/ui/platform/m1$b$a;->a:[I

    .line 2
    .line 3
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    aget p2, v0, p2

    .line 8
    .line 9
    packed-switch p2, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    new-instance p1, LMa/n;

    .line 13
    .line 14
    invoke-direct {p1}, LMa/n;-><init>()V

    .line 15
    .line 16
    .line 17
    throw p1

    .line 18
    :pswitch_0
    return-void

    .line 19
    :pswitch_1
    iget-object p1, p0, Landroidx/compose/ui/platform/m1$b;->s:LG/j1;

    .line 20
    .line 21
    invoke-virtual {p1}, LG/j1;->g0()V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :pswitch_2
    iget-object p1, p0, Landroidx/compose/ui/platform/m1$b;->s:LG/j1;

    .line 26
    .line 27
    invoke-virtual {p1}, LG/j1;->w0()V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :pswitch_3
    iget-object p1, p0, Landroidx/compose/ui/platform/m1$b;->r:LG/M0;

    .line 32
    .line 33
    if-eqz p1, :cond_0

    .line 34
    .line 35
    invoke-virtual {p1}, LG/M0;->c()V

    .line 36
    .line 37
    .line 38
    :cond_0
    iget-object p1, p0, Landroidx/compose/ui/platform/m1$b;->s:LG/j1;

    .line 39
    .line 40
    invoke-virtual {p1}, LG/j1;->M0()V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :pswitch_4
    iget-object v0, p0, Landroidx/compose/ui/platform/m1$b;->q:Lxc/N;

    .line 45
    .line 46
    sget-object v2, Lxc/P;->t:Lxc/P;

    .line 47
    .line 48
    new-instance v3, Landroidx/compose/ui/platform/m1$b$b;

    .line 49
    .line 50
    iget-object v4, p0, Landroidx/compose/ui/platform/m1$b;->t:Lbb/D;

    .line 51
    .line 52
    iget-object v5, p0, Landroidx/compose/ui/platform/m1$b;->s:LG/j1;

    .line 53
    .line 54
    iget-object v8, p0, Landroidx/compose/ui/platform/m1$b;->u:Landroid/view/View;

    .line 55
    .line 56
    const/4 v9, 0x0

    .line 57
    move-object v7, p0

    .line 58
    move-object v6, p1

    .line 59
    invoke-direct/range {v3 .. v9}, Landroidx/compose/ui/platform/m1$b$b;-><init>(Lbb/D;LG/j1;Landroidx/lifecycle/r;Landroidx/compose/ui/platform/m1$b;Landroid/view/View;LQa/e;)V

    .line 60
    .line 61
    .line 62
    const/4 v4, 0x1

    .line 63
    const/4 v5, 0x0

    .line 64
    const/4 v1, 0x0

    .line 65
    invoke-static/range {v0 .. v5}, Lxc/i;->d(Lxc/N;LQa/i;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxc/w0;

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method
