.class public final synthetic LR2/e2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LR2/w2;

.field public final synthetic r:LS2/n$j;


# direct methods
.method public synthetic constructor <init>(LR2/w2;LS2/n$j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/e2;->q:LR2/w2;

    iput-object p2, p0, LR2/e2;->r:LS2/n$j;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LR2/e2;->q:LR2/w2;

    iget-object v1, p0, LR2/e2;->r:LS2/n$j;

    invoke-static {v0, v1}, LR2/w2;->R0(LR2/w2;LS2/n$j;)V

    return-void
.end method
