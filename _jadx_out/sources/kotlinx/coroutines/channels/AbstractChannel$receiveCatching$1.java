package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AbstractChannel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m56k = 3, m57mv = {1, 6, 0}, m59xi = 48)
@DebugMetadata(m63c = "kotlinx.coroutines.channels.AbstractChannel", m64f = "AbstractChannel.kt", m65i = {}, m66l = {633}, m67m = "receiveCatching-JP2dKIU", m68n = {}, m69s = {})
final class AbstractChannel$receiveCatching$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AbstractChannel<E> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AbstractChannel$receiveCatching$1(AbstractChannel<E> abstractChannel, Continuation<? super AbstractChannel$receiveCatching$1> continuation) {
        super(continuation);
        this.this$0 = abstractChannel;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo1614receiveCatchingJP2dKIU = this.this$0.mo1614receiveCatchingJP2dKIU(this);
        return objMo1614receiveCatchingJP2dKIU == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo1614receiveCatchingJP2dKIU : ChannelResult.m1621boximpl(objMo1614receiveCatchingJP2dKIU);
    }
}
