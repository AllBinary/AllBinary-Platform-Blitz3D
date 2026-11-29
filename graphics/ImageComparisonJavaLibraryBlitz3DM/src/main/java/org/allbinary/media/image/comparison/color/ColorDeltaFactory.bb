; jpackage org.allbinary.media.image.comparison.color
; jclass ColorDeltaFactory extends Object
; jfield ColorDeltaFactory logUtil
Global ColorDeltaFactory__sinit% = 0
Global ColorDeltaFactory__sv_cacheInterface% = 0
Function ColorDeltaFactory__sget_cacheInterface%()
    ColorDeltaFactory__clinit()
    Return ColorDeltaFactory__sv_cacheInterface
    Return 0
End Function
Function ColorDeltaFactory__sset_cacheInterface%(v%)
    ColorDeltaFactory__clinit()
    ColorDeltaFactory__sv_cacheInterface = v
    Return v
    Return 0
End Function
Function ColorDeltaFactory__clinit%()
    Local l_logUtil%, l_commonStrings%, l_STATIC_BLOCK%, l_instance%, jt_0%, l_e%
    If (ColorDeltaFactory__sinit <> 0) Then
        Return 0
    EndIf
    ColorDeltaFactory__sinit = 1
    Object__clinit()
    ColorDeltaFactory__sv_cacheInterface = 0
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_STATIC_BLOCK = jr_str(jls_8573e08734022cd1)
    l_instance = jr_str(jls_58e07df87aa25d22)
    Repeat
        jm_putF_3__hSSS(l_logUtil, jgetf_START(l_commonStrings), l_instance, l_STATIC_BLOCK)
        If (jexc <> 0) Then
            Exit
        EndIf
        ColorDeltaFactory__sset_cacheInterface(CacheInterfaceFactory__s_getInstance_2__hUU(jgetf_CACHE(CacheTypeFactory__s_getInstance_0()), jgetf_THIRTY_MINUTES_TEN_THOUSAND_MAX(CachePolicyFactory__s_getInstance_0())))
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
Function ColorDeltaFactory__initFields%(this%)
    ColorDeltaFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ColorDeltaFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorDeltaFactory__initFields(this)
    Return 0
    Return 0
End Function
Function ColorDeltaFactory__new_0%()
    Local this%
    ColorDeltaFactory__clinit()
    this = jnew(jcid_ColorDeltaFactory, jsize_ColorDeltaFactory)
    ColorDeltaFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ColorDeltaFactory__s_getInstance_2__pII%(p_rgb1%, p_rgb2%)
    Local l_rgb1%, l_rgb2%, l_colorDelta%
    ColorDeltaFactory__clinit()
    l_rgb1 = p_rgb1
    l_rgb2 = p_rgb2
    l_colorDelta = jm_get_1__hU(ColorDeltaFactory__sget_cacheInterface(), ColorDelta__s_getKey_2__hII(l_rgb1, l_rgb2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_colorDelta = 0) Then
        l_colorDelta = ColorDelta__new_2(l_rgb1, l_rgb2)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_colorDelta
    Return 0
    Return 0
End Function
; jstr jls_58e07df87aa25d22 "ColorDeltaFactory"
; jstr jls_8573e08734022cd1 "Static Block"

