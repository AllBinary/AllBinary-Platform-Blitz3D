; jpackage org.allbinary.logic.system.hardware.components.linux
; jclass Ethernet extends Object implements HardwareComponentInterface EthernetInterface
; jfield Ethernet data
Global Ethernet__sinit% = 0
Function Ethernet__clinit%()
    If (Ethernet__sinit <> 0) Then
        Return 0
    EndIf
    Ethernet__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Ethernet__initFields%(this%)
    Return 0
    Return 0
End Function
Function Ethernet__init_1%(this%, p_data%)
    Local l_data%
    l_data = p_data
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Ethernet__initFields(this)
    Ethernet__uset_data(this, l_data)
    Return 0
    Return 0
End Function
Function Ethernet__new_1%(p_data%)
    Local this%
    Ethernet__clinit()
    this = jnew(jcid_Ethernet, jsize_Ethernet)
    Ethernet__init_1(this, p_data)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Ethernet__m_compareTo_1__pO%(this%, p_componentInterface%)
    Local l_componentInterface%
    l_componentInterface = p_componentInterface
    Return 1
    Return 0
    Return 0
End Function
Function Ethernet__m_toString_0%(this%)
    Return Ethernet__uget_data(this)
    Return 0
    Return 0
End Function

