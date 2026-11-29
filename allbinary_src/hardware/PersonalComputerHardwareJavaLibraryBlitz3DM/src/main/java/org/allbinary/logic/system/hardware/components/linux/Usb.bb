; jpackage org.allbinary.logic.system.hardware.components.linux
; jclass Usb extends Object implements HardwareComponentInterface UsbInterface
; jfield Usb data
Global Usb__sinit% = 0
Function Usb__clinit%()
    If (Usb__sinit <> 0) Then
        Return 0
    EndIf
    Usb__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Usb__initFields%(this%)
    Return 0
    Return 0
End Function
Function Usb__init_1%(this%, p_data%)
    Local l_data%
    l_data = p_data
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Usb__initFields(this)
    Usb__uset_data(this, l_data)
    Return 0
    Return 0
End Function
Function Usb__new_1%(p_data%)
    Local this%
    Usb__clinit()
    this = jnew(jcid_Usb, jsize_Usb)
    Usb__init_1(this, p_data)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Usb__m_compareTo_1__pO%(this%, p_componentInterface%)
    Local l_componentInterface%
    l_componentInterface = p_componentInterface
    Return 1
    Return 0
    Return 0
End Function
Function Usb__m_toString_0%(this%)
    Return Usb__uget_data(this)
    Return 0
    Return 0
End Function

