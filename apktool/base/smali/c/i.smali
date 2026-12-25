.class public final synthetic Lc/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/o;


# instance fields
.field public final synthetic q:Lc/w;

.field public final synthetic r:Lc/j;


# direct methods
.method public synthetic constructor <init>(Lc/w;Lc/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/i;->q:Lc/w;

    iput-object p2, p0, Lc/i;->r:Lc/j;

    return-void
.end method


# virtual methods
.method public final j(Landroidx/lifecycle/r;Landroidx/lifecycle/k$a;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lc/i;->q:Lc/w;

    iget-object v1, p0, Lc/i;->r:Lc/j;

    invoke-static {v0, v1, p1, p2}, Lc/j;->B(Lc/w;Lc/j;Landroidx/lifecycle/r;Landroidx/lifecycle/k$a;)V

    return-void
.end method
