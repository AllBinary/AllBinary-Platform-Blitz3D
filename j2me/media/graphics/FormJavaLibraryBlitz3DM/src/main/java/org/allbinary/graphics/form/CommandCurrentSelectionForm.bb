; jpackage org.allbinary.graphics.form
; jclass CommandCurrentSelectionForm extends ScrollCurrentSelectionForm implements UpdateMyFontInterface
; jfield CommandCurrentSelectionForm selectedAnimationArray unSelectedAnimationArray
Global CommandCurrentSelectionForm__sinit% = 0
Global CommandCurrentSelectionForm__sv_BUTTON_GAP% = 0
Function CommandCurrentSelectionForm__sget_BUTTON_GAP%()
    CommandCurrentSelectionForm__clinit()
    Return CommandCurrentSelectionForm__sv_BUTTON_GAP
    Return 0
End Function
Function CommandCurrentSelectionForm__sset_BUTTON_GAP%(v%)
    CommandCurrentSelectionForm__clinit()
    CommandCurrentSelectionForm__sv_BUTTON_GAP = v
    Return v
    Return 0
End Function
Function CommandCurrentSelectionForm__clinit%()
    If (CommandCurrentSelectionForm__sinit <> 0) Then
        Return 0
    EndIf
    CommandCurrentSelectionForm__sinit = 1
    ScrollCurrentSelectionForm__clinit()
    CommandCurrentSelectionForm__sv_BUTTON_GAP = 3
    Return 0
    Return 0
End Function
Function CommandCurrentSelectionForm__initFields%(this%)
    CommandCurrentSelectionForm__uset_selectedAnimationArray(this, jr_newArray(16))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommandCurrentSelectionForm__uset_unSelectedAnimationArray(this, jr_newArray(16))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CommandCurrentSelectionForm__m_centeredLeft_1__pI%(this%, p_width%)
    Local l_width%
    l_width = p_width
    Return jidiv(((jm_getMaxX_0(CommandCurrentSelectionForm__uget_rectangle(this)) - l_width)), 2)
    Return 0
    Return 0
End Function
Function CommandCurrentSelectionForm__m_getXVerticalForm_4__pIOII__xint_ABCustomItem_int_int%(this%, p_index%, p_item%, p_dx%, p_dy%)
    Local l_index%, l_item%, l_dx%, l_dy%, l_buttonWidth%
    l_index = p_index
    l_item = p_item
    l_dx = p_dx
    l_dy = p_dy
    l_buttonWidth = ((jm_getMinimumWidth_0(l_item) + CommandCurrentSelectionForm__uget_border(this)) - CommandCurrentSelectionForm__sget_BUTTON_GAP())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return (((jm_centeredLeft_1__hI(this, l_buttonWidth) - l_dx) + CommandCurrentSelectionForm__uget_halfBorder(this)) + CommandCurrentSelectionForm__sget_BUTTON_GAP())
    Return 0
    Return 0
End Function
Function CommandCurrentSelectionForm__m_getSelectedIndexForPointVerticalDx_4__pIOII__xint_ABCustomItem_int_int%(this%, p_index%, p_item%, p_dx%, p_dy%)
    Local l_index%, l_item%, l_dx%, l_dy%
    l_index = p_index
    l_item = p_item
    l_dx = p_dx
    l_dy = p_dy
    Return jm_centeredLeft_1__hU(this, (jm_getMinimumWidth_0(l_item) + CommandCurrentSelectionForm__uget_border(this)))
    Return 0
    Return 0
