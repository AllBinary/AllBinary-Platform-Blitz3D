; jpackage org.allbinary.graphics.form
; jclass ScrollSelectionForm extends PaintableForm
; jfield ScrollSelectionForm rectangleCollisionUtil border halfBorder buttonBasicColor scrollSelectionFormFormTypeItemIndexPaintable formTypeItemIndexDx paintable adjustedExtraBorder
Global ScrollSelectionForm__sinit% = 0
Global ScrollSelectionForm__sv_NULL_SCROLL_SELECTION_FORM% = 0
Function ScrollSelectionForm__sget_NULL_SCROLL_SELECTION_FORM%()
    ScrollSelectionForm__clinit()
    Return ScrollSelectionForm__sv_NULL_SCROLL_SELECTION_FORM
    Return 0
End Function
Function ScrollSelectionForm__sset_NULL_SCROLL_SELECTION_FORM%(v%)
    ScrollSelectionForm__clinit()
    ScrollSelectionForm__sv_NULL_SCROLL_SELECTION_FORM = v
    Return v
    Return 0
End Function
Global ScrollSelectionForm__sv_NULL_SCROLL_SELECTION_HORIZONTAL_FORM% = 0
Function ScrollSelectionForm__sget_NULL_SCROLL_SELECTION_HORIZONTAL_FORM%()
    ScrollSelectionForm__clinit()
    Return ScrollSelectionForm__sv_NULL_SCROLL_SELECTION_HORIZONTAL_FORM
    Return 0
End Function
Function ScrollSelectionForm__sset_NULL_SCROLL_SELECTION_HORIZONTAL_FORM%(v%)
    ScrollSelectionForm__clinit()
    ScrollSelectionForm__sv_NULL_SCROLL_SELECTION_HORIZONTAL_FORM = v
    Return v
    Return 0
End Function
Global ScrollSelectionForm__sv_INSIDE_FORM% = 0
Function ScrollSelectionForm__sget_INSIDE_FORM%()
    ScrollSelectionForm__clinit()
    Return ScrollSelectionForm__sv_INSIDE_FORM
    Return 0
End Function
Function ScrollSelectionForm__sset_INSIDE_FORM%(v%)
    ScrollSelectionForm__clinit()
    ScrollSelectionForm__sv_INSIDE_FORM = v
    Return v
    Return 0
End Function
Global ScrollSelectionForm__sv_IS_IN_FORM% = 0
Function ScrollSelectionForm__sget_IS_IN_FORM%()
    ScrollSelectionForm__clinit()
    Return ScrollSelectionForm__sv_IS_IN_FORM
    Return 0
End Function
Function ScrollSelectionForm__sset_IS_IN_FORM%(v%)
    ScrollSelectionForm__clinit()
    ScrollSelectionForm__sv_IS_IN_FORM = v
    Return v
    Return 0
End Function
Global ScrollSelectionForm__sv_GET_SELECTED_INDEX% = 0
Function ScrollSelectionForm__sget_GET_SELECTED_INDEX%()
    ScrollSelectionForm__clinit()
    Return ScrollSelectionForm__sv_GET_SELECTED_INDEX
    Return 0
End Function
Function ScrollSelectionForm__sset_GET_SELECTED_INDEX%(v%)
    ScrollSelectionForm__clinit()
    ScrollSelectionForm__sv_GET_SELECTED_INDEX = v
    Return v
    Return 0
End Function
Function ScrollSelectionForm__clinit%()
    If (ScrollSelectionForm__sinit <> 0) Then
        Return 0
    EndIf
    ScrollSelectionForm__sinit = 1
    PaintableForm__clinit()
    ScrollSelectionForm__sv_NULL_SCROLL_SELECTION_FORM = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    ScrollSelectionForm__sv_NULL_SCROLL_SELECTION_HORIZONTAL_FORM = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    ScrollSelectionForm__sv_INSIDE_FORM = jr_str(jls_b2cbc116bab35b7a)
    ScrollSelectionForm__sv_IS_IN_FORM = jr_str(jls_aa3e93f51c3c73f0)
    ScrollSelectionForm__sv_GET_SELECTED_INDEX = jr_str(jls_5ade054278b2ec6c)
    Return 0
    Return 0
