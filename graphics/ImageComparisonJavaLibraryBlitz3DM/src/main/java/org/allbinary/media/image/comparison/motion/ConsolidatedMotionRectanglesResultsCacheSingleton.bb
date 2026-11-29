; jpackage org.allbinary.media.image.comparison.motion
; jclass ConsolidatedMotionRectanglesResultsCacheSingleton extends Object
; jfield ConsolidatedMotionRectanglesResultsCacheSingleton logUtil
Global ConsolidatedMotionRectanglesResultsCacheSingleton__sinit% = 0
Global ConsolidatedMotionRectanglesResultsCacheSingleton__sv_cacheInterface% = 0
Function ConsolidatedMotionRectanglesResultsCacheSingleton__sget_cacheInterface%()
    ConsolidatedMotionRectanglesResultsCacheSingleton__clinit()
    Return ConsolidatedMotionRectanglesResultsCacheSingleton__sv_cacheInterface
    Return 0
End Function
Function ConsolidatedMotionRectanglesResultsCacheSingleton__sset_cacheInterface%(v%)
    ConsolidatedMotionRectanglesResultsCacheSingleton__clinit()
    ConsolidatedMotionRectanglesResultsCacheSingleton__sv_cacheInterface = v
    Return v
    Return 0
End Function
Function ConsolidatedMotionRectanglesResultsCacheSingleton__clinit%()
    Local l_logUtil%, l_commonStrings%, l_STATIC_BLOCK%, l_instance%, jt_0%, l_e%
    If (ConsolidatedMotionRectanglesResultsCacheSingleton__sinit <> 0) Then
        Return 0
    EndIf
    ConsolidatedMotionRectanglesResultsCacheSingleton__sinit = 1
    Object__clinit()
    ConsolidatedMotionRectanglesResultsCacheSingleton__sv_cacheInterface = 0
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_STATIC_BLOCK = jr_str(jls_8573e08734022cd1)
    l_instance = jr_str(jls_fd1e39babc94045b)
    Repeat
        jm_putF_3__hSSS(l_logUtil, jgetf_START(l_commonStrings), l_instance, l_STATIC_BLOCK)
        If (jexc <> 0) Then
            Exit
        EndIf
        ConsolidatedMotionRectanglesResultsCacheSingleton__sset_cacheInterface(CacheInterfaceFactory__s_getInstance_2__hUU(jgetf_CACHE(CacheTypeFactory__s_getInstance_0()), jgetf_ONE_MINUTE_FIVE_MAX(CachePolicyFactory__s_getInstance_0())))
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
Function ConsolidatedMotionRectanglesResultsCacheSingleton__initFields%(this%)
    ConsolidatedMotionRectanglesResultsCacheSingleton__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ConsolidatedMotionRectanglesResultsCacheSingleton__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ConsolidatedMotionRectanglesResultsCacheSingleton__initFields(this)
    Return 0
    Return 0
End Function
Function ConsolidatedMotionRectanglesResultsCacheSingleton__new_0%()
    Local this%
    ConsolidatedMotionRectanglesResultsCacheSingleton__clinit()
    this = jnew(jcid_ConsolidatedMotionRectanglesResultsCacheSingleton, jsize_ConsolidatedMotionRectanglesResultsCacheSingleton)
    ConsolidatedMotionRectanglesResultsCacheSingleton__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ConsolidatedMotionRectanglesResultsCacheSingleton__s_getInstance_0%()
    ConsolidatedMotionRectanglesResultsCacheSingleton__clinit()
    Return ConsolidatedMotionRectanglesResultsCacheSingleton__sget_cacheInterface()
    Return 0
    Return 0
End Function
; jstr jls_8573e08734022cd1 "Static Block"
; jstr jls_fd1e39babc94045b "MotionRectanglesResultsCacheSingleton"

