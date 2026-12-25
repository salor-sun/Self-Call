.class public final synthetic LB2/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements La8/e;


# instance fields
.field public final synthetic q:LB2/h;


# direct methods
.method public synthetic constructor <init>(LB2/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LB2/e;->q:LB2/h;

    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LB2/e;->q:LB2/h;

    check-cast p1, LB2/t;

    invoke-virtual {v0, p1}, LB2/h;->u(LB2/t;)LB2/t;

    move-result-object p1

    return-object p1
.end method
