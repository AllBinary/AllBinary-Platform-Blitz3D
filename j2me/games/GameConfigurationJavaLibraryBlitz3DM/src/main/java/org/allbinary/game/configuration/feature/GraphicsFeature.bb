; jpackage org.allbinary.game.configuration.feature
; jclass GraphicsFeature extends Feature
Global GraphicsFeature__sinit% = 0
Function GraphicsFeature__clinit%()
    If (GraphicsFeature__sinit <> 0) Then
        Return 0
    EndIf
    GraphicsFeature__sinit = 1
    Feature__clinit()
    Return 0
    Return 0
End Function
Function GraphicsFeature__initFields%(this%)
    Return 0
    Return 0
End Function
Function GraphicsFeature__init_1%(this%, p_name%)
    Local l_name%
    l_name = p_name
    Feature__init_1(this, l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GraphicsFeature__initFields(this)
    Return 0
    Return 0
End Function
Function GraphicsFeature__new_1%(p_name%)
    Local this%
    GraphicsFeature__clinit()
    this = jnew(jcid_GraphicsFeature, jsize_GraphicsFeature)
    GraphicsFeature__init_1(this, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

