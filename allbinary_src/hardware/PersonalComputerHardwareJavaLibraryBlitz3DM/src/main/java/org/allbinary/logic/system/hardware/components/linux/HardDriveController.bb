; jpackage org.allbinary.logic.system.hardware.components.linux
; jclass HardDriveController extends Object implements HardwareComponentInterface HardDriveControllerInterface
; jfield HardDriveController data
Global HardDriveController__sinit% = 0
Function HardDriveController__clinit%()
    If (HardDriveController__sinit <> 0) Then
        Return 0
    EndIf
    HardDriveController__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function HardDriveController__initFields%(this%)
    Return 0
    Return 0
End Function
Function HardDriveController__init_1%(this%, p_data%)
    Local l_data%
    l_data = p_data
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HardDriveController__initFields(this)
    HardDriveController__uset_data(this, l_data)
    Return 0
    Return 0
End Function
Function HardDriveController__new_1%(p_data%)
    Local this%
    HardDriveController__clinit()
    this = jnew(jcid_HardDriveController, jsize_HardDriveController)
    HardDriveController__init_1(this, p_data)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HardDriveController__m_compareTo_1__pO%(this%, p_componentInterface%)
    Local l_componentInterface%
    l_componentInterface = p_componentInterface
    Return 1
    Return 0
    Return 0
End Function
Function HardDriveController__m_toString_0%(this%)
    Return HardDriveController__uget_data(this)
    Return 0
    Return 0
End Function

