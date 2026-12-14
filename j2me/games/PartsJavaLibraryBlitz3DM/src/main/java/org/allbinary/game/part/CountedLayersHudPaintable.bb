; jpackage org.allbinary.game.part
; jclass CountedLayersHudPaintable extends Object implements PaintableInterface UpdateMyFontInterface
; jfield CountedLayersHudPaintable displayInfoSingleton partInterfaceArray countedTotalStringColor countedPartsBorder startIndex dropSize myFontProcessor height
Global CountedLayersHudPaintable__sinit% = 0
Global CountedLayersHudPaintable__sv_XXStringWidth% = 0
Function CountedLayersHudPaintable__sget_XXStringWidth%()
    CountedLayersHudPaintable__clinit()
    Return CountedLayersHudPaintable__sv_XXStringWidth
    Return 0
End Function
Function CountedLayersHudPaintable__sset_XXStringWidth%(v%)
    CountedLayersHudPaintable__clinit()
    CountedLayersHudPaintable__sv_XXStringWidth = v
    Return v
    Return 0
End Function
Function CountedLayersHudPaintable__clinit%()
    If (CountedLayersHudPaintable__sinit <> 0) Then
        Return 0
    EndIf
    CountedLayersHudPaintable__sinit = 1
    Object__clinit()
    CountedLayersHudPaintable__sv_XXStringWidth = 0
    Return 0
    Return 0
End Function
Function CountedLayersHudPaintable__initFields%(this%)
    CountedLayersHudPaintable__uset_displayInfoSingleton(this, DisplayInfoSingleton__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CountedLayersHudPaintable__uset_myFontProcessor(this, UpdateMyFontProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CountedLayersHudPaintable__init_5%(this%, p_partInterfaceArray%, p_dropSize%, p_startIndex%, p_countedTotalStringColor%, p_countedPartsBorder%)
    Local l_partInterfaceArray%, l_dropSize%, l_startIndex%, l_countedTotalStringColor%, l_countedPartsBorder%
    l_partInterfaceArray = p_partInterfaceArray
    l_dropSize = p_dropSize
    l_startIndex = p_startIndex
    l_countedTotalStringColor = p_countedTotalStringColor
    l_countedPartsBorder = p_countedPartsBorder
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CountedLayersHudPaintable__initFields(this)
    CountedLayersHudPaintable__uset_partInterfaceArray(this, l_partInterfaceArray)
    CountedLayersHudPaintable__uset_startIndex(this, l_startIndex)
    CountedLayersHudPaintable__uset_countedTotalStringColor(this, l_countedTotalStringColor)
    CountedLayersHudPaintable__uset_countedPartsBorder(this, l_countedPartsBorder)
    CountedLayersHudPaintable__uset_dropSize(this, l_dropSize)
    Return 0
    Return 0
End Function
Function CountedLayersHudPaintable__new_5%(p_partInterfaceArray%, p_dropSize%, p_startIndex%, p_countedTotalStringColor%, p_countedPartsBorder%)
    Local this%
    CountedLayersHudPaintable__clinit()
    this = jnew(jcid_CountedLayersHudPaintable, jsize_CountedLayersHudPaintable)
    CountedLayersHudPaintable__init_5(this, p_partInterfaceArray, p_dropSize, p_startIndex, p_countedTotalStringColor, p_countedPartsBorder)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CountedLayersHudPaintable__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_font%, l_XXString%
    l_graphics = p_graphics
    l_font = jm_getFont_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CountedLayersHudPaintable__uset_height(this, jm_getHeight_0(l_font))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (CountedLayersHudPaintable__uget_dropSize(this) > jm_getHeight_0(l_font)) Then
        CountedLayersHudPaintable__uset_height(this, CountedLayersHudPaintable__uget_dropSize(this))
    EndIf
    If (CountedLayersHudPaintable__sget_XXStringWidth() = 0) Then
        l_XXString = jr_str(jls_c51b57a703ba1c58)
        CountedLayersHudPaintable__sset_XXStringWidth(jm_stringWidth_1__hS(l_font, l_XXString))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    CountedLayersHudPaintable__uset_myFontProcessor(this, MyFontProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CountedLayersHudPaintable__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_lastWidth%, l_widthEdge%, l_size%, l_count%, l_y%, l_countedLayerInterfaceFactory%
    Local l_pickedUpLayerInterfaceFactoryInterface%, l_layerInterface%, l_charArray%, l_index%
    Local jfirst_N73085%
    l_graphics = p_graphics
    jm_process_1__hO__xGraphics(CountedLayersHudPaintable__uget_myFontProcessor(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_lastWidth = jm_getLastWidth_0(CountedLayersHudPaintable__uget_displayInfoSingleton(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_widthEdge = (l_lastWidth - CountedLayersHudPaintable__uget_dropSize(this))
    l_size = jr_alen(CountedLayersHudPaintable__uget_partInterfaceArray(this))
    l_count = 0
    l_y = 0
    l_countedLayerInterfaceFactory = 0
    l_pickedUpLayerInterfaceFactoryInterface = 0
    l_layerInterface = 0
    l_charArray = 0
    l_index = CountedLayersHudPaintable__uget_startIndex(this)
    jfirst_N73085 = 1
    Repeat
        If (Not jfirst_N73085) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N73085 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_countedLayerInterfaceFactory = jr_aget(CountedLayersHudPaintable__uget_partInterfaceArray(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_getTotal_0(l_countedLayerInterfaceFactory) > 0) Then
            l_pickedUpLayerInterfaceFactoryInterface = jm_getCountedPickedUpLayerInterfaceFactory_0(l_countedLayerInterfaceFactory)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_layerInterface = jm_getIconLayer_0(l_pickedUpLayerInterfaceFactoryInterface)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_y = (40 + ((l_count * CountedLayersHudPaintable__uget_height(this))))
            jm_setPosition_3__hIII(l_layerInterface, l_widthEdge, l_y, jm_getZP_0(l_layerInterface))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_paint_1__hO__xGraphics(l_layerInterface, l_graphics)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setColor_1__hI(l_graphics, CountedLayersHudPaintable__uget_countedTotalStringColor(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_paint_1__hO__xGraphics(l_countedLayerInterfaceFactory, l_graphics)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_charArray = jm_getTotalString_0(l_countedLayerInterfaceFactory)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_drawChars_6__hAIIIII(l_graphics, l_charArray, 0, jr_alen(l_charArray), (l_widthEdge - jm_getXOffset_0(l_countedLayerInterfaceFactory)), l_y, 0)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_count = (l_count + 1)
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_count > 0) Then
        jm_setColor_1__hI(l_graphics, CountedLayersHudPaintable__uget_countedPartsBorder(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_drawRect_4__hIIII(l_graphics, (l_lastWidth - ((CountedLayersHudPaintable__sget_XXStringWidth() + CountedLayersHudPaintable__uget_dropSize(this)))), 40, (CountedLayersHudPaintable__sget_XXStringWidth() + CountedLayersHudPaintable__uget_dropSize(this)), (((l_count * CountedLayersHudPaintable__uget_height(this))) + 3))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function CountedLayersHudPaintable__m_paintThreed_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function
; jstr jls_c51b57a703ba1c58 "XX"

