; jpackage org.allbinary.logic.system.hardware.components.linux
; jclass Unknown extends Object implements HardwareComponentInterface
; jfield Unknown data
Global Unknown__sinit% = 0
Function Unknown__clinit%()
    If (Unknown__sinit <> 0) Then
        Return 0
    EndIf
    Unknown__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Unknown__initFields%(this%)
    Return 0
    Return 0
End Function
Function Unknown__init_1%(this%, p_data%)
    Local l_data%
    l_data = p_data
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Unknown__initFields(this)
    Unknown__uset_data(this, l_data)
    Return 0
    Return 0
End Function
Function Unknown__new_1%(p_data%)
    Local this%
    Unknown__clinit()
    this = jnew(jcid_Unknown, jsize_Unknown)
    Unknown__init_1(this, p_data)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Unknown__m_compareTo_1__pO%(this%, p_componentInterface%)
    Local l_componentInterface%
    l_componentInterface = p_componentInterface
    Return 1
    Return 0
    Return 0
End Function
Function Unknown__m_toString_0%(this%)
    Return Unknown__uget_data(this)
    Return 0
    Return 0
End Function

