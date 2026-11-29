; jpackage org.allbinary.game.configuration.feature
; jclass SensorFeature extends Feature
Global SensorFeature__sinit% = 0
Function SensorFeature__clinit%()
    If (SensorFeature__sinit <> 0) Then
        Return 0
    EndIf
    SensorFeature__sinit = 1
    Feature__clinit()
    Return 0
    Return 0
End Function
Function SensorFeature__initFields%(this%)
    Return 0
    Return 0
End Function
Function SensorFeature__init_1%(this%, p_name%)
    Local l_name%
    l_name = p_name
    Feature__init_1(this, l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SensorFeature__initFields(this)
    Return 0
    Return 0
End Function
Function SensorFeature__new_1%(p_name%)
    Local this%
    SensorFeature__clinit()
    this = jnew(jcid_SensorFeature, jsize_SensorFeature)
    SensorFeature__init_1(this, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

