; jpackage org.allbinary.media.image.analysis
; jclass ColorAverage extends Object
; jfield ColorAverage avgRed avgGreen avgBlue
Global ColorAverage__sinit% = 0
Function ColorAverage__clinit%()
    If (ColorAverage__sinit <> 0) Then
        Return 0
    EndIf
    ColorAverage__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ColorAverage__initFields%(this%)
    Return 0
    Return 0
End Function
Function ColorAverage__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorAverage__initFields(this)
    jm_setAvgRed_1__hI(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setAvgGreen_1__hI(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setAvgBlue_1__hI(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ColorAverage__new_0%()
    Local this%
    ColorAverage__clinit()
    this = jnew(jcid_ColorAverage, jsize_ColorAverage)
    ColorAverage__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ColorAverage__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_fccd5afd30367aa7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendfloat_1__hD(l_stringBuffer, jm_getAvgRed_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_fccd5afd30367aa7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendfloat_1__hD(l_stringBuffer, jm_getAvgRed_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_7370570ed34c7a2f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendfloat_1__hD(l_stringBuffer, jm_getAvgGreen_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function ColorAverage__m_getAvgRed_0%(this%)
    Return ColorAverage__uget_avgRed(this)
    Return 0
    Return 0
End Function
Function ColorAverage__m_setAvgRed_1__pD%(this%, p_avgRed%)
    Local l_avgRed%
    l_avgRed = p_avgRed
    ColorAverage__uset_avgRed(this, l_avgRed)
    Return 0
    Return 0
End Function
Function ColorAverage__m_getAvgGreen_0%(this%)
    Return ColorAverage__uget_avgGreen(this)
    Return 0
    Return 0
End Function
Function ColorAverage__m_setAvgGreen_1__pD%(this%, p_avgGreen%)
    Local l_avgGreen%
    l_avgGreen = p_avgGreen
    ColorAverage__uset_avgGreen(this, l_avgGreen)
    Return 0
    Return 0
End Function
Function ColorAverage__m_getAvgBlue_0%(this%)
    Return ColorAverage__uget_avgBlue(this)
    Return 0
    Return 0
End Function
Function ColorAverage__m_setAvgBlue_1__pD%(this%, p_avgBlue%)
    Local l_avgBlue%
    l_avgBlue = p_avgBlue
    ColorAverage__uset_avgBlue(this, l_avgBlue)
    Return 0
    Return 0
End Function
; jstr jls_7370570ed34c7a2f "getAvgGreen(): "
; jstr jls_fccd5afd30367aa7 "getAvgRed(): "

