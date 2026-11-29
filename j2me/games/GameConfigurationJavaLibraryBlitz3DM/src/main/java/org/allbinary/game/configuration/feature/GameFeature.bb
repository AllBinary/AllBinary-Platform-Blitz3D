; jpackage org.allbinary.game.configuration.feature
; jclass GameFeature extends Feature
Global GameFeature__sinit% = 0
Function GameFeature__clinit%()
    If (GameFeature__sinit <> 0) Then
        Return 0
    EndIf
    GameFeature__sinit = 1
    Feature__clinit()
    Return 0
    Return 0
End Function
Function GameFeature__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameFeature__init_1%(this%, p_name%)
    Local l_name%
    l_name = p_name
    Feature__init_1(this, l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameFeature__initFields(this)
    Return 0
    Return 0
End Function
Function GameFeature__new_1%(p_name%)
    Local this%
    GameFeature__clinit()
    this = jnew(jcid_GameFeature, jsize_GameFeature)
    GameFeature__init_1(this, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

