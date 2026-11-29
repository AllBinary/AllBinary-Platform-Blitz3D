; jpackage org.allbinary.media.image.comparison.color
; jclass ColorDelta extends Object implements CacheableInterface
; jfield ColorDelta rgb1 rgb2 key
Global ColorDelta__sinit% = 0
Function ColorDelta__clinit%()
    If (ColorDelta__sinit <> 0) Then
        Return 0
    EndIf
    ColorDelta__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ColorDelta__initFields%(this%)
    Return 0
    Return 0
End Function
Function ColorDelta__init_2%(this%, p_rgb1%, p_rgb2%)
    Local l_rgb1%, l_rgb2%
    l_rgb1 = p_rgb1
    l_rgb2 = p_rgb2
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorDelta__initFields(this)
    jm_setRgb1_1__hI(this, l_rgb1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setRgb2_1__hI(this, l_rgb2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorDelta__uset_key(this, ColorDelta__s_getKey_2__hII(l_rgb1, l_rgb2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ColorDelta__new_2%(p_rgb1%, p_rgb2%)
    Local this%
    ColorDelta__clinit()
    this = jnew(jcid_ColorDelta, jsize_ColorDelta)
    ColorDelta__init_2(this, p_rgb1, p_rgb2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ColorDelta__m_getKey_0%(this%)
    Return ColorDelta__uget_key(this)
    Return 0
    Return 0
End Function
Function ColorDelta__s_getKey_2__pII%(p_rgb1%, p_rgb2%)
    Local l_rgb1%, l_rgb2%
    ColorDelta__clinit()
    l_rgb1 = p_rgb1
    l_rgb2 = p_rgb2
    Return jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_strOfLong(l_rgb1)), jgetf_UNDERSCORE(CommonSeps__s_getInstance_0())), jr_strOfLong(l_rgb2)))
    Return 0
    Return 0
End Function
Function ColorDelta__m_getRgb1_0%(this%)
    Return ColorDelta__uget_rgb1(this)
    Return 0
    Return 0
End Function
Function ColorDelta__m_setRgb1_1__pI%(this%, p_rgb1%)
    Local l_rgb1%
    l_rgb1 = p_rgb1
    ColorDelta__uset_rgb1(this, l_rgb1)
    Return 0
    Return 0
End Function
Function ColorDelta__m_getRgb2_0%(this%)
    Return ColorDelta__uget_rgb2(this)
    Return 0
    Return 0
End Function
Function ColorDelta__m_setRgb2_1__pI%(this%, p_rgb2%)
    Local l_rgb2%
    l_rgb2 = p_rgb2
    ColorDelta__uset_rgb2(this, l_rgb2)
    Return 0
    Return 0
End Function
Function ColorDelta__m_toString_0%(this%)
    Return jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_af18f21067e38b45)), jm_toString_1__hO(StringUtil__s_getInstance_0(), jm_getKey_0(this))), jr_str(jls_441d48ce0a650e64)), jm_getRgb1_0(this)), jr_str(jls_c4860ceb32e1c106)), jm_getRgb2_0(this)))
    Return 0
    Return 0
End Function
; jstr jls_441d48ce0a650e64 " RGB1: "
; jstr jls_af18f21067e38b45 "ColorDelta: "
; jstr jls_c4860ceb32e1c106 " RGB2: "

