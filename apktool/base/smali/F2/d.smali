.class public final synthetic LF2/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LK1/g$a;


# instance fields
.field public final synthetic a:LF2/e;


# direct methods
.method public synthetic constructor <init>(LF2/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LF2/d;->a:LF2/e;

    return-void
.end method


# virtual methods
.method public final a(LK1/g;)V
    .locals 1

    .line 1
    iget-object v0, p0, LF2/d;->a:LF2/e;

    check-cast p1, LF2/e$c;

    invoke-virtual {v0, p1}, LF2/e;->q(LE2/p;)V

    return-void
.end method
