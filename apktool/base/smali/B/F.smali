.class public final synthetic LB/F;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:LK0/p;


# direct methods
.method public synthetic constructor <init>(LK0/p;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LB/F;->q:LK0/p;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LB/F;->q:LK0/p;

    invoke-static {v0}, LB/P;->d(LK0/p;)LK0/n;

    move-result-object v0

    return-object v0
.end method
