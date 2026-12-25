.class public final synthetic LR2/O4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LR2/R4;

.field public final synthetic r:LR2/c3;


# direct methods
.method public synthetic constructor <init>(LR2/R4;LR2/c3;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/O4;->q:LR2/R4;

    iput-object p2, p0, LR2/O4;->r:LR2/c3;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LR2/O4;->q:LR2/R4;

    iget-object v1, p0, LR2/O4;->r:LR2/c3;

    invoke-static {v0, v1}, LR2/R4;->c(LR2/R4;LR2/c3;)V

    return-void
.end method
