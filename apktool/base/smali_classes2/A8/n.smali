.class public final synthetic LA8/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LA8/o;


# direct methods
.method public synthetic constructor <init>(LA8/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LA8/n;->q:LA8/o;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, LA8/n;->q:LA8/o;

    invoke-static {v0}, LA8/o;->U0(LA8/o;)V

    return-void
.end method
