.class public final synthetic Lm2/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh2/e$d;


# instance fields
.field public final synthetic a:Lh2/y;


# direct methods
.method public synthetic constructor <init>(Lh2/y;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lm2/a;->a:Lh2/y;

    return-void
.end method


# virtual methods
.method public final a(J)J
    .locals 1

    .line 1
    iget-object v0, p0, Lm2/a;->a:Lh2/y;

    invoke-virtual {v0, p1, p2}, Lh2/y;->i(J)J

    move-result-wide p1

    return-wide p1
.end method