End Function
Function CommandCurrentSelectionForm__init_6%(this%, p_title%, p_items%, p_border%, p_moveForSmallScreen%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local l_title%, l_items%, l_border%, l_moveForSmallScreen%, l_backgroundBasicColor%, l_foregroundBasicColor%
    l_title = p_title
    l_items = p_items
    l_border = p_border
    l_moveForSmallScreen = p_moveForSmallScreen
    l_backgroundBasicColor = p_backgroundBasicColor
    l_foregroundBasicColor = p_foregroundBasicColor
    ScrollCurrentSelectionForm__init_8(this, l_title, l_items, ItemPaintableFactory__s_getInstance_0(), l_border, ($FFFFFFFD), l_moveForSmallScreen, l_backgroundBasicColor, l_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommandCurrentSelectionForm__initFields(this)
    jm_initAnimations_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addAll_1__hA__xABCustomItemA(this, l_items)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CommandCurrentSelectionForm__new_6%(p_title%, p_items%, p_border%, p_moveForSmallScreen%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local this%
    CommandCurrentSelectionForm__clinit()
    this = jnew(jcid_CommandCurrentSelectionForm, jsize_CommandCurrentSelectionForm)
    CommandCurrentSelectionForm__init_6(this, p_title, p_items, p_border, p_moveForSmallScreen, p_backgroundBasicColor, p_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CommandCurrentSelectionForm__m_updateMeasurement_1__pO__xGraphics%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_updateAll_2__hOU(this, l_graphics, jm_getAllitems_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScrollCurrentSelectionForm__m_updateMeasurement_1__hO__xGraphics(this, l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CommandCurrentSelectionForm__m_initAnimations_0%(this%)
    Local l_nullAnimation%, l_index%, jfirst_N78812%, jfirst_N78926%
    l_nullAnimation = jm_getInstance_1__hI(NullAnimationFactory__s_getFactoryInstance_0(), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = jr_alen(CommandCurrentSelectionForm__uget_selectedAnimationArray(this))
    jfirst_N78812 = 1
    Repeat
        jfirst_N78812 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jr_aset(CommandCurrentSelectionForm__uget_selectedAnimationArray(this), l_index, l_nullAnimation)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = jr_alen(CommandCurrentSelectionForm__uget_unSelectedAnimationArray(this))
    jfirst_N78926 = 1
    Repeat
        jfirst_N78926 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jr_aset(CommandCurrentSelectionForm__uget_unSelectedAnimationArray(this), l_index, l_nullAnimation)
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
Function CommandCurrentSelectionForm__m_addAll_1__pA__xABCustomItemA%(this%, p_items%)
    Local l_items%, l_index%, jfirst_N79065%
    l_items = p_items
    l_index = jr_alen(l_items)
    jfirst_N79065 = 1
    Repeat
        jfirst_N79065 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jm_addAt_2__hIO(this, l_index, jr_aget(l_items, l_index))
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
Function CommandCurrentSelectionForm__m_addAt_2__pIO__xint_ABCustomItem%(this%, p_index%, p_item%)
    Local l_index%, l_item%, l_basicColorFactory%, l_buttonColor%, l_selectedButtonColor%, l_width%
    Local l_height%, l_adjustedBorder%, l_offset%, l_rectWidth%, l_rectHeight%, jt_0%, jt_1%
    l_index = p_index
    l_item = p_item
    l_basicColorFactory = BasicColorFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_buttonColor = jgetf_TRANSPARENT_GREY(l_basicColorFactory)
    l_selectedButtonColor = jgetf_TRANSPARENT_RED(l_basicColorFactory)
    l_width = jm_getMinimumWidth_0(l_item)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_height = jm_getMinimumHeight_0(l_item)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_adjustedBorder = CommandCurrentSelectionForm__sget_BUTTON_GAP()
    l_offset = (0 - ((CommandCurrentSelectionForm__uget_halfBorder(this) + l_adjustedBorder)))
    l_rectWidth = ((l_width + CommandCurrentSelectionForm__uget_border(this)) - l_adjustedBorder)
    l_rectHeight = ((l_height + CommandCurrentSelectionForm__uget_border(this)) - l_adjustedBorder)
    jt_0 = (J2MEUtil__s_isJ2ME_0() <> 0)
    If Not jt_0 Then
        jt_0 = (J2MEUtil__s_isHTML_0() <> 0)
    EndIf
    If jt_0 Then
        jr_aset(CommandCurrentSelectionForm__uget_selectedAnimationArray(this), l_index, RectangleAdjustedAnimation__new_5(l_rectWidth, l_rectHeight, l_offset, l_offset, l_selectedButtonColor))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jr_aset(CommandCurrentSelectionForm__uget_selectedAnimationArray(this), l_index, RectangleFilledAdjustedAnimation__new_5(l_rectWidth, l_rectHeight, l_offset, l_offset, l_selectedButtonColor))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_adjustedBorder = 4
    jt_1 = (J2MEUtil__s_isJ2ME_0() <> 0)
    If Not jt_1 Then
        jt_1 = (J2MEUtil__s_isHTML_0() <> 0)
    EndIf
    If jt_1 Then
        jr_aset(CommandCurrentSelectionForm__uget_unSelectedAnimationArray(this), l_index, RectangleAdjustedAnimation__new_5(l_rectWidth, l_rectHeight, l_offset, l_offset, l_buttonColor))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jr_aset(CommandCurrentSelectionForm__uget_unSelectedAnimationArray(this), l_index, RectangleFilledAdjustedAnimation__new_5(l_rectWidth, l_rectHeight, l_offset, l_offset, l_buttonColor))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function CommandCurrentSelectionForm__m_updateAll_2__pOA__xGraphics_ABCustomItemA%(this%, p_graphics%, p_items%)
    Local l_graphics%, l_items%, l_index%, jfirst_N80262%
    l_graphics = p_graphics
    l_items = p_items
    l_index = jr_alen(l_items)
    jfirst_N80262 = 1
    Repeat
        jfirst_N80262 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jm_preMeasurement_1__hO__xGraphics(jr_aget(l_items, l_index), l_graphics)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_updateAt_2__hIO(this, l_index, jr_aget(l_items, l_index))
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
Function CommandCurrentSelectionForm__m_updateAt_2__pIO__xint_ABCustomItem%(this%, p_index%, p_item%)
    Local l_index%, l_item%, l_basicColorFactory%, l_buttonColor%, l_selectedButtonColor%, l_width%
    Local l_height%, l_adjustedBorder%, l_offset%, l_rectWidth%, l_rectHeight%, jt_0%, l_rectangleAdjustedAnimation%
    Local jt_1%
    l_index = p_index
    l_item = p_item
    l_basicColorFactory = BasicColorFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_buttonColor = jgetf_TRANSPARENT_GREY(l_basicColorFactory)
    l_selectedButtonColor = jgetf_TRANSPARENT_RED(l_basicColorFactory)
    l_width = jm_getMinimumWidth_0(l_item)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_height = jm_getMinimumHeight_0(l_item)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_adjustedBorder = CommandCurrentSelectionForm__sget_BUTTON_GAP()
    l_offset = (0 - ((CommandCurrentSelectionForm__uget_halfBorder(this) + l_adjustedBorder)))
    l_rectWidth = ((l_width + CommandCurrentSelectionForm__uget_border(this)) - l_adjustedBorder)
    l_rectHeight = ((l_height + CommandCurrentSelectionForm__uget_border(this)) - l_adjustedBorder)
    jt_0 = (J2MEUtil__s_isJ2ME_0() <> 0)
    If Not jt_0 Then
        jt_0 = (J2MEUtil__s_isHTML_0() <> 0)
    EndIf
    If jt_0 Then
        l_rectangleAdjustedAnimation = jr_aget(CommandCurrentSelectionForm__uget_selectedAnimationArray(this), l_index)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setWidth_1__hI(l_rectangleAdjustedAnimation, l_rectWidth)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setHeight_1__hI(l_rectangleAdjustedAnimation, l_rectHeight)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setOffsetX_1__hI(l_rectangleAdjustedAnimation, l_offset)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setOffsetY_1__hI(l_rectangleAdjustedAnimation, l_offset)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setBasicColorP_1__hO__xBasicColor(l_rectangleAdjustedAnimation, l_selectedButtonColor)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_rectangleAdjustedAnimation = jr_aget(CommandCurrentSelectionForm__uget_selectedAnimationArray(this), l_index)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setWidth_1__hI(l_rectangleAdjustedAnimation, l_rectWidth)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setHeight_1__hI(l_rectangleAdjustedAnimation, l_rectHeight)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setOffsetX_1__hI(l_rectangleAdjustedAnimation, l_offset)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setOffsetY_1__hI(l_rectangleAdjustedAnimation, l_offset)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setBasicColorP_1__hO__xBasicColor(l_rectangleAdjustedAnimation, l_selectedButtonColor)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_adjustedBorder = 4
    jt_1 = (J2MEUtil__s_isJ2ME_0() <> 0)
    If Not jt_1 Then
        jt_1 = (J2MEUtil__s_isHTML_0() <> 0)
    EndIf
    If jt_1 Then
        l_rectangleAdjustedAnimation = jr_aget(CommandCurrentSelectionForm__uget_unSelectedAnimationArray(this), l_index)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setWidth_1__hI(l_rectangleAdjustedAnimation, l_rectWidth)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setHeight_1__hI(l_rectangleAdjustedAnimation, l_rectHeight)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setOffsetX_1__hI(l_rectangleAdjustedAnimation, l_offset)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setOffsetY_1__hI(l_rectangleAdjustedAnimation, l_offset)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setBasicColorP_1__hO__xBasicColor(l_rectangleAdjustedAnimation, l_buttonColor)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_rectangleAdjustedAnimation = jr_aget(CommandCurrentSelectionForm__uget_unSelectedAnimationArray(this), l_index)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setWidth_1__hI(l_rectangleAdjustedAnimation, l_rectWidth)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setHeight_1__hI(l_rectangleAdjustedAnimation, l_rectHeight)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setOffsetX_1__hI(l_rectangleAdjustedAnimation, l_offset)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setOffsetY_1__hI(l_rectangleAdjustedAnimation, l_offset)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setBasicColorP_1__hO__xBasicColor(l_rectangleAdjustedAnimation, l_buttonColor)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function CommandCurrentSelectionForm__m_getSelectedCommand_0%(this%)
    Local l_index%, l_commandTextItem%
    l_index = ScrollCurrentSelectionForm__m_getSelectedIndex_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commandTextItem = jm_get_1__hI(this, l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getCommand_0(l_commandTextItem)
    Return 0
    Return 0
End Function
Function CommandCurrentSelectionForm__m_append_1__pO__xABCustomItem%(this%, p_item%)
    Local l_item%, l_result%
    l_item = p_item
    l_result = ScrollCurrentSelectionForm__m_append_1__hO__xABCustomItem(this, l_item)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addAt_2__hIO__xint_ABCustomItem(this, l_result, l_item)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_result
    Return 0
    Return 0
End Function
Function CommandCurrentSelectionForm__m_delete_1__pI%(this%, p_itemNum%)
    Local l_itemNum%
    l_itemNum = p_itemNum
    ScrollCurrentSelectionForm__m_delete_1__hI(this, l_itemNum)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CommandCurrentSelectionForm__m_deleteAll_0%(this%)
    jm_initAnimations_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScrollCurrentSelectionForm__m_deleteAll_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CommandCurrentSelectionForm__m_insert_2__pIO__xint_ABCustomItem%(this%, p_itemNum%, p_item%)
    Local l_itemNum%, l_item%
    l_itemNum = p_itemNum
    l_item = p_item
    ScrollCurrentSelectionForm__m_insert_2__hIO__xint_ABCustomItem(this, l_itemNum, l_item)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CommandCurrentSelectionForm__m_set_2__pIO__xint_ABCustomItem%(this%, p_itemNum%, p_item%)
    Local l_itemNum%, l_item%
    l_itemNum = p_itemNum
    l_item = p_item
    ScrollCurrentSelectionForm__m_set_2__hIO__xint_ABCustomItem(this, l_itemNum, l_item)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CommandCurrentSelectionForm__m_paint_1__pO__xGraphics%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_process_1__hO__xGraphics(CommandCurrentSelectionForm__uget_myFontProcessor(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScrollCurrentSelectionForm__m_paint_1__hO__xGraphics(this, l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CommandCurrentSelectionForm__m_paintItem_5__pOIOII__xGraphics_int_ABCustomItem_int_int%(this%, p_graphics%, p_index%, p_item%, p_x%, p_y%)
    Local l_graphics%, l_index%, l_item%, l_x%, l_y%
    l_graphics = p_graphics
    l_index = p_index
    l_item = p_item
    l_x = p_x
    l_y = p_y
    jm_paintXY_3__hOII__xGraphics_int_int(jr_aget(CommandCurrentSelectionForm__uget_selectedAnimationArray(this), l_index), l_graphics, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ScrollCurrentSelectionForm__m_paintItem_5__hOIOII__xGraphics_int_ABCustomItem_int_int(this, l_graphics, l_index, l_item, l_x, l_y)
    Return 0
    Return 0
End Function
Function CommandCurrentSelectionForm__m_paintUnselectedItem_5__pOIOII__xGraphics_int_ABCustomItem_int_int%(this%, p_graphics%, p_index%, p_item%, p_x%, p_y%)
    Local l_graphics%, l_index%, l_item%, l_x%, l_y%
    l_graphics = p_graphics
    l_index = p_index
    l_item = p_item
    l_x = p_x
    l_y = p_y
    jm_paintXY_3__hOII__xGraphics_int_int(jr_aget(CommandCurrentSelectionForm__uget_unSelectedAnimationArray(this), l_index), l_graphics, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ScrollCurrentSelectionForm__m_paintUnselectedItem_5__hOIOII__xGraphics_int_ABCustomItem_int_int(this, l_graphics, l_index, l_item, l_x, l_y)
    Return 0
    Return 0
End Function

