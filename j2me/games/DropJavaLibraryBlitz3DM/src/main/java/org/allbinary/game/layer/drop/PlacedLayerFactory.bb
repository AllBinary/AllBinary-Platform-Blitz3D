; jpackage org.allbinary.game.layer.drop
; jclass PlacedLayerFactory extends Object
; jfield PlacedLayerFactory list basicArrayListUtil
Global PlacedLayerFactory__sinit% = 0
Global PlacedLayerFactory__sv_instance% = 0
Function PlacedLayerFactory__sget_instance%()
    PlacedLayerFactory__clinit()
    Return PlacedLayerFactory__sv_instance
    Return 0
End Function
Function PlacedLayerFactory__sset_instance%(v%)
    PlacedLayerFactory__clinit()
    PlacedLayerFactory__sv_instance = v
    Return v
    Return 0
End Function
Function PlacedLayerFactory__clinit%()
    If (PlacedLayerFactory__sinit <> 0) Then
        Return 0
    EndIf
    PlacedLayerFactory__sinit = 1
    Object__clinit()
    PlacedLayerFactory__sv_instance = PlacedLayerFactory__new_0()
    Return 0
    Return 0
End Function
Function PlacedLayerFactory__initFields%(this%)
    PlacedLayerFactory__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PlacedLayerFactory__uset_basicArrayListUtil(this, BasicArrayListUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlacedLayerFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PlacedLayerFactory__initFields(this)
    Return 0
    Return 0
End Function
Function PlacedLayerFactory__new_0%()
    Local this%
    PlacedLayerFactory__clinit()
    this = jnew(jcid_PlacedLayerFactory, jsize_PlacedLayerFactory)
    PlacedLayerFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PlacedLayerFactory__m_clear_0%(this%)
    jm_clear_0(PlacedLayerFactory__uget_list(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlacedLayerFactory__s_getInstance_0%()
    PlacedLayerFactory__clinit()
    Return PlacedLayerFactory__sget_instance()
    Return 0
    Return 0
End Function
Function PlacedLayerFactory__m_getSize_0%(this%)
    Return jm_size_0(PlacedLayerFactory__uget_list(this))
    Return 0
    Return 0
End Function
Function PlacedLayerFactory__m_getRandomInstance_0%(this%)
    Return jm_getRandom_1__hO(PlacedLayerFactory__uget_basicArrayListUtil(this), PlacedLayerFactory__uget_list(this))
    Return 0
    Return 0
End Function
Function PlacedLayerFactory__m_add_1__pO%(this%, p_layerInterfaceFactoryInterface%)
    Local l_layerInterfaceFactoryInterface%
    l_layerInterfaceFactoryInterface = p_layerInterfaceFactoryInterface
    jm_add_1__hO__xAllBinaryLayerFactoryInterface(PlacedLayerFactory__uget_list(this), l_layerInterfaceFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

