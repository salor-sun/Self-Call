.class public final synthetic LA8/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LA8/m;


# direct methods
.method public synthetic constructor <init>(LA8/m;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LA8/l;->q:LA8/m;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, LA8/l;->q:LA8/m;

    invoke-static {v0}, LA8/m;->U0(LA8/m;)V

    return-void
.end method
