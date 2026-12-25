.class public final synthetic LI0/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:LI0/o;


# direct methods
.method public synthetic constructor <init>(LI0/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LI0/n;->q:LI0/o;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LI0/n;->q:LI0/o;

    invoke-static {v0}, LI0/o;->c(LI0/o;)LI0/o;

    move-result-object v0

    return-object v0
.end method
