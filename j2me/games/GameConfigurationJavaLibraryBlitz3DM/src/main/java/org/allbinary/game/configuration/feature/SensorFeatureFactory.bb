; jpackage org.allbinary.game.configuration.feature
; jclass SensorFeatureFactory extends Object
; jfield SensorFeatureFactory NO_ORIENTATION ORIENTATION_SENSORS SIMULATED_ORIENTATION_SENSORS YAW YAW_MINUS_RIGHT_PLUS_LEFT YAW_MINUS_LEFT_PLUS_RIGHT PITCH ROLL
Global SensorFeatureFactory__sinit% = 0
Global SensorFeatureFactory__sv_instance% = 0
Function SensorFeatureFactory__sget_instance%()
    SensorFeatureFactory__clinit()
    Return SensorFeatureFactory__sv_instance
    Return 0
End Function
Function SensorFeatureFactory__sset_instance%(v%)
    SensorFeatureFactory__clinit()
    SensorFeatureFactory__sv_instance = v
    Return v
    Return 0
End Function
Function SensorFeatureFactory__clinit%()
    If (SensorFeatureFactory__sinit <> 0) Then
        Return 0
    EndIf
    SensorFeatureFactory__sinit = 1
    Object__clinit()
    SensorFeatureFactory__sv_instance = SensorFeatureFactory__new_0()
    Return 0
    Return 0
End Function
Function SensorFeatureFactory__initFields%(this%)
    SensorFeatureFactory__uset_NO_ORIENTATION(this, SensorFeature__new_1(jr_str(jls_ee86b9c06ab0d0ed)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SensorFeatureFactory__uset_ORIENTATION_SENSORS(this, SensorFeature__new_1(jr_str(jls_bda71574f6d67607)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SensorFeatureFactory__uset_SIMULATED_ORIENTATION_SENSORS(this, SensorFeature__new_1(jr_str(jls_c83e959ed9d33b8c)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SensorFeatureFactory__uset_YAW(this, SensorFeature__new_1(jr_str(jls_c5d6d1002e8ca364)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SensorFeatureFactory__uset_YAW_MINUS_RIGHT_PLUS_LEFT(this, SensorFeature__new_1(jr_str(jls_08172c251ff6767d)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SensorFeatureFactory__uset_YAW_MINUS_LEFT_PLUS_RIGHT(this, SensorFeature__new_1(jr_str(jls_d492eed714014d3a)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SensorFeatureFactory__uset_PITCH(this, SensorFeature__new_1(jr_str(jls_87f800274a7f46c5)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SensorFeatureFactory__uset_ROLL(this, SensorFeature__new_1(jr_str(jls_25b5eb3bbef15385)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SensorFeatureFactory__s_getInstance_0%()
    SensorFeatureFactory__clinit()
    Return SensorFeatureFactory__sget_instance()
    Return 0
    Return 0
End Function
Function SensorFeatureFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SensorFeatureFactory__initFields(this)
    Return 0
    Return 0
End Function
Function SensorFeatureFactory__new_0%()
    Local this%
    SensorFeatureFactory__clinit()
    this = jnew(jcid_SensorFeatureFactory, jsize_SensorFeatureFactory)
    SensorFeatureFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_08172c251ff6767d "Yaw -Right +Left"
; jstr jls_25b5eb3bbef15385 "Roll"
; jstr jls_87f800274a7f46c5 "Pitch"
; jstr jls_bda71574f6d67607 "Orientation Sensors"
; jstr jls_c5d6d1002e8ca364 "Yaw"
; jstr jls_c83e959ed9d33b8c "Simulated Orientation Sensors"
; jstr jls_d492eed714014d3a "Yaw -Left +Right "
; jstr jls_ee86b9c06ab0d0ed "No Orientation"

