.class public final synthetic LB/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:LB/P;

.field public final synthetic r:Ly0/d;


# direct methods
.method public synthetic constructor <init>(LB/P;Ly0/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LB/h;->q:LB/P;

    iput-object p2, p0, LB/h;->r:Ly0/d;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LB/h;->q:LB/P;

    iget-object v1, p0, LB/h;->r:Ly0/d;

    invoke-static {v0, v1}, LB/o;->e(LB/P;Ly0/d;)Ly0/d;

    move-result-object v0

    return-object v0
.end method
