.class public final synthetic LB9/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHc/v;


# instance fields
.field public final synthetic a:LB9/b;


# direct methods
.method public synthetic constructor <init>(LB9/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LB9/c;->a:LB9/b;

    return-void
.end method


# virtual methods
.method public final a(LHc/v$a;)LHc/D;
    .locals 1

    .line 1
    iget-object v0, p0, LB9/c;->a:LB9/b;

    invoke-static {v0, p1}, Lexpo/modules/image/okhttp/a;->d(LB9/b;LHc/v$a;)LHc/D;

    move-result-object p1

    return-object p1
.end method
