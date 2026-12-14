; jpackage org.allbinary.game.layer.drop
; jclass DropLayerFactory extends Object
; jfield DropLayerFactory list basicArrayListUtil
Global DropLayerFactory__sinit% = 0
Global DropLayerFactory__sv_DROP_LAYER_FACTORY% = 0
Function DropLayerFactory__sget_DROP_LAYER_FACTORY%()
    DropLayerFactory__clinit()
    Return DropLayerFactory__sv_DROP_LAYER_FACTORY
    Return 0
End Function
Function DropLayerFactory__sset_DROP_LAYER_FACTORY%(v%)
    DropLayerFactory__clinit()
    DropLayerFactory__sv_DROP_LAYER_FACTORY = v
    Return v
    Return 0
End Function
Function DropLayerFactory__clinit%()
    If (DropLayerFactory__sinit <> 0) Then
        Return 0
    EndIf
    DropLayerFactory__sinit = 1
    Object__clinit()
    DropLayerFactory__sv_DROP_LAYER_FACTORY = DropLayerFactory__new_0()
    Return 0
    Return 0
End Function
Function DropLayerFactory__initFields%(this%)
    DropLayerFactory__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DropLayerFactory__uset_basicArrayListUtil(this, BasicArrayListUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DropLayerFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DropLayerFactory__initFields(this)
    Return 0
    Return 0
End Function
Function DropLayerFactory__new_0%()
    Local this%
    DropLayerFactory__clinit()
    this = jnew(jcid_DropLayerFactory, jsize_DropLayerFactory)
    DropLayerFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DropLayerFactory__m_clear_0%(this%)
    jm_clear_0(DropLayerFactory__uget_list(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DropLayerFactory__s_getInstance_0%()
    DropLayerFactory__clinit()
    Return DropLayerFactory__sget_DROP_LAYER_FACTORY()
    Return 0
    Return 0
End Function
Function DropLayerFactory__m_getSize_0%(this%)
    Return jm_size_0(DropLayerFactory__uget_list(this))
    Return 0
    Return 0
End Function
Function DropLayerFactory__m_getRandomInstance_0%(this%)
    Return jm_getRandom_1__hO(DropLayerFactory__uget_basicArrayListUtil(this), DropLayerFactory__uget_list(this))
    Return 0
    Return 0
End Function
Function DropLayerFactory__m_add_1__pO%(this%, p_layerInterfaceFactoryInterface%)
    Local l_layerInterfaceFactoryInterface%
    l_layerInterfaceFactoryInterface = p_layerInterfaceFactoryInterface
    jm_add_1__hO__xPickedUpLayerInterfaceFactoryInterface(DropLayerFactory__uget_list(this), l_layerInterfaceFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DropLayerFactory__m_getList_0%(this%)
    Return DropLayerFactory__uget_list(this)
    Return 0
    Return 0
End Function

