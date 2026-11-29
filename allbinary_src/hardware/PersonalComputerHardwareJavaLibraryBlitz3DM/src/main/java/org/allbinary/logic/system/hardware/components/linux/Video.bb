; jpackage org.allbinary.logic.system.hardware.components.linux
; jclass Video extends Object implements HardwareComponentInterface VideoInterface
; jfield Video data
Global Video__sinit% = 0
Function Video__clinit%()
    If (Video__sinit <> 0) Then
        Return 0
    EndIf
    Video__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Video__initFields%(this%)
    Return 0
    Return 0
End Function
Function Video__init_1%(this%, p_data%)
    Local l_data%
    l_data = p_data
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Video__initFields(this)
    Video__uset_data(this, l_data)
    Return 0
    Return 0
End Function
Function Video__new_1%(p_data%)
    Local this%
    Video__clinit()
    this = jnew(jcid_Video, jsize_Video)
    Video__init_1(this, p_data)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Video__m_compareTo_1__pO%(this%, p_componentInterface%)
    Local l_componentInterface%
    l_componentInterface = p_componentInterface
    Return 1
    Return 0
    Return 0
End Function
Function Video__m_toString_0%(this%)
    Return Video__uget_data(this)
    Return 0
    Return 0
End Function

