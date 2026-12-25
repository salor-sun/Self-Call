.class public final Lw3/q$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw3/q;->a(Landroidx/lifecycle/k;LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic q:Lxc/m;


# direct methods
.method constructor <init>(Lxc/m;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw3/q$b;->q:Lxc/m;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onStart(Landroidx/lifecycle/r;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lw3/q$b;->q:Lxc/m;

    .line 2
    .line 3
    sget-object v0, LMa/q;->r:LMa/q$a;

    .line 4
    .line 5
    sget-object v0, LMa/D;->a:LMa/D;

    .line 6
    .line 7
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {p1, v0}, LQa/e;->H(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
