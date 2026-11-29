; jpackage org.allbinary.input.automation.robot
; jclass TempInputRobotNames extends Object
Global TempInputRobotNames__sinit% = 0
Global TempInputRobotNames__sv_LOW_NAME% = 0
Function TempInputRobotNames__sget_LOW_NAME%()
    TempInputRobotNames__clinit()
    Return TempInputRobotNames__sv_LOW_NAME
    Return 0
End Function
Function TempInputRobotNames__sset_LOW_NAME%(v%)
    TempInputRobotNames__clinit()
    TempInputRobotNames__sv_LOW_NAME = v
    Return v
    Return 0
End Function
Global TempInputRobotNames__sv_SYS_NAME% = 0
Function TempInputRobotNames__sget_SYS_NAME%()
    TempInputRobotNames__clinit()
    Return TempInputRobotNames__sv_SYS_NAME
    Return 0
End Function
Function TempInputRobotNames__sset_SYS_NAME%(v%)
    TempInputRobotNames__clinit()
    TempInputRobotNames__sv_SYS_NAME = v
    Return v
    Return 0
End Function
Global TempInputRobotNames__sv_DX_NAME% = 0
Function TempInputRobotNames__sget_DX_NAME%()
    TempInputRobotNames__clinit()
    Return TempInputRobotNames__sv_DX_NAME
    Return 0
End Function
Function TempInputRobotNames__sset_DX_NAME%(v%)
    TempInputRobotNames__clinit()
    TempInputRobotNames__sv_DX_NAME = v
    Return v
    Return 0
End Function
Function TempInputRobotNames__clinit%()
    If (TempInputRobotNames__sinit <> 0) Then
        Return 0
    EndIf
    TempInputRobotNames__sinit = 1
    Object__clinit()
    TempInputRobotNames__sv_LOW_NAME = jr_str(jls_6f679699dfcabe18)
    TempInputRobotNames__sv_SYS_NAME = jr_str(jls_6b8b127240b31c81)
    TempInputRobotNames__sv_DX_NAME = jr_str(jls_54ba95893e0ab4b6)
    Return 0
    Return 0
End Function
Function TempInputRobotNames__initFields%(this%)
    Return 0
    Return 0
End Function
Function TempInputRobotNames__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TempInputRobotNames__initFields(this)
    Return 0
    Return 0
End Function
Function TempInputRobotNames__new_0%()
    Local this%
    TempInputRobotNames__clinit()
    this = jnew(jcid_TempInputRobotNames, jsize_TempInputRobotNames)
    TempInputRobotNames__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_54ba95893e0ab4b6 "DirectX"
; jstr jls_6b8b127240b31c81 "System Drivers"
; jstr jls_6f679699dfcabe18 "Low Level"

