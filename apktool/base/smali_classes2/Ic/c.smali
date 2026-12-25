.class public final synthetic LIc/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHc/r$c;


# instance fields
.field public final synthetic a:LHc/r;


# direct methods
.method public synthetic constructor <init>(LHc/r;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LIc/c;->a:LHc/r;

    return-void
.end method


# virtual methods
.method public final a(LHc/e;)LHc/r;
    .locals 1

    .line 1
    iget-object v0, p0, LIc/c;->a:LHc/r;

    invoke-static {v0, p1}, LIc/e;->a(LHc/r;LHc/e;)LHc/r;

    move-result-object p1

    return-object p1
.end method
