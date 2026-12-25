.class public final synthetic Lj5/w;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:Lj5/x$a;

.field public final synthetic r:Z


# direct methods
.method public synthetic constructor <init>(Lj5/x$a;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lj5/w;->q:Lj5/x$a;

    iput-boolean p2, p0, Lj5/w;->r:Z

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lj5/w;->q:Lj5/x$a;

    iget-boolean v1, p0, Lj5/w;->r:Z

    invoke-static {v0, v1}, Lj5/x$a;->a(Lj5/x$a;Z)LMa/D;

    move-result-object v0

    return-object v0
.end method
