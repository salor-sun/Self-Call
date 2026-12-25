.class public final synthetic LR2/N4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LR2/R4;


# direct methods
.method public synthetic constructor <init>(LR2/R4;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/N4;->q:LR2/R4;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, LR2/N4;->q:LR2/R4;

    invoke-static {v0}, LR2/R4;->b(LR2/R4;)V

    return-void
.end method
