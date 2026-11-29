; jpackage org.allbinary.media.image.analysis
; jclass ColorRange extends Object implements ColorRangeInterface
; jfield ColorRange minRed maxRed minGreen maxGreen minBlue maxBlue
Global ColorRange__sinit% = 0
Function ColorRange__clinit%()
    If (ColorRange__sinit <> 0) Then
        Return 0
    EndIf
    ColorRange__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ColorRange__initFields%(this%)
    Return 0
    Return 0
End Function
Function ColorRange__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorRange__initFields(this)
    ColorRange__uset_minRed(this, 0)
    ColorRange__uset_maxRed(this, 0)
    ColorRange__uset_minGreen(this, 0)
    ColorRange__uset_maxGreen(this, 0)
    ColorRange__uset_minBlue(this, 0)
    ColorRange__uset_maxBlue(this, 0)
    Return 0
    Return 0
End Function
Function ColorRange__new_0%()
    Local this%
    ColorRange__clinit()
    this = jnew(jcid_ColorRange, jsize_ColorRange)
    ColorRange__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ColorRange__m_getMinRed_0%(this%)
    Return ColorRange__uget_minRed(this)
    Return 0
    Return 0
End Function
Function ColorRange__m_setMinRed_1__pI%(this%, p_minRed%)
    Local l_minRed%
    l_minRed = p_minRed
    ColorRange__uset_minRed(this, l_minRed)
    Return 0
    Return 0
End Function
Function ColorRange__m_getMaxRed_0%(this%)
    Return ColorRange__uget_maxRed(this)
    Return 0
    Return 0
End Function
Function ColorRange__m_setMaxRed_1__pI%(this%, p_maxRed%)
    Local l_maxRed%
    l_maxRed = p_maxRed
    ColorRange__uset_maxRed(this, l_maxRed)
    Return 0
    Return 0
End Function
Function ColorRange__m_getMinGreen_0%(this%)
    Return ColorRange__uget_minGreen(this)
    Return 0
    Return 0
End Function
Function ColorRange__m_setMinGreen_1__pI%(this%, p_minGreen%)
    Local l_minGreen%
    l_minGreen = p_minGreen
    ColorRange__uset_minGreen(this, l_minGreen)
    Return 0
    Return 0
End Function
Function ColorRange__m_getMaxGreen_0%(this%)
    Return ColorRange__uget_maxGreen(this)
    Return 0
    Return 0
End Function
Function ColorRange__m_setMaxGreen_1__pI%(this%, p_maxGreen%)
    Local l_maxGreen%
    l_maxGreen = p_maxGreen
    ColorRange__uset_maxGreen(this, l_maxGreen)
    Return 0
    Return 0
End Function
Function ColorRange__m_getMinBlue_0%(this%)
    Return ColorRange__uget_minBlue(this)
    Return 0
    Return 0
End Function
Function ColorRange__m_setMinBlue_1__pI%(this%, p_minBlue%)
    Local l_minBlue%
    l_minBlue = p_minBlue
    ColorRange__uset_minBlue(this, l_minBlue)
    Return 0
    Return 0
End Function
Function ColorRange__m_getMaxBlue_0%(this%)
    Return ColorRange__uget_maxBlue(this)
    Return 0
    Return 0
End Function
Function ColorRange__m_setMaxBlue_1__pI%(this%, p_maxBlue%)
    Local l_maxBlue%
    l_maxBlue = p_maxBlue
    ColorRange__uset_maxBlue(this, l_maxBlue)
    Return 0
    Return 0
End Function
Function ColorRange__m_isInRange_1__pO%(this%, p_color%)
    Local l_color%, jt_0%, jt_1%, jt_2%, jt_3%, jt_4%
    l_color = p_color
    jt_0 = (jm_getRed_0(l_color) >= jm_getMinRed_0(this))
    If jt_0 Then
        jt_0 = (jm_getRed_0(l_color) <= jm_getMaxRed_0(this))
    EndIf
    jt_1 = jt_0
    If jt_1 Then
        jt_1 = (jm_getGreen_0(l_color) >= jm_getMinGreen_0(this))
    EndIf
    jt_2 = jt_1
    If jt_2 Then
        jt_2 = (jm_getGreen_0(l_color) <= jm_getMaxGreen_0(this))
    EndIf
    jt_3 = jt_2
    If jt_3 Then
        jt_3 = (jm_getBlue_0(l_color) >= jm_getMinBlue_0(this))
    EndIf
    jt_4 = jt_3
    If jt_4 Then
        jt_4 = (jm_getBlue_0(l_color) <= jm_getMaxBlue_0(this))
    EndIf
    If jt_4 Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ColorRange__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_26d46b090701f267))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_getMinRed_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_84fae31593bb6a21))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_getMaxRed_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_90eb5a5f61dada71))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_getMinGreen_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_cf9a7fcd83a1701c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_getMaxGreen_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_af6957fb0df41784))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_getMinGreen_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_1e6161f4dd203ba3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_getMaxBlue_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_1e6161f4dd203ba3 "getMaxBlue(): "
; jstr jls_26d46b090701f267 "getMinRed(): "
; jstr jls_84fae31593bb6a21 "getMaxRed(): "
; jstr jls_90eb5a5f61dada71 "getMinGreen(): "
; jstr jls_af6957fb0df41784 "getMinBlue(): "
; jstr jls_cf9a7fcd83a1701c "getMaxGreen(): "

