; jpackage org.osgi.framework
; jclass BaseServiceReference extends Object implements ServiceReference
Global BaseServiceReference__sinit% = 0
Function BaseServiceReference__clinit%()
    If (BaseServiceReference__sinit <> 0) Then
        Return 0
    EndIf
    BaseServiceReference__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BaseServiceReference__initFields%(this%)
    Return 0
    Return 0
End Function
Function BaseServiceReference__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BaseServiceReference__initFields(this)
    Return 0
End Function
Function BaseServiceReference__new_0%()
    Local this%
    BaseServiceReference__clinit()
    this = jnew(jcid_BaseServiceReference, jsize_BaseServiceReference)
    BaseServiceReference__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BaseServiceReference__m_getProperty_1__pS%(this%, p_key%)
    Local l_key%
    l_key = p_key
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BaseServiceReference__m_getPropertyKeys_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BaseServiceReference__m_compareTo_1__pO%(this%, p_o%)
    Local l_o%
    l_o = p_o
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