End Function
Function ScrollSelectionForm__initFields%(this%)
    ScrollSelectionForm__uset_rectangleCollisionUtil(this, RectangleCollisionUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScrollSelectionForm__uset_scrollSelectionFormFormTypeItemIndexPaintable(this, ItemIndexPaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScrollSelectionForm__uset_formTypeItemIndexDx(this, ItemIndexDx__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScrollSelectionForm__uset_paintable(this, ItemPaintableFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ScrollSelectionForm__s_createForm_6__pSAOIOO%(p_title%, p_items%, p_formPaintableFactory%, p_border%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local l_title%, l_items%, l_formPaintableFactory%, l_border%, l_backgroundBasicColor%, l_foregroundBasicColor%
    Local l_commonStrings%, l_logUtil%, jt_0%, l_e%
    ScrollSelectionForm__clinit()
    l_title = p_title
    l_items = p_items
    l_formPaintableFactory = p_formPaintableFactory
    l_border = p_border
    l_backgroundBasicColor = p_backgroundBasicColor
    l_foregroundBasicColor = p_foregroundBasicColor
    Repeat
        If (l_formPaintableFactory = ItemPaintableFactory__s_getInstance_0()) Then
            Return ScrollSelectionForm__new_7(l_title, l_items, l_formPaintableFactory, l_border, ($FFFFFFFD), l_backgroundBasicColor, l_foregroundBasicColor)
        Else
            l_commonStrings = CommonStrings__s_getInstance_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            l_logUtil = LogUtil__s_getInstance_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS__xString_LogUtil_String(l_logUtil, jgetf_EXCEPTION(l_commonStrings), l_logUtil, jgetf_EXCEPTION(l_commonStrings))
            If (jexc <> 0) Then
                Exit
            EndIf
            Return PaintableForm__s_getNullPaintableForm_0()
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_logUtil = LogUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), l_logUtil, jgetf_EXCEPTION(l_commonStrings), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return PaintableForm__s_getNullPaintableForm_0()
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ScrollSelectionForm__s_getNullScrollSelectionForm_0%()
    ScrollSelectionForm__clinit()
    If (ScrollSelectionForm__sget_NULL_SCROLL_SELECTION_FORM() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        ScrollSelectionForm__sset_NULL_SCROLL_SELECTION_FORM(ScrollSelectionForm__s_createForm_6__hSAUIUU(jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), jr_newArray(0), ItemPaintableFactory__s_getInstance_0(), 0, jgetf_BLACK(BasicColorFactory__s_getInstance_0()), jgetf_WHITE(BasicColorFactory__s_getInstance_0())))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return ScrollSelectionForm__sget_NULL_SCROLL_SELECTION_FORM()
    Return 0
    Return 0
End Function
Function ScrollSelectionForm__s_getNullScrollSelectionFormHorizontal_0%()
    ScrollSelectionForm__clinit()
    If (ScrollSelectionForm__sget_NULL_SCROLL_SELECTION_HORIZONTAL_FORM() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        ScrollSelectionForm__sset_NULL_SCROLL_SELECTION_HORIZONTAL_FORM(ScrollSelectionForm__s_createForm_6__hSAUIUU(jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), jr_newArray(0), ItemPaintableFactory__s_getInstance_0(), 0, jgetf_BLACK(BasicColorFactory__s_getInstance_0()), jgetf_WHITE(BasicColorFactory__s_getInstance_0())))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return ScrollSelectionForm__sget_NULL_SCROLL_SELECTION_HORIZONTAL_FORM()
    Return 0
    Return 0
End Function
Function ScrollSelectionForm__init_7%(this%, p_title%, p_items%, p_formPaintableFactory%, p_border%, p_adjustedExtraBorder%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local l_title%, l_items%, l_formPaintableFactory%, l_border%, l_adjustedExtraBorder%, l_backgroundBasicColor%
    Local l_foregroundBasicColor%
    l_title = p_title
    l_items = p_items
    l_formPaintableFactory = p_formPaintableFactory
    l_border = p_border
    l_adjustedExtraBorder = p_adjustedExtraBorder
    l_backgroundBasicColor = p_backgroundBasicColor
    l_foregroundBasicColor = p_foregroundBasicColor
    PaintableForm__init_4(this, l_title, l_items, l_backgroundBasicColor, l_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScrollSelectionForm__initFields(this)
    ScrollSelectionForm__uset_adjustedExtraBorder(this, l_adjustedExtraBorder)
    ScrollSelectionForm__uset_buttonBasicColor(this, l_foregroundBasicColor)
    ScrollSelectionForm__uset_border(this, l_border)
    ScrollSelectionForm__uset_halfBorder(this, (jishr(l_border, 1)))
    ScrollSelectionForm__uset_paintable(this, jm_getInstanceItemPaintable_1__hO(l_formPaintableFactory, this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ScrollSelectionForm__new_7%(p_title%, p_items%, p_formPaintableFactory%, p_border%, p_adjustedExtraBorder%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local this%
    ScrollSelectionForm__clinit()
    this = jnew(jcid_ScrollSelectionForm, jsize_ScrollSelectionForm)
    ScrollSelectionForm__init_7(this, p_title, p_items, p_formPaintableFactory, p_border, p_adjustedExtraBorder, p_backgroundBasicColor, p_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ScrollSelectionForm__m_init_2__pOO%(this%, p_rectangle%, p_formType%)
    Local l_rectangle%, l_formType%, l_formTypeFactory%
    l_rectangle = p_rectangle
    l_formType = p_formType
    PaintableForm__m_init_2__hOO__xRectangle_FormType(this, l_rectangle, l_formType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_formTypeFactory = FormTypeFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_formType = jgetf_HORIZONTAL_FORM(l_formTypeFactory)) Then
        ScrollSelectionForm__uset_scrollSelectionFormFormTypeItemIndexPaintable(this, ScrollSelectionFormHorizontalPaintable__new_1(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        ScrollSelectionForm__uset_formTypeItemIndexDx(this, ScrollSelectionFormHorizontalDx__new_1(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (l_formType = jgetf_VERTICAL_CENTER_FORM(l_formTypeFactory)) Then
        ScrollSelectionForm__uset_scrollSelectionFormFormTypeItemIndexPaintable(this, ScrollSelectionFormVerticalPaintable__new_1(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        ScrollSelectionForm__uset_formTypeItemIndexDx(this, ScrollSelectionFormVericalDx__new_1(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (l_formType = jgetf_TEMP_HORIZONTAL_FORM(l_formTypeFactory)) Then
        ScrollSelectionForm__uset_scrollSelectionFormFormTypeItemIndexPaintable(this, ScrollSelectionFormTempHorizontalPaintable__new_1(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        ScrollSelectionForm__uset_formTypeItemIndexDx(this, ScrollSelectionFormTempHorizontalDx__new_1(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (l_formType = jgetf_NULL_FORM_TYPE(l_formTypeFactory)) Then
    Else
        jthrow(Exception__new_1(jgetf_UNK(l_formTypeFactory)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ScrollSelectionForm__m_paintItemHorizontal_5__pOIOII%(this%, p_graphics%, p_index%, p_item%, p_x%, p_y%)
    Local l_graphics%, l_index%, l_item%, l_x%, l_y%, l_width%
    l_graphics = p_graphics
    l_index = p_index
    l_item = p_item
    l_x = p_x
    l_y = p_y
    l_width = jm_getMinimumWidth_0(l_item)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ((l_x + l_width) + ScrollSelectionForm__uget_border(this))
    Return 0
    Return 0
End Function
Function ScrollSelectionForm__m_paintItemVertical_5__pOIOII%(this%, p_graphics%, p_index%, p_item%, p_x%, p_y%)
    Local l_graphics%, l_index%, l_item%, l_x%, l_y%, l_height%
    l_graphics = p_graphics
    l_index = p_index
    l_item = p_item
    l_x = p_x
    l_y = p_y
    l_height = jm_getMinimumHeight_0(l_item)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ((l_y + l_height) + ScrollSelectionForm__uget_border(this))
    Return 0
    Return 0
End Function
Function ScrollSelectionForm__m_paintItemTempHorizontal_5__pOIOII%(this%, p_graphics%, p_index%, p_item%, p_x%, p_y%)
    Local l_graphics%, l_index%, l_item%, l_x%, l_y%
    l_graphics = p_graphics
    l_index = p_index
    l_item = p_item
    l_x = p_x
    l_y = p_y
    Return 0
    Return 0
    Return 0
End Function
Function ScrollSelectionForm__m_getSelectedIndexForPointHorizontalDx_4__pIOII%(this%, p_index%, p_item%, p_dx%, p_dy%)
    Local l_index%, l_item%, l_dx%, l_dy%
    l_index = p_index
    l_item = p_item
    l_dx = p_dx
    l_dy = p_dy
    Return (l_dx - ScrollSelectionForm__uget_halfBorder(this))
    Return 0
    Return 0
End Function
Function ScrollSelectionForm__m_getSelectedIndexForPointVerticalDx_4__pIOII%(this%, p_index%, p_item%, p_dx%, p_dy%)
    Local l_index%, l_item%, l_dx%, l_dy%
    l_index = p_index
    l_item = p_item
    l_dx = p_dx
    l_dy = p_dy
    Return (l_dx + jm_getDiffX_1__hO__xABCustomItem(this, l_item))
    Return 0
    Return 0
End Function
Function ScrollSelectionForm__m_getSelectedIndexForPointTempHorizontalDx_4__pIOII%(this%, p_index%, p_item%, p_dx%, p_dy%)
    Local l_index%, l_item%, l_dx%, l_dy%
    l_index = p_index
    l_item = p_item
    l_dx = p_dx
    l_dy = p_dy
    Return (l_dx + jm_getDiffX_1__hO__xABCustomItem(this, l_item))
    Return 0
    Return 0
End Function
Function ScrollSelectionForm__m_append_1__pO%(this%, p_item%)
    Local l_item%
    l_item = p_item
    Return PaintableForm__m_append_1__hO__xABCustomItem(this, l_item)
    Return 0
    Return 0
End Function
Function ScrollSelectionForm__m_getSelectedItem_1__pO%(this%, p_point%)
    Local l_point%, l_index%
    l_point = p_point
    l_index = jm_getSelectedIndexForPoint_1__hO__xGPoint(this, l_point)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_index <> ($FFFFFFFF)) Then
        Return jm_get_1__hI(this, l_index)
    Else
        Return ABCustomItem__s_getNullInstance_0()
    EndIf
    Return 0
    Return 0
End Function
Function ScrollSelectionForm__m_getItemIndex_1__pO%(this%, p_item%)
    Local l_item%, l_nextItem%, l_size%, l_index%, jfirst_N84507%
    l_item = p_item
    l_nextItem = 0
    l_size = jm_size_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N84507 = 1
    Repeat
        If (Not jfirst_N84507) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N84507 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_nextItem = jm_get_1__hI(this, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_nextItem = l_item) Then
            Return l_index
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ($FFFFFFFF)
    Return 0
    Return 0
End Function
Function ScrollSelectionForm__m_getStartIndex_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function ScrollSelectionForm__m_getSelectedIndexForPoint_1__pO%(this%, p_point%)
    Local l_point%, l_start%, l_size%, l_dx%, l_dy%, l_formTypeFactory%, l_commonLabels%, l_stringBuffer%
    Local l_item%, l_width%, l_height%, l_diffX%, l_index%, jfirst_N85469%
    l_point = p_point
    l_start = jm_getStartIndex_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_dx = jm_getDx_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_dy = jm_getDy_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_formTypeFactory = FormTypeFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonLabels = CommonLabels__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_START_LABEL(l_commonLabels))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_start)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_TOTAL_LABEL(l_commonLabels))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_size)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(ScrollSelectionForm__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, ScrollSelectionForm__sget_GET_SELECTED_INDEX())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_item = 0
    l_width = 0
    l_height = 0
    l_diffX = 0
    l_index = l_start
    jfirst_N85469 = 1
    Repeat
        If (Not jfirst_N85469) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N85469 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_item = jm_get_1__hI(this, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_width = jm_getMinimumWidth_0(l_item)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_height = jm_getMinimumHeight_0(l_item)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_diffX = jm_getDx_4__hIOII__xint_ABCustomItem_int_int(ScrollSelectionForm__uget_formTypeItemIndexDx(this), l_index, l_item, l_dx, l_dy)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isInside_6__hIIIIII(ScrollSelectionForm__uget_rectangleCollisionUtil(this), l_diffX, (l_dy - ScrollSelectionForm__uget_halfBorder(this)), ((l_diffX + l_width) + ScrollSelectionForm__uget_border(this)), (((l_dy + l_height) + ScrollSelectionForm__uget_halfBorder(this)) + 1), jm_getX_0(l_point), jm_getY_0(l_point)) <> 0) Then
            jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_ITEM_LABEL(l_commonLabels))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_getLabel_0(l_item))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_SPACE(CommonSeps__s_getInstance_0()))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_INDEX_LABEL(l_commonLabels))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_appendint_1__hI(l_stringBuffer, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(ScrollSelectionForm__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, ScrollSelectionForm__sget_GET_SELECTED_INDEX())
            If (jexc <> 0) Then
                Exit
            EndIf
            Return l_index
        EndIf
        If (ScrollSelectionForm__uget_formType(this) = jgetf_HORIZONTAL_FORM(l_formTypeFactory)) Then
            l_dx = ((l_dx + l_width) + ScrollSelectionForm__uget_border(this))
            If (l_dx > jm_getMaxX_0(ScrollSelectionForm__uget_rectangle(this))) Then
                Exit
            EndIf
        ElseIf (ScrollSelectionForm__uget_formType(this) = jgetf_VERTICAL_CENTER_FORM(l_formTypeFactory)) Then
            l_dy = ((l_dy + l_height) + ScrollSelectionForm__uget_border(this))
            If (l_dy > jm_getMaxY_0(ScrollSelectionForm__uget_rectangle(this))) Then
                Exit
            EndIf
        ElseIf (ScrollSelectionForm__uget_formType(this) = jgetf_NULL_FORM_TYPE(l_formTypeFactory)) Then
        Else
            jthrow(Exception__new_1(jgetf_UNK(l_formTypeFactory)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ($FFFFFFFF)
    Return 0
    Return 0
End Function
Function ScrollSelectionForm__m_processInputKey_1__pI%(this%, p_gameKeyCode%)
    Local l_gameKeyCode%, l_formTypeFactory%, l_index%, jt_0%, l_max%
    l_gameKeyCode = p_gameKeyCode
    l_formTypeFactory = FormTypeFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_size_0(this) = 0) Then
        Return ($FFFFFFFF)
    EndIf
    l_index = jm_getSelectedIndex_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (ScrollSelectionForm__uget_formType(this) = jgetf_HORIZONTAL_FORM(l_formTypeFactory))
    If Not jt_0 Then
        jt_0 = (ScrollSelectionForm__uget_formType(this) = jgetf_TEMP_HORIZONTAL_FORM(l_formTypeFactory))
    EndIf
    If jt_0 Then
        If (l_gameKeyCode = Canvas__sget_RIGHT()) Then
            l_index = (l_index + 1)
        ElseIf (l_gameKeyCode = Canvas__sget_LEFT()) Then
            l_index = (l_index - 1)
        EndIf
    ElseIf (ScrollSelectionForm__uget_formType(this) = jgetf_VERTICAL_CENTER_FORM(l_formTypeFactory)) Then
        If (l_gameKeyCode = Canvas__sget_DOWN()) Then
            l_index = (l_index + 1)
        ElseIf (l_gameKeyCode = Canvas__sget_UP()) Then
            l_index = (l_index - 1)
        EndIf
    ElseIf (ScrollSelectionForm__uget_formType(this) = jgetf_NULL_FORM_TYPE(l_formTypeFactory)) Then
    Else
        jthrow(Exception__new_1(jgetf_UNK(l_formTypeFactory)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_max = (jm_size_0(this) - 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_index < 0) Then
        jm_setSelectedIndex_1__hI(this, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (l_index > l_max) Then
        jm_setSelectedIndex_1__hI(this, l_max)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_setSelectedIndex_1__hI(this, l_index)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return ($FFFFFFFF)
    Return 0
    Return 0
End Function
Function ScrollSelectionForm__m_isInForm_1__pO%(this%, p_point%)
    Local l_point%
    l_point = p_point
    If (jm_isInside_6__hUUIIII(ScrollSelectionForm__uget_rectangleCollisionUtil(this), ScrollSelectionForm__uget_x(this), (ScrollSelectionForm__uget_y(this) - ScrollSelectionForm__uget_halfBorder(this)), (jm_getMaxX_0(ScrollSelectionForm__uget_rectangle(this)) + ScrollSelectionForm__uget_border(this)), (jm_getMaxY_0(ScrollSelectionForm__uget_rectangle(this)) + ScrollSelectionForm__uget_border(this)), jm_getX_0(l_point), jm_getY_0(l_point)) <> 0) Then
        jm_putF_3__hSOS(ScrollSelectionForm__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jm_toString_1__hO__xGPoint(StringUtil__s_getInstance_0(), l_point)), ScrollSelectionForm__sget_INSIDE_FORM())), this, ScrollSelectionForm__sget_IS_IN_FORM())
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function ScrollSelectionForm__m_paintItem_5__pOIOII%(this%, p_graphics%, p_index%, p_item%, p_x%, p_y%)
    Local l_graphics%, l_index%, l_item%, l_x%, l_y%, l_width%, l_height%, l_adjustedBorder%
    l_graphics = p_graphics
    l_index = p_index
    l_item = p_item
    l_x = p_x
    l_y = p_y
    jm_paintXY_3__hOII__xGraphics_int_int(l_item, l_graphics, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_width = jm_getMinimumWidth_0(l_item)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_height = jm_getMinimumHeight_0(l_item)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setColor_1__hI(l_graphics, jm_intValue_0(jm_getButtonBasicColor_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_adjustedBorder = 3
    jm_drawRect_4__hIIII(l_graphics, ((l_x - ScrollSelectionForm__uget_halfBorder(this)) - l_adjustedBorder), ((l_y - ScrollSelectionForm__uget_halfBorder(this)) - l_adjustedBorder), ((l_width + ScrollSelectionForm__uget_border(this)) + ScrollSelectionForm__uget_adjustedExtraBorder(this)), ((l_height + ScrollSelectionForm__uget_border(this)) + ScrollSelectionForm__uget_adjustedExtraBorder(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_paint_5__hOIOII__xGraphics_int_ABCustomItem_int_int(ScrollSelectionForm__uget_scrollSelectionFormFormTypeItemIndexPaintable(this), l_graphics, l_index, l_item, l_x, l_y)
    Return 0
    Return 0
End Function
Function ScrollSelectionForm__m_paintUnselectedItem_5__pOIOII%(this%, p_graphics%, p_index%, p_item%, p_x%, p_y%)
    Local l_graphics%, l_index%, l_item%, l_x%, l_y%
    l_graphics = p_graphics
    l_index = p_index
    l_item = p_item
    l_x = p_x
    l_y = p_y
    jm_setColor_1__hI(l_graphics, jm_intValue_0(jm_getButtonBasicColor_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paintUnselected_3__hOII__xGraphics_int_int(l_item, l_graphics, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_paint_5__hOIOII__xGraphics_int_ABCustomItem_int_int(ScrollSelectionForm__uget_scrollSelectionFormFormTypeItemIndexPaintable(this), l_graphics, l_index, l_item, l_x, l_y)
    Return 0
    Return 0
End Function
Function ScrollSelectionForm__m_getDiffX_1__pO%(this%, p_item%)
    Local l_item%
    l_item = p_item
    Return 0
    Return 0
    Return 0
End Function
Function ScrollSelectionForm__m_getDx_0%(this%)
    Return ScrollSelectionForm__uget_x(this)
    Return 0
    Return 0
End Function
Function ScrollSelectionForm__m_getDy_0%(this%)
    Return ScrollSelectionForm__uget_y(this)
    Return 0
    Return 0
End Function
Function ScrollSelectionForm__m_setButtonBasicColor_1__pO%(this%, p_buttonBasicColor%)
    Local l_buttonBasicColor%
    l_buttonBasicColor = p_buttonBasicColor
    ScrollSelectionForm__uset_buttonBasicColor(this, l_buttonBasicColor)
    Return 0
    Return 0
End Function
Function ScrollSelectionForm__m_getButtonBasicColor_0%(this%)
    Return ScrollSelectionForm__uget_buttonBasicColor(this)
    Return 0
    Return 0
End Function
; jstr jls_5ade054278b2ec6c "getSelectedIndexForPoint"
; jstr jls_aa3e93f51c3c73f0 "isInForm"
; jstr jls_b2cbc116bab35b7a " inside form"

