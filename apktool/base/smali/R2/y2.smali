.class public final synthetic LR2/y2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Handler$Callback;


# instance fields
.field public final synthetic q:LR2/w2$c;


# direct methods
.method public synthetic constructor <init>(LR2/w2$c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/y2;->q:LR2/w2$c;

    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LR2/y2;->q:LR2/w2$c;

    invoke-static {v0, p1}, LR2/w2$c;->o(LR2/w2$c;Landroid/os/Message;)Z

    move-result p1

    return p1
.end method
