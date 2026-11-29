; jpackage org.allbinary.game.layer
; jclass SensorActionFactory extends Object
; jfield SensorActionFactory ATTACK EVADE
Global SensorActionFactory__sinit% = 0
Global SensorActionFactory__sv_instance% = 0
Function SensorActionFactory__sget_instance%()
    SensorActionFactory__clinit()
    Return SensorActionFactory__sv_instance
    Return 0
End Function
Function SensorActionFactory__sset_instance%(v%)
    SensorActionFactory__clinit()
    SensorActionFactory__sv_instance = v
    Return v
    Return 0
End Function
Function SensorActionFactory__clinit%()
    If (SensorActionFactory__sinit <> 0) Then
        Return 0
    EndIf
    SensorActionFactory__sinit = 1
    Object__clinit()
    SensorActionFactory__sv_instance = SensorActionFactory__new_0()
    Return 0
    Return 0
End Function
Function SensorActionFactory__initFields%(this%)
    SensorActionFactory__uset_ATTACK(this, SensorAction__new_1(jr_str(jls_dcfafcb4323b102c)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SensorActionFactory__uset_EVADE(this, SensorAction__new_1(jr_str(jls_fcebb8bec493a667)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SensorActionFactory__s_getInstance_0%()
    SensorActionFactory__clinit()
    Return SensorActionFactory__sget_instance()
    Return 0
    Return 0
End Function
Function SensorActionFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SensorActionFactory__initFields(this)
    Return 0
    Return 0
End Function
Function SensorActionFactory__new_0%()
    Local this%
    SensorActionFactory__clinit()
    this = jnew(jcid_SensorActionFactory, jsize_SensorActionFactory)
    SensorActionFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_dcfafcb4323b102c "Attack"
; jstr jls_fcebb8bec493a667 "Evade"

