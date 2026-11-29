; jpackage org.allbinary.logic.system.hardware.components.android
; jclass UnknownHardware extends Object implements HardwareComponentInterface
; jfield UnknownHardware data
Global UnknownHardware__sinit% = 0
Function UnknownHardware__clinit%()
    If (UnknownHardware__sinit <> 0) Then
        Return 0
    EndIf
    UnknownHardware__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function UnknownHardware__initFields%(this%)
    Return 0
    Return 0
End Function
Function UnknownHardware__init_1%(this%, p_data%)
    Local l_data%
    l_data = p_data
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnknownHardware__initFields(this)
    UnknownHardware__uset_data(this, l_data)
    Return 0
    Return 0
End Function
Function UnknownHardware__new_1%(p_data%)
    Local this%
    UnknownHardware__clinit()
    this = jnew(jcid_UnknownHardware, jsize_UnknownHardware)
    UnknownHardware__init_1(this, p_data)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UnknownHardware__m_compareTo_1__pO%(this%, p_componentInterface%)
    Local l_componentInterface%
    l_componentInterface = p_componentInterface
    Return 1
    Return 0
    Return 0
End Function
Function UnknownHardware__m_toString_0%(this%)
    Return UnknownHardware__uget_data(this)
    Return 0
    Return 0
End Function

