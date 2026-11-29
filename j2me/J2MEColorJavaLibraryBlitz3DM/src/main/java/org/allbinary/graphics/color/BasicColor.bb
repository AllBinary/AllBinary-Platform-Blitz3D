; jpackage org.allbinary.graphics.color
; jclass BasicColor extends Object
; jfield BasicColor name value redComponent greenComponent blueComponent alphaComponent red green blue alpha
Global BasicColor__sinit% = 0
Function BasicColor__clinit%()
    If (BasicColor__sinit <> 0) Then
        Return 0
    EndIf
    BasicColor__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicColor__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicColor__init_3%(this%, p_alphaValue%, p_value%, p_name%)
    Local l_alphaValue%, l_value%, l_name%, l_tempValue%, l_basicColorUtil%, l_alphaInt%, l_redInt%
    Local l_greenInt%, l_blueInt%
    l_alphaValue = p_alphaValue
    l_value = p_value
    l_name = p_name
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicColor__initFields(this)
    BasicColor__uset_name(this, l_name)
    l_tempValue = 0
    l_basicColorUtil = BasicColorUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jgetf_isAlpha(l_basicColorUtil) <> 0) Then
        If (jgetf_ffOpaque(l_basicColorUtil) <> 0) Then
            l_tempValue = ((l_alphaValue Or l_value))
        Else
            l_tempValue = ((0 Or l_value))
        EndIf
    Else
        l_tempValue = l_value
    EndIf
    l_alphaInt = ((((jishr(l_tempValue, 24)) And 255)))
    BasicColor__uset_alpha(this, jr_i16(l_alphaInt))
    BasicColor__uset_alphaComponent(this, jd((jf((jl2d(l_alphaInt))) / jf(1132396544))))
    l_redInt = ((((jishr(l_tempValue, 16)) And 255)))
    BasicColor__uset_red(this, jr_i16(l_redInt))
    BasicColor__uset_redComponent(this, jd((jf((jl2d(l_redInt))) / jf(1132396544))))
    l_greenInt = ((((jishr(l_tempValue, 8)) And 255)))
    BasicColor__uset_green(this, jr_i16(l_greenInt))
    BasicColor__uset_greenComponent(this, jd((jf((jl2d(l_greenInt))) / jf(1132396544))))
    l_blueInt = ((((l_tempValue) And 255)))
    BasicColor__uset_blue(this, jr_i16(l_blueInt))
    BasicColor__uset_blueComponent(this, jd((jf((jl2d(l_blueInt))) / jf(1132396544))))
    BasicColor__uset_value(this, l_tempValue)
    Return 0
    Return 0
End Function
Function BasicColor__new_3%(p_alphaValue%, p_value%, p_name%)
    Local this%
    BasicColor__clinit()
    this = jnew(jcid_BasicColor, jsize_BasicColor)
    BasicColor__init_3(this, p_alphaValue, p_value, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicColor__m_intValue_0%(this%)
    Return BasicColor__uget_value(this)
    Return 0
    Return 0
End Function
Function BasicColor__m_toInt_0%(this%)
    Return BasicColor__uget_value(this)
    Return 0
    Return 0
End Function
Function BasicColor__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_913de11fe668b50e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_9d07cd3d025c91e3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendshort_1__hI(l_stringBuffer, BasicColor__uget_alpha(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_8ca369e682604b9e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendshort_1__hI(l_stringBuffer, BasicColor__uget_red(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_38af365252f071c0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendshort_1__hI(l_stringBuffer, BasicColor__uget_green(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_b0a732abfce325cd))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendshort_1__hI(l_stringBuffer, BasicColor__uget_blue(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_fd76f8f0567c8829))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, BasicColor__uget_value(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function BasicColor__m_getName_0%(this%)
    Return BasicColor__uget_name(this)
    Return 0
    Return 0
End Function
Function BasicColor__m_getRedComponent_0%(this%)
    Return BasicColor__uget_redComponent(this)
    Return 0
    Return 0
End Function
Function BasicColor__m_getGreenComponent_0%(this%)
    Return BasicColor__uget_greenComponent(this)
    Return 0
    Return 0
End Function
Function BasicColor__m_getBlueComponent_0%(this%)
    Return BasicColor__uget_blueComponent(this)
    Return 0
    Return 0
End Function
Function BasicColor__m_getAlphaComponent_0%(this%)
    Return BasicColor__uget_alphaComponent(this)
    Return 0
    Return 0
End Function
; jstr jls_38af365252f071c0 " Green: "
; jstr jls_8ca369e682604b9e " Red: "
; jstr jls_913de11fe668b50e "BasicColor: "
; jstr jls_9d07cd3d025c91e3 "Alpha: "
; jstr jls_b0a732abfce325cd " Blue: "
; jstr jls_fd76f8f0567c8829 " Value: "

