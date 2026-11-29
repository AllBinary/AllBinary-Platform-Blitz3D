; jpackage org.allbinary.game.layer.capital.event
; jclass CapitalEvent extends AllBinaryEventObject
; jfield CapitalEvent value
Global CapitalEvent__sinit% = 0
Function CapitalEvent__clinit%()
    If (CapitalEvent__sinit <> 0) Then
        Return 0
    EndIf
    CapitalEvent__sinit = 1
    AllBinaryEventObject__clinit()
    Return 0
    Return 0
End Function
Function CapitalEvent__initFields%(this%)
    Return 0
    Return 0
End Function
Function CapitalEvent__init_1%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    AllBinaryEventObject__init_1(this, l_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CapitalEvent__initFields(this)
    Return 0
    Return 0
End Function
Function CapitalEvent__new_1%(p_anyType%)
    Local this%
    CapitalEvent__clinit()
    this = jnew(jcid_CapitalEvent, jsize_CapitalEvent)
    CapitalEvent__init_1(this, p_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CapitalEvent__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_805611d70dc4e7f0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_getValue_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function CapitalEvent__m_getValue_0%(this%)
    Return CapitalEvent__uget_value(this)
    Return 0
    Return 0
End Function
Function CapitalEvent__m_setValue_1__pI%(this%, p_value%)
    Local l_value%
    l_value = p_value
    CapitalEvent__uset_value(this, l_value)
    Return 0
    Return 0
End Function
; jstr jls_805611d70dc4e7f0 "CapitalEvent: Value: ~000A"

