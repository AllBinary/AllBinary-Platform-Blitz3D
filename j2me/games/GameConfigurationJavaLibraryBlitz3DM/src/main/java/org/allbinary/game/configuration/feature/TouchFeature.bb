; jpackage org.allbinary.game.configuration.feature
; jclass TouchFeature extends Feature
Global TouchFeature__sinit% = 0
Function TouchFeature__clinit%()
    If (TouchFeature__sinit <> 0) Then
        Return 0
    EndIf
    TouchFeature__sinit = 1
    Feature__clinit()
    Return 0
    Return 0
End Function
Function TouchFeature__initFields%(this%)
    Return 0
    Return 0
End Function
Function TouchFeature__init_1%(this%, p_name%)
    Local l_name%
    l_name = p_name
    Feature__init_1(this, l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchFeature__initFields(this)
    Return 0
    Return 0
End Function
Function TouchFeature__new_1%(p_name%)
    Local this%
    TouchFeature__clinit()
    this = jnew(jcid_TouchFeature, jsize_TouchFeature)
    TouchFeature__init_1(this, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

