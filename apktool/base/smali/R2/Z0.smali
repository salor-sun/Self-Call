.class public final synthetic LR2/Z0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LR2/N1;

.field public final synthetic r:I


# direct methods
.method public synthetic constructor <init>(LR2/N1;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/Z0;->q:LR2/N1;

    iput p2, p0, LR2/Z0;->r:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LR2/Z0;->q:LR2/N1;

    iget v1, p0, LR2/Z0;->r:I

    invoke-static {v0, v1}, LR2/N1;->F2(LR2/N1;I)V

    return-void
.end method
