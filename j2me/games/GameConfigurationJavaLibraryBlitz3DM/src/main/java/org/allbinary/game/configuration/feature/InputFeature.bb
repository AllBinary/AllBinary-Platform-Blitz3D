; jpackage org.allbinary.game.configuration.feature
; jclass InputFeature extends Feature
Global InputFeature__sinit% = 0
Function InputFeature__clinit%()
    If (InputFeature__sinit <> 0) Then
        Return 0
    EndIf
    InputFeature__sinit = 1
    Feature__clinit()
    Return 0
    Return 0
End Function
Function InputFeature__initFields%(this%)
    Return 0
    Return 0
End Function
Function InputFeature__init_1%(this%, p_name%)
    Local l_name%
    l_name = p_name
    Feature__init_1(this, l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputFeature__initFields(this)
    Return 0
    Return 0
End Function
Function InputFeature__new_1%(p_name%)
    Local this%
    InputFeature__clinit()
    this = jnew(jcid_InputFeature, jsize_InputFeature)
    InputFeature__init_1(this, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

