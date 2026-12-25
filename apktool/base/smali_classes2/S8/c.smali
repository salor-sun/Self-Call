.class public final synthetic LS8/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LI9/c;


# instance fields
.field public final synthetic a:Lb9/d;


# direct methods
.method public synthetic constructor <init>(Lb9/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LS8/c;->a:Lb9/d;

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/Map;)V
    .locals 1

    .line 1
    iget-object v0, p0, LS8/c;->a:Lb9/d;

    invoke-static {v0, p1}, LS8/e;->l(Lb9/d;Ljava/util/Map;)V

    return-void
.end method
