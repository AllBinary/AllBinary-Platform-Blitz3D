; jpackage org.allbinary.game.ag.layer.pickup.health
; jclass HealLayerFactory extends Object implements AllBinaryLayerFactoryInterface
Global HealLayerFactory__sinit% = 0
Function HealLayerFactory__clinit%()
    If (HealLayerFactory__sinit <> 0) Then
        Return 0
    EndIf
    HealLayerFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function HealLayerFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function HealLayerFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return HealLayerFactory__initFields(this)
    Return 0
End Function
Function HealLayerFactory__new_0%()
    Local this%
    HealLayerFactory__clinit()
    this = jnew(jcid_HealLayerFactory, jsize_HealLayerFactory)
    HealLayerFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HealLayerFactory__m_getInstance_0%(this%)
    Return HealLayer__new_0()
    Return 0
    Return 0
End Function

