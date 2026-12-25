.class public final synthetic LG1/s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Handler$Callback;


# instance fields
.field public final synthetic q:LG1/u;


# direct methods
.method public synthetic constructor <init>(LG1/u;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LG1/s;->q:LG1/u;

    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LG1/s;->q:LG1/u;

    invoke-static {v0, p1}, LG1/u;->b(LG1/u;Landroid/os/Message;)Z

    move-result p1

    return p1
.end method
