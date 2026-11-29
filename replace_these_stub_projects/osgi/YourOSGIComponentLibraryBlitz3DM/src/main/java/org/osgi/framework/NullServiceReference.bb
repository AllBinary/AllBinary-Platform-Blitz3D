; jpackage org.osgi.framework
; jclass NullServiceReference extends Object
Global NullServiceReference__sinit% = 0
Function NullServiceReference__clinit%()
    If (NullServiceReference__sinit <> 0) Then
        Return 0
    EndIf
    NullServiceReference__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function NullServiceReference__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullServiceReference__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullServiceReference__initFields(this)
    Return 0
End Function
Function NullServiceReference__new_0%()
    Local this%
    NullServiceReference__clinit()
    this = jnew(jcid_NullServiceReference, jsize_NullServiceReference)
    NullServiceReference__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullServiceReference__m_getProperty_1__pS%(this%, p_key%)
    Local l_key%
    l_key = p_key
    Return jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function NullServiceReference__m_getPropertyKeys_0%(this%)
    Return jm_getArrayInstance_0(StringUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function NullServiceReference__m_compareTo_1__pO%(this%, p_o%)
    Local l_o%
    l_o = p_o
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

