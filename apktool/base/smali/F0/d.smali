.class public final synthetic LF0/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/p;


# instance fields
.field public final synthetic q:LF0/e;


# direct methods
.method public synthetic constructor <init>(LF0/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LF0/d;->q:LF0/e;

    return-void
.end method


# virtual methods
.method public final g(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LF0/d;->q:LF0/e;

    check-cast p1, LB0/h;

    check-cast p2, LB0/r;

    check-cast p3, LB0/p;

    check-cast p4, LB0/q;

    invoke-static {v0, p1, p2, p3, p4}, LF0/e;->d(LF0/e;LB0/h;LB0/r;LB0/p;LB0/q;)Landroid/graphics/Typeface;

    move-result-object p1

    return-object p1
.end method
