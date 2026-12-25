.class public final synthetic LA8/s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LA8/t;


# direct methods
.method public synthetic constructor <init>(LA8/t;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LA8/s;->q:LA8/t;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, LA8/s;->q:LA8/t;

    invoke-static {v0}, LA8/t;->U0(LA8/t;)V

    return-void
.end method
