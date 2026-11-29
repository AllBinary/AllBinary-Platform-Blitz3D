; jpackage org.allbinary.input.motion.button
; jclass TouchButtonLocationHelper extends Object
; jfield TouchButtonLocationHelper totalColumns totalRows columnsRemainder rowsRemainder columnsRemainderHalf rowsRemainderHalf
Global TouchButtonLocationHelper__sinit% = 0
Function TouchButtonLocationHelper__clinit%()
    If (TouchButtonLocationHelper__sinit <> 0) Then
        Return 0
    EndIf
    TouchButtonLocationHelper__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TouchButtonLocationHelper__initFields%(this%)
    Return 0
    Return 0
End Function
Function TouchButtonLocationHelper__init_0%(this%)
    Local l_buttonSize%, l_displayInfo%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonLocationHelper__initFields(this)
    l_buttonSize = jgetf_STANDARD_BUTTON_SIZE(CommonButtons__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_displayInfo = DisplayInfoSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonLocationHelper__uset_totalColumns(this, Math__s_roundFloat_1(jd((jf(jl2d(jm_getLastWidth_0(l_displayInfo))) / jf(jl2d(l_buttonSize))))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonLocationHelper__uset_totalRows(this, Math__s_roundFloat_1(jd((jf(jl2d(jm_getLastHeight_0(l_displayInfo))) / jf(jl2d(l_buttonSize))))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonLocationHelper__uset_columnsRemainder(this, jirem(jm_getLastWidth_0(l_displayInfo), l_buttonSize))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonLocationHelper__uset_columnsRemainderHalf(this, (jishr(TouchButtonLocationHelper__uget_columnsRemainder(this), 1)))
    TouchButtonLocationHelper__uset_rowsRemainder(this, jirem(jm_getLastHeight_0(l_displayInfo), l_buttonSize))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonLocationHelper__uset_rowsRemainderHalf(this, (jishr(TouchButtonLocationHelper__uget_rowsRemainder(this), 1)))
    Return 0
    Return 0
End Function
Function TouchButtonLocationHelper__new_0%()
    Local this%
    TouchButtonLocationHelper__clinit()
    this = jnew(jcid_TouchButtonLocationHelper, jsize_TouchButtonLocationHelper)
    TouchButtonLocationHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TouchButtonLocationHelper__m_getTotalColumns_0%(this%)
    Return TouchButtonLocationHelper__uget_totalColumns(this)
    Return 0
    Return 0
End Function
Function TouchButtonLocationHelper__m_getTotalRows_0%(this%)
    Return TouchButtonLocationHelper__uget_totalRows(this)
    Return 0
    Return 0
End Function
Function TouchButtonLocationHelper__m_getColumnsRemainder_0%(this%)
    Return TouchButtonLocationHelper__uget_columnsRemainder(this)
    Return 0
    Return 0
End Function
Function TouchButtonLocationHelper__m_getRowsRemainder_0%(this%)
    Return TouchButtonLocationHelper__uget_rowsRemainder(this)
    Return 0
    Return 0
End Function
Function TouchButtonLocationHelper__m_getColumnsRemainderHalf_0%(this%)
    Return TouchButtonLocationHelper__uget_columnsRemainderHalf(this)
    Return 0
    Return 0
End Function
Function TouchButtonLocationHelper__m_getRowsRemainderHalf_0%(this%)
    Return TouchButtonLocationHelper__uget_rowsRemainderHalf(this)
    Return 0
    Return 0
End Function
Function TouchButtonLocationHelper__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_7333b183ddd718e6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, TouchButtonLocationHelper__uget_totalColumns(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_c3fad02014cb873b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, TouchButtonLocationHelper__uget_totalRows(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_b95d6da83780f69e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, TouchButtonLocationHelper__uget_columnsRemainder(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_5d4546d54436b4d8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, TouchButtonLocationHelper__uget_rowsRemainder(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_e76b941c05a71030))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, TouchButtonLocationHelper__uget_columnsRemainderHalf(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_64467479aefe9032))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, TouchButtonLocationHelper__uget_rowsRemainderHalf(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_5d4546d54436b4d8 " rowsRemainder: "
; jstr jls_64467479aefe9032 " rowsRemainderHalf: "
; jstr jls_7333b183ddd718e6 "totalColumns: "
; jstr jls_b95d6da83780f69e " columnsRemainder: "
; jstr jls_c3fad02014cb873b " totalRows: "
; jstr jls_e76b941c05a71030 " columnsRemainderHalf: "

