; jpackage org.allbinary.media.image.comparison.pixel
; jclass PixelDelta extends Object implements CacheableInterface
; jfield PixelDelta point colorDelta key
Global PixelDelta__sinit% = 0
Function PixelDelta__clinit%()
    If (PixelDelta__sinit <> 0) Then
        Return 0
    EndIf
    PixelDelta__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function PixelDelta__initFields%(this%)
    Return 0
    Return 0
End Function
Function PixelDelta__init_2%(this%, p_point%, p_colorDelta%)
    Local l_point%, l_colorDelta%
    l_point = p_point
    l_colorDelta = p_colorDelta
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PixelDelta__initFields(this)
    jm_setPoint_1__hO(this, l_point)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setColorDelta_1__hO(this, l_colorDelta)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PixelDelta__uset_key(this, PixelDelta__s_getKey_2__hOO(jm_getPoint_0(this), jm_getColorDelta_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PixelDelta__new_2%(p_point%, p_colorDelta%)
    Local this%
    PixelDelta__clinit()
    this = jnew(jcid_PixelDelta, jsize_PixelDelta)
    PixelDelta__init_2(this, p_point, p_colorDelta)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PixelDelta__m_getKey_0%(this%)
    Return PixelDelta__uget_key(this)
    Return 0
    Return 0
End Function
Function PixelDelta__s_getKey_2__pOO%(p_point%, p_colorDelta%)
    Local l_point%, l_colorDelta%
    PixelDelta__clinit()
    l_point = p_point
    l_colorDelta = p_colorDelta
    Return jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_appendint_1__hI(StringMaker__new_0(), jm_hashCode_1__hO(TsUtil__s_getInstance_0(), l_point)), jgetf_UNDERSCORE(CommonSeps__s_getInstance_0())), jm_toString_0(jm_getKey_0(l_colorDelta))))
    Return 0
    Return 0
End Function
Function PixelDelta__m_getPoint_0%(this%)
    Return PixelDelta__uget_point(this)
    Return 0
    Return 0
End Function
Function PixelDelta__m_setPoint_1__pO%(this%, p_point%)
    Local l_point%
    l_point = p_point
    PixelDelta__uset_point(this, l_point)
    Return 0
    Return 0
End Function
Function PixelDelta__m_getColorDelta_0%(this%)
    Return PixelDelta__uget_colorDelta(this)
    Return 0
    Return 0
End Function
Function PixelDelta__m_setColorDelta_1__pO%(this%, p_colorDelta%)
    Local l_colorDelta%
    l_colorDelta = p_colorDelta
    PixelDelta__uset_colorDelta(this, l_colorDelta)
    Return 0
    Return 0
End Function
Function PixelDelta__m_toString_0%(this%)
    Return jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_6f8732ff643c6926)), jm_toString_0(PixelDelta__uget_point(this))), jgetf_SPACE(CommonSeps__s_getInstance_0())), jm_toString_0(PixelDelta__uget_colorDelta(this))))
    Return 0
    Return 0
End Function
; jstr jls_6f8732ff643c6926 "PixelDelta: Point: "

