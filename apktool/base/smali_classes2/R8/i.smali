.class public final synthetic LR8/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:LR8/m;


# direct methods
.method public synthetic constructor <init>(LR8/m;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR8/i;->q:LR8/m;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LR8/i;->q:LR8/m;

    invoke-static {v0}, LR8/m;->j(LR8/m;)Lcom/facebook/react/z;

    move-result-object v0

    return-object v0
.end method
