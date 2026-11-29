; jpackage org.allbinary.logic.system.hardware.components.linux
; jclass Monitor extends Object implements HardwareComponentInterface MonitorInterface
; jfield Monitor data
Global Monitor__sinit% = 0
Function Monitor__clinit%()
    If (Monitor__sinit <> 0) Then
        Return 0
    EndIf
    Monitor__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Monitor__initFields%(this%)
    Return 0
    Return 0
End Function
Function Monitor__init_1%(this%, p_data%)
    Local l_data%
    l_data = p_data
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Monitor__initFields(this)
    Monitor__uset_data(this, l_data)
    Return 0
    Return 0
End Function
Function Monitor__new_1%(p_data%)
    Local this%
    Monitor__clinit()
    this = jnew(jcid_Monitor, jsize_Monitor)
    Monitor__init_1(this, p_data)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Monitor__m_compareTo_1__pO%(this%, p_componentInterface%)
    Local l_componentInterface%
    l_componentInterface = p_componentInterface
    Return 1
    Return 0
    Return 0
End Function
Function Monitor__m_toString_0%(this%)
    Return Monitor__uget_data(this)
    Return 0
    Return 0
End Function

