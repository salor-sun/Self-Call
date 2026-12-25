.class public final synthetic Ly/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic q:Lm0/s;

.field public final synthetic r:Lab/o;


# direct methods
.method public synthetic constructor <init>(Lm0/s;Lab/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ly/l;->q:Lm0/s;

    iput-object p2, p0, Ly/l;->r:Lab/o;

    return-void
.end method


# virtual methods
.method public final w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Ly/l;->q:Lm0/s;

    iget-object v1, p0, Ly/l;->r:Lab/o;

    check-cast p1, Lm0/z;

    check-cast p2, LK0/b;

    invoke-static {v0, v1, p1, p2}, Ly/n;->a(Lm0/s;Lab/o;Lm0/z;LK0/b;)Lm0/t;

    move-result-object p1

    return-object p1
.end method
