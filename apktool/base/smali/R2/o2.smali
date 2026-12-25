.class public final synthetic LR2/o2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LR2/w2;


# direct methods
.method public synthetic constructor <init>(LR2/w2;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/o2;->q:LR2/w2;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, LR2/o2;->q:LR2/w2;

    invoke-static {v0}, LR2/w2;->Y0(LR2/w2;)V

    return-void
.end method
