; jpackage org.allbinary.graphics.color
; jclass ColorCacheFactory extends Object
Global ColorCacheFactory__sinit% = 0
Global ColorCacheFactory__sv_cacheInterface% = 0
Function ColorCacheFactory__sget_cacheInterface%()
    ColorCacheFactory__clinit()
    Return ColorCacheFactory__sv_cacheInterface
    Return 0
End Function
Function ColorCacheFactory__sset_cacheInterface%(v%)
    ColorCacheFactory__clinit()
    ColorCacheFactory__sv_cacheInterface = v
    Return v
    Return 0
End Function
Function ColorCacheFactory__clinit%()
    Local l_logUtil%, l_commonStrings%, l_STATIC_BLOCK%, jt_0%, l_e%
    If (ColorCacheFactory__sinit <> 0) Then
        Return 0
    EndIf
    ColorCacheFactory__sinit = 1
    Object__clinit()
    ColorCacheFactory__sv_cacheInterface = 0
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_STATIC_BLOCK = jr_str(jls_8573e08734022cd1)
    Repeat
        jm_putF_3__hSUS(l_logUtil, jgetf_START(l_commonStrings), jr_str(jls_488ded7b3ab44e54), l_STATIC_BLOCK)
        If (jexc <> 0) Then
            Exit
        EndIf
        ColorCacheFactory__sset_cacheInterface(AutomaticCacheInterfaceFactory__s_getInstance_3__hOUU(ColorCacheableFactory__new_0(), jgetf_CACHE(CacheTypeFactory__s_getInstance_0()), jgetf_THIRTY_MINUTES_TEN_THOUSAND_MAX(CachePolicyFactory__s_getInstance_0())))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSUS(l_logUtil, jgetf_END(l_commonStrings), jr_str(jls_488ded7b3ab44e54), l_STATIC_BLOCK)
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
        jm_put_4__hSUSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), jr_str(jls_488ded7b3ab44e54), l_STATIC_BLOCK, l_e)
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
Function ColorCacheFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ColorCacheFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorCacheFactory__initFields(this)
    Return 0
    Return 0
End Function
Function ColorCacheFactory__new_0%()
    Local this%
    ColorCacheFactory__clinit()
    this = jnew(jcid_ColorCacheFactory, jsize_ColorCacheFactory)
    ColorCacheFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ColorCacheFactory__s_getInstance_0%()
    ColorCacheFactory__clinit()
    Return ColorCacheFactory__sget_cacheInterface()
    Return 0
    Return 0
End Function
; jstr jls_488ded7b3ab44e54 "ColorCacheFactory"
; jstr jls_8573e08734022cd1 "Static Block"

