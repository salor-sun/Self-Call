.class public final synthetic LR2/M6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LR2/N6;


# direct methods
.method public synthetic constructor <init>(LR2/N6;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/M6;->q:LR2/N6;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, LR2/M6;->q:LR2/N6;

    invoke-virtual {v0}, LR2/N6;->d()V

    return-void
.end method
