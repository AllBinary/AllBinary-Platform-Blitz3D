; jpackage org.allbinary.game.layer.item
; jclass LayerInterfaceFactoryImageItem extends ABCustomImageItem
; jfield LayerInterfaceFactoryImageItem animationArray layerInterfaceFactoryInterface
Global LayerInterfaceFactoryImageItem__sinit% = 0
Function LayerInterfaceFactoryImageItem__clinit%()
    If (LayerInterfaceFactoryImageItem__sinit <> 0) Then
        Return 0
    EndIf
    LayerInterfaceFactoryImageItem__sinit = 1
    ABCustomImageItem__clinit()
    Return 0
    Return 0
End Function
Function LayerInterfaceFactoryImageItem__initFields%(this%)
    Return 0
    Return 0
End Function
Function LayerInterfaceFactoryImageItem__init_7%(this%, p_label%, p_img%, p_layout%, p_altText%, p_basicColor%, p_animationArray%, p_layerInterfaceFactoryInterface%)
    Local l_label%, l_img%, l_layout%, l_altText%, l_basicColor%, l_animationArray%, l_layerInterfaceFactoryInterface%
    l_label = p_label
    l_img = p_img
    l_layout = p_layout
    l_altText = p_altText
    l_basicColor = p_basicColor
    l_animationArray = p_animationArray
    l_layerInterfaceFactoryInterface = p_layerInterfaceFactoryInterface
    ABCustomImageItem__init_6(this, l_label, l_img, l_layout, l_altText, l_basicColor, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LayerInterfaceFactoryImageItem__initFields(this)
    LayerInterfaceFactoryImageItem__uset_animationArray(this, l_animationArray)
    LayerInterfaceFactoryImageItem__uset_layerInterfaceFactoryInterface(this, l_layerInterfaceFactoryInterface)
    Return 0
    Return 0
End Function
Function LayerInterfaceFactoryImageItem__new_7%(p_label%, p_img%, p_layout%, p_altText%, p_basicColor%, p_animationArray%, p_layerInterfaceFactoryInterface%)
    Local this%
    LayerInterfaceFactoryImageItem__clinit()
    this = jnew(jcid_LayerInterfaceFactoryImageItem, jsize_LayerInterfaceFactoryImageItem)
    LayerInterfaceFactoryImageItem__init_7(this, p_label, p_img, p_layout, p_altText, p_basicColor, p_animationArray, p_layerInterfaceFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LayerInterfaceFactoryImageItem__m_getLayerInterfaceFactoryInterface_0%(this%)
    Return LayerInterfaceFactoryImageItem__uget_layerInterfaceFactoryInterface(this)
    Return 0
    Return 0
End Function
Function LayerInterfaceFactoryImageItem__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%, l_index%, jfirst_N76026%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    ABCustomImageItem__m_paintXY_3__hOII__xGraphics_int_int(this, l_graphics, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = jr_alen(LayerInterfaceFactoryImageItem__uget_animationArray(this))
    jfirst_N76026 = 1
    Repeat
        jfirst_N76026 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jm_paintXY_3__hOII__xGraphics_int_int(jr_aget(LayerInterfaceFactoryImageItem__uget_animationArray(this), l_index), l_graphics, l_x, l_y)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

