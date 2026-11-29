; jpackage org.allbinary.game.ag.layer.pickup.life
; jclass LifeLayerFactory extends Object implements AllBinaryLayerFactoryInterface
Global LifeLayerFactory__sinit% = 0
Function LifeLayerFactory__clinit%()
    If (LifeLayerFactory__sinit <> 0) Then
        Return 0
    EndIf
    LifeLayerFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function LifeLayerFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function LifeLayerFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LifeLayerFactory__initFields(this)
    Return 0
End Function
Function LifeLayerFactory__new_0%()
    Local this%
    LifeLayerFactory__clinit()
    this = jnew(jcid_LifeLayerFactory, jsize_LifeLayerFactory)
    LifeLayerFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LifeLayerFactory__m_getInstance_0%(this%)
    Return LifeLayer__new_0()
    Return 0
    Return 0
End Function

