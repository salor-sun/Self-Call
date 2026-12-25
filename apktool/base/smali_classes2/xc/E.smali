.class public final synthetic Lxc/E;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic q:Lbb/D;

.field public final synthetic r:Z


# direct methods
.method public synthetic constructor <init>(Lbb/D;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lxc/E;->q:Lbb/D;

    iput-boolean p2, p0, Lxc/E;->r:Z

    return-void
.end method


# virtual methods
.method public final w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lxc/E;->q:Lbb/D;

    iget-boolean v1, p0, Lxc/E;->r:Z

    check-cast p1, LQa/i;

    check-cast p2, LQa/i$b;

    invoke-static {v0, v1, p1, p2}, Lxc/H;->a(Lbb/D;ZLQa/i;LQa/i$b;)LQa/i;

    move-result-object p1

    return-object p1
.end method
