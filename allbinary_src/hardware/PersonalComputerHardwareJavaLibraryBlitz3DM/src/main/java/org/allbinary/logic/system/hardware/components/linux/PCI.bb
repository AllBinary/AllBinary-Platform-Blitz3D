; jpackage org.allbinary.logic.system.hardware.components.linux
; jclass PCI extends Object implements HardwareComponentInterface VideoInterface
; jfield PCI data
Global PCI__sinit% = 0
Function PCI__clinit%()
    If (PCI__sinit <> 0) Then
        Return 0
    EndIf
    PCI__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function PCI__initFields%(this%)
    Return 0
    Return 0
End Function
Function PCI__init_1%(this%, p_data%)
    Local l_data%
    l_data = p_data
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCI__initFields(this)
    PCI__uset_data(this, l_data)
    Return 0
    Return 0
End Function
Function PCI__new_1%(p_data%)
    Local this%
    PCI__clinit()
    this = jnew(jcid_PCI, jsize_PCI)
    PCI__init_1(this, p_data)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PCI__m_compareTo_1__pO%(this%, p_componentInterface%)
    Local l_componentInterface%
    l_componentInterface = p_componentInterface
    Return 1
    Return 0
    Return 0
End Function
Function PCI__m_toString_0%(this%)
    Return PCI__uget_data(this)
    Return 0
    Return 0
End Function

