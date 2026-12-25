.class public final synthetic LG/i1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:Lq/P;

.field public final synthetic r:LG/Q;


# direct methods
.method public synthetic constructor <init>(Lq/P;LG/Q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LG/i1;->q:Lq/P;

    iput-object p2, p0, LG/i1;->r:LG/Q;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LG/i1;->q:Lq/P;

    iget-object v1, p0, LG/i1;->r:LG/Q;

    invoke-static {v0, v1}, LG/j1;->x(Lq/P;LG/Q;)LMa/D;

    move-result-object v0

    return-object v0
.end method
