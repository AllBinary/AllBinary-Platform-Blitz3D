; jpackage org.allbinary.game.input
; jclass InputProcessor extends Object
; jfield InputProcessor gameInputStrings
Global InputProcessor__sinit% = 0
Function InputProcessor__clinit%()
    If (InputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    InputProcessor__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function InputProcessor__initFields%(this%)
    InputProcessor__uset_gameInputStrings(this, GameInputStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputProcessor__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return InputProcessor__initFields(this)
    Return 0
End Function
Function InputProcessor__new_0%()
    Local this%
    InputProcessor__clinit()
    this = jnew(jcid_InputProcessor, jsize_InputProcessor)
    InputProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputProcessor__m_keyPressedByDevice_2__pII%(this%, p_keyCode%, p_deviceId%)
    Local l_keyCode%, l_deviceId%
    l_keyCode = p_keyCode
    l_deviceId = p_deviceId
    Return 0
    Return 0
End Function
Function InputProcessor__m_keyReleasedByDevice_3__pOII%(this%, p_canvas%, p_keyCode%, p_deviceId%)
    Local l_canvas%, l_keyCode%, l_deviceId%
    l_canvas = p_canvas
    l_keyCode = p_keyCode
    l_deviceId = p_deviceId
    Return 0
    Return 0
End Function

