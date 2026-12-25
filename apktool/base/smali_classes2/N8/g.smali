.class public final synthetic LN8/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:LN8/h$b;

.field public final synthetic r:Lab/a;


# direct methods
.method public synthetic constructor <init>(LN8/h$b;Lab/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LN8/g;->q:LN8/h$b;

    iput-object p2, p0, LN8/g;->r:Lab/a;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LN8/g;->q:LN8/h$b;

    iget-object v1, p0, LN8/g;->r:Lab/a;

    invoke-static {v0, v1}, LN8/h;->a(LN8/h$b;Lab/a;)LMa/D;

    move-result-object v0

    return-object v0
.end method
