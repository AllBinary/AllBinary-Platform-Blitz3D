; jpackage org.allbinary.graphics.form
; jclass ScrollCurrentSelectionForm extends ScrollSelectionForm implements UpdateMyFontInterface
; jfield ScrollCurrentSelectionForm moveForSmallScreen updateMyFontProcessor myFontProcessor processor preItemIndexDx dx dy maxWidth
Global ScrollCurrentSelectionForm__sinit% = 0
Function ScrollCurrentSelectionForm__clinit%()
    If (ScrollCurrentSelectionForm__sinit <> 0) Then
        Return 0
    EndIf
    ScrollCurrentSelectionForm__sinit = 1
    ScrollSelectionForm__clinit()
    Return 0
    Return 0
End Function
Function ScrollCurrentSelectionForm__initFields%(this%)
    ScrollCurrentSelectionForm__uset_updateMyFontProcessor(this, UpdateMyFontProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScrollCurrentSelectionForm__uset_myFontProcessor(this, ScrollCurrentSelectionForm__uget_updateMyFontProcessor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScrollCurrentSelectionForm__uset_processor(this, Processor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScrollCurrentSelectionForm__uset_preItemIndexDx(this, ItemIndexDx__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScrollCurrentSelectionForm__uset_maxWidth(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ScrollCurrentSelectionForm__init_8%(this%, p_title%, p_items%, p_formPaintableFactory%, p_border%, p_adjustedExtraBorder%, p_moveForSmallScreen%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local l_title%, l_items%, l_formPaintableFactory%, l_border%, l_adjustedExtraBorder%, l_moveForSmallScreen%
    Local l_backgroundBasicColor%, l_foregroundBasicColor%
    l_title = p_title
    l_items = p_items
    l_formPaintableFactory = p_formPaintableFactory
    l_border = p_border
    l_adjustedExtraBorder = p_adjustedExtraBorder
    l_moveForSmallScreen = p_moveForSmallScreen
    l_backgroundBasicColor = p_backgroundBasicColor
    l_foregroundBasicColor = p_foregroundBasicColor
    ScrollSelectionForm__init_7(this, l_title, l_items, l_formPaintableFactory, l_border, l_adjustedExtraBorder, l_backgroundBasicColor, l_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScrollCurrentSelectionForm__initFields(this)
    ScrollCurrentSelectionForm__uset_moveForSmallScreen(this, l_moveForSmallScreen)
    Return 0
    Return 0
End Function
Function ScrollCurrentSelectionForm__new_8%(p_title%, p_items%, p_formPaintableFactory%, p_border%, p_adjustedExtraBorder%, p_moveForSmallScreen%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local this%
    ScrollCurrentSelectionForm__clinit()
    this = jnew(jcid_ScrollCurrentSelectionForm, jsize_ScrollCurrentSelectionForm)
    ScrollCurrentSelectionForm__init_8(this, p_title, p_items, p_formPaintableFactory, p_border, p_adjustedExtraBorder, p_moveForSmallScreen, p_backgroundBasicColor, p_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ScrollCurrentSelectionForm__m_init_2__pOO%(this%, p_rectangle%, p_formType%)
    Local l_rectangle%, l_formType%, l_formTypeFactory%
    l_rectangle = p_rectangle
    l_formType = p_formType
    ScrollSelectionForm__m_init_2__hOO__xRectangle_FormType(this, l_rectangle, l_formType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_formTypeFactory = FormTypeFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_formType = jgetf_TEMP_HORIZONTAL_FORM(l_formTypeFactory)) Then
        ScrollCurrentSelectionForm__uset_processor(this, TempHorizontalFormProcessor__new_1(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        ScrollCurrentSelectionForm__uset_preItemIndexDx(this, TempHorizontalItemIndexDx__new_1(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (l_formType = jgetf_HORIZONTAL_FORM(l_formTypeFactory)) Then
        ScrollCurrentSelectionForm__uset_processor(this, HorizontalFormProcessor__new_1(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        ScrollCurrentSelectionForm__uset_preItemIndexDx(this, HorizontalItemIndexDx__new_1(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (l_formType = jgetf_VERTICAL_CENTER_FORM(l_formTypeFactory)) Then
        ScrollCurrentSelectionForm__uset_processor(this, VerticalFormProcessor__new_1(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        ScrollCurrentSelectionForm__uset_preItemIndexDx(this, VerticalItemIndexDx__new_1(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (l_formType = jgetf_NULL_FORM_TYPE(l_formTypeFactory)) Then
    Else
        jm_putF_3__hSOS(ScrollCurrentSelectionForm__uget_logUtil(this), jgetf_UNK(l_formTypeFactory), this, jgetf_INIT(ScrollCurrentSelectionForm__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    ScrollCurrentSelectionForm__uset_myFontProcessor(this, ScrollCurrentSelectionForm__uget_updateMyFontProcessor(this))
    Return 0
    Return 0
End Function
Function ScrollCurrentSelectionForm__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    ScrollCurrentSelectionForm__uset_myFontProcessor(this, MyFontProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ScrollCurrentSelectionForm__m_processTempHorizontalForm_0%(this%)
    ScrollCurrentSelectionForm__uset_dx(this, ((ScrollCurrentSelectionForm__uget_x(this) - 30) + (jishr(jm_getWidth_0(ScrollCurrentSelectionForm__uget_rectangle(this)), 1))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScrollCurrentSelectionForm__uset_dy(this, ScrollCurrentSelectionForm__uget_y(this))
    Return 0
    Return 0
End Function
Function ScrollCurrentSelectionForm__m_processHorizontalForm_0%(this%)
    Local l_size%, l_totalWidth%, l_item%, l_index%, jfirst_N75104%, l_maxTitleHeight%
    l_size = jm_size_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_totalWidth = 0
    l_item = 0
    l_index = 0
    jfirst_N75104 = 1
    Repeat
        If (Not jfirst_N75104) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N75104 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_item = jm_get_1__hI(this, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_totalWidth = (l_totalWidth + (jm_getMinimumWidth_0(l_item) + ScrollCurrentSelectionForm__uget_border(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScrollCurrentSelectionForm__uset_dx(this, ((ScrollCurrentSelectionForm__uget_x(this) + (jishr(jm_getWidth_0(ScrollCurrentSelectionForm__uget_rectangle(this)), 1))) - (jishr(l_totalWidth, 1))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScrollCurrentSelectionForm__uset_dy(this, (ScrollCurrentSelectionForm__uget_y(this) + (jishr(jm_getHeight_0(ScrollCurrentSelectionForm__uget_rectangle(this)), 1))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (ScrollCurrentSelectionForm__uget_moveForSmallScreen(this) <> 0) Then
        l_maxTitleHeight = 175
        If (ScrollCurrentSelectionForm__uget_dy(this) < l_maxTitleHeight) Then
            ScrollCurrentSelectionForm__uset_dy(this, l_maxTitleHeight)
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ScrollCurrentSelectionForm__m_processVerticalForm_0%(this%)
    Local l_totalHeight%, l_size%, l_item2%, l_index%, jfirst_N75661%, l_maxTitleHeight%
    l_totalHeight = 0
    l_size = jm_size_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_item2 = 0
    l_index = 0
    jfirst_N75661 = 1
    Repeat
        If (Not jfirst_N75661) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N75661 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_item2 = jm_get_1__hI(this, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (ScrollCurrentSelectionForm__uget_maxWidth(this) < jm_getMinimumWidth_0(l_item2)) Then
            ScrollCurrentSelectionForm__uset_maxWidth(this, jm_getMinimumWidth_0(l_item2))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_totalHeight = (l_totalHeight + (jm_getMinimumHeight_0(l_item2) + ScrollCurrentSelectionForm__uget_border(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScrollCurrentSelectionForm__uset_dx(this, (jidiv(((jm_getWidth_0(ScrollCurrentSelectionForm__uget_rectangle(this)) - ScrollCurrentSelectionForm__uget_maxWidth(this))), 2)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_size_0(this) > 0) Then
        ScrollCurrentSelectionForm__uset_dy(this, (ScrollCurrentSelectionForm__uget_y(this) + (jidiv(((jm_getHeight_0(ScrollCurrentSelectionForm__uget_rectangle(this)) - l_totalHeight)), 2))))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (ScrollCurrentSelectionForm__uget_moveForSmallScreen(this) <> 0) Then
            l_maxTitleHeight = 175
            If (ScrollCurrentSelectionForm__uget_dy(this) < l_maxTitleHeight) Then
                ScrollCurrentSelectionForm__uset_dy(this, l_maxTitleHeight)
            EndIf
        EndIf
    Else
        ScrollCurrentSelectionForm__uset_dy(this, ScrollCurrentSelectionForm__uget_y(this))
    EndIf
    Return 0
    Return 0
End Function
Function ScrollCurrentSelectionForm__m_getXTempHorizontalForm_4__pIOII%(this%, p_index%, p_item%, p_dx%, p_dy%)
    Local l_index%, l_item%, l_dx%, l_dy%
    l_index = p_index
    l_item = p_item
    l_dx = p_dx
    l_dy = p_dy
    Return jm_getDiffX_1__hO__xABCustomItem(this, l_item)
    Return 0
    Return 0
End Function
Function ScrollCurrentSelectionForm__m_getXHorizontalForm_4__pIOII%(this%, p_index%, p_item%, p_dx%, p_dy%)
    Local l_index%, l_item%, l_dx%, l_dy%
    l_index = p_index
    l_item = p_item
    l_dx = p_dx
    l_dy = p_dy
    Return 0
    Return 0
    Return 0
End Function
Function ScrollCurrentSelectionForm__m_getXVerticalForm_4__pIOII%(this%, p_index%, p_item%, p_dx%, p_dy%)
    Local l_index%, l_item%, l_dx%, l_dy%
    l_index = p_index
    l_item = p_item
    l_dx = p_dx
    l_dy = p_dy
    Return (jm_getDiffX_1__hO__xABCustomItem(this, l_item) + ScrollCurrentSelectionForm__uget_halfBorder(this))
    Return 0
    Return 0
End Function
Function ScrollCurrentSelectionForm__m_getDiffX_1__pO%(this%, p_item%)
    Local l_item%
    l_item = p_item
    Return (jishr(((ScrollCurrentSelectionForm__uget_maxWidth(this) - jm_getMinimumWidth_0(l_item))), 1))
    Return 0
    Return 0
End Function
Function ScrollCurrentSelectionForm__m_getDx_0%(this%)
    Return ScrollCurrentSelectionForm__uget_dx(this)
    Return 0
    Return 0
End Function
Function ScrollCurrentSelectionForm__m_getDy_0%(this%)
    Return ScrollCurrentSelectionForm__uget_dy(this)
    Return 0
    Return 0
End Function
Function ScrollCurrentSelectionForm__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_delta%, l_deltaX%, l_deltaY%, l_size%, l_formTypeFactory%, l_item%
    Local l_index%, jfirst_N77117%, l_diffX%, jt_0%, l_e%
    l_graphics = p_graphics
    Repeat
        jm_process_0(ScrollCurrentSelectionForm__uget_processor(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_delta = 0
        l_deltaX = jm_getDx_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_deltaY = jm_getDy_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jm_size_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_formTypeFactory = FormTypeFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_item = 0
        l_index = 0
        jfirst_N77117 = 1
        Repeat
            If (Not jfirst_N77117) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N77117 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_item = jm_get_1__hI(this, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_diffX = jm_getDx_4__hIOII__xint_ABCustomItem_int_int(ScrollCurrentSelectionForm__uget_preItemIndexDx(this), l_index, l_item, ScrollCurrentSelectionForm__uget_dx(this), ScrollCurrentSelectionForm__uget_dy(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_index = jm_getSelectedIndex_0(this)) Then
                l_delta = jm_paintItem_5__hOIOII__xGraphics_int_ABCustomItem_int_int(this, l_graphics, l_index, l_item, (l_deltaX + l_diffX), l_deltaY)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_paint_4__hOIII__xGraphics_int_int_int(ScrollCurrentSelectionForm__uget_paintable(this), l_graphics, l_index, (l_deltaX + l_diffX), l_deltaY)
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                l_delta = jm_paintUnselectedItem_5__hOIOII__xGraphics_int_ABCustomItem_int_int(this, l_graphics, l_index, l_item, (l_deltaX + l_diffX), l_deltaY)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_paint_4__hOIII__xGraphics_int_int_int(ScrollCurrentSelectionForm__uget_paintable(this), l_graphics, l_index, (l_deltaX + l_diffX), l_deltaY)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            If (ScrollCurrentSelectionForm__uget_formType(this) = jgetf_TEMP_HORIZONTAL_FORM(l_formTypeFactory)) Then
            ElseIf (ScrollCurrentSelectionForm__uget_formType(this) = jgetf_HORIZONTAL_FORM(l_formTypeFactory)) Then
                l_deltaX = l_delta
            ElseIf (ScrollCurrentSelectionForm__uget_formType(this) = jgetf_VERTICAL_CENTER_FORM(l_formTypeFactory)) Then
                l_deltaY = l_delta
            Else
                jthrow(Exception__new_1(jgetf_UNK(l_formTypeFactory)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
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
        jm_put_4__hSOSU(ScrollCurrentSelectionForm__uget_logUtil(this), jgetf_EXCEPTION(ScrollCurrentSelectionForm__uget_commonStrings(this)), this, jgetf_PAINT(ScrollCurrentSelectionForm__uget_canvasStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

