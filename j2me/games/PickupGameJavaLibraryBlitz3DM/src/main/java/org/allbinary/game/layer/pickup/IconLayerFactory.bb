; jpackage org.allbinary.game.layer.pickup
; jclass IconLayerFactory extends Object
Global IconLayerFactory__sinit% = 0
Function IconLayerFactory__clinit%()
    If (IconLayerFactory__sinit <> 0) Then
        Return 0
    EndIf
    IconLayerFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function IconLayerFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function IconLayerFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return IconLayerFactory__initFields(this)
    Return 0
End Function
Function IconLayerFactory__new_0%()
    Local this%
    IconLayerFactory__clinit()
    this = jnew(jcid_IconLayerFactory, jsize_IconLayerFactory)
    IconLayerFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function IconLayerFactory__s_getInstance_3__pOII%(p_animationInterface%, p_width%, p_height%)
    Local l_animationInterface%, l_width%, l_height%
    IconLayerFactory__clinit()
    l_animationInterface = p_animationInterface
    l_width = p_width
    l_height = p_height
    Return IconLayer__new_3(l_animationInterface, l_width, l_height)
    Return 0
    Return 0
End Function

