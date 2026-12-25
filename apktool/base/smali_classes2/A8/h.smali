.class public final synthetic LA8/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:LA8/d;


# direct methods
.method public synthetic constructor <init>(LA8/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LA8/h;->q:LA8/d;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LA8/h;->q:LA8/d;

    invoke-static {v0}, LA8/i;->a(LA8/d;)LMa/D;

    move-result-object v0

    return-object v0
.end method
