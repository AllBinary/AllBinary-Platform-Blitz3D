; jpackage org.allbinary.input.media.image.capture
; jclass CapturedBufferedImagesCacheSingleton extends Object
; jfield CapturedBufferedImagesCacheSingleton logUtil
Global CapturedBufferedImagesCacheSingleton__sinit% = 0
Global CapturedBufferedImagesCacheSingleton__sv_cacheInterface% = 0
Function CapturedBufferedImagesCacheSingleton__sget_cacheInterface%()
    CapturedBufferedImagesCacheSingleton__clinit()
    Return CapturedBufferedImagesCacheSingleton__sv_cacheInterface
    Return 0
End Function
Function CapturedBufferedImagesCacheSingleton__sset_cacheInterface%(v%)
    CapturedBufferedImagesCacheSingleton__clinit()
    CapturedBufferedImagesCacheSingleton__sv_cacheInterface = v
    Return v
    Return 0
End Function
Function CapturedBufferedImagesCacheSingleton__clinit%()
    Local l_logUtil%, l_commonStrings%, l_STATIC_BLOCK%, l_instance%, jt_0%, l_e%
    If (CapturedBufferedImagesCacheSingleton__sinit <> 0) Then
        Return 0
    EndIf
    CapturedBufferedImagesCacheSingleton__sinit = 1
    Object__clinit()
    CapturedBufferedImagesCacheSingleton__sv_cacheInterface = 0
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_STATIC_BLOCK = jr_str(jls_8573e08734022cd1)
    l_instance = jr_str(jls_52f51bd88fd860ad)
    Repeat
        jm_putF_3__hSSS(l_logUtil, jgetf_START(l_commonStrings), l_instance, l_STATIC_BLOCK)
        If (jexc <> 0) Then
            Exit
        EndIf
        CapturedBufferedImagesCacheSingleton__sset_cacheInterface(CacheInterfaceFactory__s_getInstance_2__hUU((jgetf_SET(CacheTypeFactory__s_getInstance_0())), (jgetf_ONE_MINUTE_FIVE_MAX(CachePolicyFactory__s_getInstance_0()))))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSSS(l_logUtil, jgetf_END(l_commonStrings), l_instance, l_STATIC_BLOCK)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSSSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), l_instance, l_STATIC_BLOCK, l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CapturedBufferedImagesCacheSingleton__initFields%(this%)
    CapturedBufferedImagesCacheSingleton__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CapturedBufferedImagesCacheSingleton__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CapturedBufferedImagesCacheSingleton__initFields(this)
    Return 0
    Return 0
End Function
Function CapturedBufferedImagesCacheSingleton__new_0%()
    Local this%
    CapturedBufferedImagesCacheSingleton__clinit()
    this = jnew(jcid_CapturedBufferedImagesCacheSingleton, jsize_CapturedBufferedImagesCacheSingleton)
    CapturedBufferedImagesCacheSingleton__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CapturedBufferedImagesCacheSingleton__s_getInstance_0%()
    CapturedBufferedImagesCacheSingleton__clinit()
    Return CapturedBufferedImagesCacheSingleton__sget_cacheInterface()
    Return 0
    Return 0
End Function
; jstr jls_52f51bd88fd860ad "CapturedBufferedImagesCacheSingleton"
; jstr jls_8573e08734022cd1 "Static Block"

