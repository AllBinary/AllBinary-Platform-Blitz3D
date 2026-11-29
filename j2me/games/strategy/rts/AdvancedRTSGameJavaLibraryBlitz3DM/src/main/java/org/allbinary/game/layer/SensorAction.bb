; jpackage org.allbinary.game.layer
; jclass SensorAction extends Object
; jfield SensorAction name
Global SensorAction__sinit% = 0
Function SensorAction__clinit%()
    If (SensorAction__sinit <> 0) Then
        Return 0
    EndIf
    SensorAction__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function SensorAction__initFields%(this%)
    Return 0
    Return 0
End Function
Function SensorAction__init_1%(this%, p_name%)
    Local l_name%
    l_name = p_name
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SensorAction__initFields(this)
    SensorAction__uset_name(this, l_name)
    Return 0
    Return 0
End Function
Function SensorAction__new_1%(p_name%)
    Local this%
    SensorAction__clinit()
    this = jnew(jcid_SensorAction, jsize_SensorAction)
    SensorAction__init_1(this, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

