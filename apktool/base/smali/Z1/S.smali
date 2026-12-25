.class public final synthetic LZ1/S;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LZ1/W;


# direct methods
.method public synthetic constructor <init>(LZ1/W;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LZ1/S;->q:LZ1/W;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, LZ1/S;->q:LZ1/W;

    invoke-static {v0}, LZ1/W;->z(LZ1/W;)V

    return-void
.end method
