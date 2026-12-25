.class public final synthetic LB9/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le6/f;


# instance fields
.field public final synthetic a:LB9/b;


# direct methods
.method public synthetic constructor <init>(LB9/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LB9/d;->a:LB9/b;

    return-void
.end method


# virtual methods
.method public final a(JJZ)V
    .locals 6

    .line 1
    iget-object v0, p0, LB9/d;->a:LB9/b;

    move-wide v1, p1

    move-wide v3, p3

    move v5, p5

    invoke-static/range {v0 .. v5}, Lexpo/modules/image/okhttp/a;->c(LB9/b;JJZ)V

    return-void
.end method
