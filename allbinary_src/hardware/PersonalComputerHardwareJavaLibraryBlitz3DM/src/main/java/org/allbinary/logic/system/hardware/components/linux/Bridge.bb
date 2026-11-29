; jpackage org.allbinary.logic.system.hardware.components.linux
; jclass Bridge extends Object implements HardwareComponentInterface BridgeInterface
; jfield Bridge data
Global Bridge__sinit% = 0
Function Bridge__clinit%()
    If (Bridge__sinit <> 0) Then
        Return 0
    EndIf
    Bridge__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Bridge__initFields%(this%)
    Return 0
    Return 0
End Function
Function Bridge__init_1%(this%, p_data%)
    Local l_data%
    l_data = p_data
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Bridge__initFields(this)
    Bridge__uset_data(this, l_data)
    Return 0
    Return 0
End Function
Function Bridge__new_1%(p_data%)
    Local this%
    Bridge__clinit()
    this = jnew(jcid_Bridge, jsize_Bridge)
    Bridge__init_1(this, p_data)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Bridge__m_compareTo_1__pO%(this%, p_componentInterface%)
    Local l_componentInterface%
    l_componentInterface = p_componentInterface
    Return 1
    Return 0
    Return 0
End Function
Function Bridge__m_toString_0%(this%)
    Return Bridge__uget_data(this)
    Return 0
    Return 0
End Function

