.class public final synthetic LR2/z;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LR2/D;

.field public final synthetic r:LR2/A;


# direct methods
.method public synthetic constructor <init>(LR2/D;LR2/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/z;->q:LR2/D;

    iput-object p2, p0, LR2/z;->r:LR2/A;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LR2/z;->q:LR2/D;

    iget-object v1, p0, LR2/z;->r:LR2/A;

    invoke-static {v0, v1}, LR2/A$a;->a(LR2/D;LR2/A;)V

    return-void
.end method
