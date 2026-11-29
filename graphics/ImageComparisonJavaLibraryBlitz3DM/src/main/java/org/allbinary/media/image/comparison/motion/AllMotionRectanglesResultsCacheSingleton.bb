; jpackage org.allbinary.media.image.comparison.motion
; jclass AllMotionRectanglesResultsCacheSingleton extends Object
; jfield AllMotionRectanglesResultsCacheSingleton logUtil
Global AllMotionRectanglesResultsCacheSingleton__sinit% = 0
Global AllMotionRectanglesResultsCacheSingleton__sv_cacheInterface% = 0
Function AllMotionRectanglesResultsCacheSingleton__sget_cacheInterface%()
    AllMotionRectanglesResultsCacheSingleton__clinit()
    Return AllMotionRectanglesResultsCacheSingleton__sv_cacheInterface
    Return 0
End Function
Function AllMotionRectanglesResultsCacheSingleton__sset_cacheInterface%(v%)
    AllMotionRectanglesResultsCacheSingleton__clinit()
    AllMotionRectanglesResultsCacheSingleton__sv_cacheInterface = v
    Return v
    Return 0
End Function
Function AllMotionRectanglesResultsCacheSingleton__clinit%()
    Local l_logUtil%, l_commonStrings%, l_STATIC_BLOCK%, l_instance%, jt_0%, l_e%
    If (AllMotionRectanglesResultsCacheSingleton__sinit <> 0) Then
        Return 0
    EndIf
    AllMotionRectanglesResultsCacheSingleton__sinit = 1
    Object__clinit()
    AllMotionRectanglesResultsCacheSingleton__sv_cacheInterface = 0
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
        AllMotionRectanglesResultsCacheSingleton__sset_cacheInterface(CacheInterfaceFactory__s_getInstance_2__hUU(jgetf_CACHE(CacheTypeFactory__s_getInstance_0()), jgetf_ONE_MINUTE_FIVE_MAX(CachePolicyFactory__s_getInstance_0())))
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
Function AllMotionRectanglesResultsCacheSingleton__initFields%(this%)
    AllMotionRectanglesResultsCacheSingleton__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllMotionRectanglesResultsCacheSingleton__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllMotionRectanglesResultsCacheSingleton__initFields(this)
    Return 0
    Return 0
End Function
Function AllMotionRectanglesResultsCacheSingleton__new_0%()
    Local this%
    AllMotionRectanglesResultsCacheSingleton__clinit()
    this = jnew(jcid_AllMotionRectanglesResultsCacheSingleton, jsize_AllMotionRectanglesResultsCacheSingleton)
    AllMotionRectanglesResultsCacheSingleton__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllMotionRectanglesResultsCacheSingleton__s_getInstance_0%()
    AllMotionRectanglesResultsCacheSingleton__clinit()
    Return AllMotionRectanglesResultsCacheSingleton__sget_cacheInterface()
    Return 0
    Return 0
End Function
; jstr jls_8573e08734022cd1 "Static Block"
; jstr jls_fd1e39babc94045b "MotionRectanglesResultsCacheSingleton"

