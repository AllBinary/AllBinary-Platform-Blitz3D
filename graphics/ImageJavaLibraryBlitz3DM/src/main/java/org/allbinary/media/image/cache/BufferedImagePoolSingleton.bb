; jpackage org.allbinary.media.image.cache
; jclass BufferedImagePoolSingleton extends Object
Global BufferedImagePoolSingleton__sinit% = 0
Global BufferedImagePoolSingleton__sv_poolInterface% = 0
Function BufferedImagePoolSingleton__sget_poolInterface%()
    BufferedImagePoolSingleton__clinit()
    Return BufferedImagePoolSingleton__sv_poolInterface
    Return 0
End Function
Function BufferedImagePoolSingleton__sset_poolInterface%(v%)
    BufferedImagePoolSingleton__clinit()
    BufferedImagePoolSingleton__sv_poolInterface = v
    Return v
    Return 0
End Function
Function BufferedImagePoolSingleton__clinit%()
    Local l_logUtil%, l_commonStrings%, l_STATIC_BLOCK%, l_instance%, jt_0%, l_e%
    If (BufferedImagePoolSingleton__sinit <> 0) Then
        Return 0
    EndIf
    BufferedImagePoolSingleton__sinit = 1
    Object__clinit()
    BufferedImagePoolSingleton__sv_poolInterface = 0
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_STATIC_BLOCK = jr_str(jls_8573e08734022cd1)
    l_instance = jr_str(jls_ca1e26abde231b01)
    Repeat
        jm_putF_3__hSSS(l_logUtil, jgetf_START(l_commonStrings), l_instance, l_STATIC_BLOCK)
        If (jexc <> 0) Then
            Exit
        EndIf
        BufferedImagePoolSingleton__sset_poolInterface(PoolInterfaceFactory__s_getInstance_3__hOUU(BufferedImageCacheableFactory__new_0(), jgetf_VECTOR_POOL(PoolTypeFactory__s_getInstance_0()), jgetf_MAX_TIME_THOUSAND_MAX(CachePolicyFactory__s_getInstance_0())))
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
Function BufferedImagePoolSingleton__initFields%(this%)
    Return 0
    Return 0
End Function
Function BufferedImagePoolSingleton__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BufferedImagePoolSingleton__initFields(this)
    Return 0
    Return 0
End Function
Function BufferedImagePoolSingleton__new_0%()
    Local this%
    BufferedImagePoolSingleton__clinit()
    this = jnew(jcid_BufferedImagePoolSingleton, jsize_BufferedImagePoolSingleton)
    BufferedImagePoolSingleton__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BufferedImagePoolSingleton__s_getInstance_0%()
    BufferedImagePoolSingleton__clinit()
    Return BufferedImagePoolSingleton__sget_poolInterface()
    Return 0
    Return 0
End Function
; jstr jls_8573e08734022cd1 "Static Block"
; jstr jls_ca1e26abde231b01 "BufferedImagePoolSingleton"

