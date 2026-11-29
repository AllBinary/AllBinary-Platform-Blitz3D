; jpackage org.allbinary.game.ag.layer.weapon.mine
; jclass MineLayerFactory extends Object implements AllBinaryLayerFactoryInterface
; jfield MineLayerFactory viewPositionFactoryInterface
Global MineLayerFactory__sinit% = 0
Function MineLayerFactory__clinit%()
    If (MineLayerFactory__sinit <> 0) Then
        Return 0
    EndIf
    MineLayerFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function MineLayerFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function MineLayerFactory__init_1%(this%, p_viewPositionFactoryInterface%)
    Local l_viewPositionFactoryInterface%
    l_viewPositionFactoryInterface = p_viewPositionFactoryInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MineLayerFactory__initFields(this)
    MineLayerFactory__uset_viewPositionFactoryInterface(this, l_viewPositionFactoryInterface)
    Return 0
    Return 0
End Function
Function MineLayerFactory__new_1%(p_viewPositionFactoryInterface%)
    Local this%
    MineLayerFactory__clinit()
    this = jnew(jcid_MineLayerFactory, jsize_MineLayerFactory)
    MineLayerFactory__init_1(this, p_viewPositionFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MineLayerFactory__m_getInstance_0%(this%)
    Return MineLayer__new_1(jm_getInstance_0(MineLayerFactory__uget_viewPositionFactoryInterface(this)))
    Return 0
    Return 0
End Function

