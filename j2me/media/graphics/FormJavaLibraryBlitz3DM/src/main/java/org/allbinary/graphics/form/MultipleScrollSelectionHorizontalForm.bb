; jpackage org.allbinary.graphics.form
; jclass MultipleScrollSelectionHorizontalForm extends ScrollSelectionForm implements UpdateMyFontInterface
; jfield MultipleScrollSelectionHorizontalForm rectPaintable multipleScrollSelectionHorizontalFormTypeItemIndexPaintable backgroundColor myFontProcessor logged fontHeight
Global MultipleScrollSelectionHorizontalForm__sinit% = 0
Function MultipleScrollSelectionHorizontalForm__clinit%()
    If (MultipleScrollSelectionHorizontalForm__sinit <> 0) Then
        Return 0
    EndIf
    MultipleScrollSelectionHorizontalForm__sinit = 1
    ScrollSelectionForm__clinit()
    Return 0
    Return 0
End Function
Function MultipleScrollSelectionHorizontalForm__initFields%(this%)
    MultipleScrollSelectionHorizontalForm__uset_rectPaintable(this, NullPaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultipleScrollSelectionHorizontalForm__uset_multipleScrollSelectionHorizontalFormTypeItemIndexPaintable(this, ItemIndexPaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultipleScrollSelectionHorizontalForm__uset_backgroundColor(this, jm_intValue_0(jgetf_TRANSPARENT_GREY(BasicColorFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultipleScrollSelectionHorizontalForm__uset_myFontProcessor(this, UpdateMyFontProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultipleScrollSelectionHorizontalForm__uset_logged(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultipleScrollSelectionHorizontalForm__uset_fontHeight(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MultipleScrollSelectionHorizontalForm__s_createForm_7__pSAOOIOO%(p_title%, p_items%, p_rectangle%, p_formType%, p_border%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local l_title%, l_items%, l_rectangle%, l_formType%, l_border%, l_backgroundBasicColor%
    Local l_foregroundBasicColor%, l_scrollSelectionForm%
    MultipleScrollSelectionHorizontalForm__clinit()
    l_title = p_title
    l_items = p_items
    l_rectangle = p_rectangle
    l_formType = p_formType
    l_border = p_border
    l_backgroundBasicColor = p_backgroundBasicColor
    l_foregroundBasicColor = p_foregroundBasicColor
    l_scrollSelectionForm = MultipleScrollSelectionHorizontalForm__new_6(l_title, l_items, ItemPaintableFactory__s_getInstance_0(), l_border, l_backgroundBasicColor, l_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_2__hOO__xRectangle_FormType(l_scrollSelectionForm, l_rectangle, l_formType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_scrollSelectionForm
    Return 0
    Return 0
End Function
Function MultipleScrollSelectionHorizontalForm__init_6%(this%, p_title%, p_items%, p_formPaintableFactory%, p_border%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local l_title%, l_items%, l_formPaintableFactory%, l_border%, l_backgroundBasicColor%, l_foregroundBasicColor%
    Local jt_0%
    l_title = p_title
    l_items = p_items
    l_formPaintableFactory = p_formPaintableFactory
    l_border = p_border
    l_backgroundBasicColor = p_backgroundBasicColor
    l_foregroundBasicColor = p_foregroundBasicColor
    ScrollSelectionForm__init_7(this, l_title, l_items, l_formPaintableFactory, l_border, 3, l_backgroundBasicColor, l_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultipleScrollSelectionHorizontalForm__initFields(this)
    jt_0 = (J2MEUtil__s_isJ2ME_0() <> 0)
    If Not jt_0 Then
        jt_0 = (J2MEUtil__s_isHTML_0() <> 0)
    EndIf
    If jt_0 Then
    Else
        MultipleScrollSelectionHorizontalForm__uset_rectPaintable(this, MultipleScrollSelectionFormRectPaintable__new_1(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function MultipleScrollSelectionHorizontalForm__new_6%(p_title%, p_items%, p_formPaintableFactory%, p_border%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local this%
    MultipleScrollSelectionHorizontalForm__clinit()
    this = jnew(jcid_MultipleScrollSelectionHorizontalForm, jsize_MultipleScrollSelectionHorizontalForm)
    MultipleScrollSelectionHorizontalForm__init_6(this, p_title, p_items, p_formPaintableFactory, p_border, p_backgroundBasicColor, p_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MultipleScrollSelectionHorizontalForm__m_fillRect_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_setColor_1__hI(l_graphics, MultipleScrollSelectionHorizontalForm__uget_backgroundColor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fillRect_4__hUUII(l_graphics, MultipleScrollSelectionHorizontalForm__uget_x(this), MultipleScrollSelectionHorizontalForm__uget_y(this), jm_getWidth_0(MultipleScrollSelectionHorizontalForm__uget_rectangle(this)), jm_getHeight_0(MultipleScrollSelectionHorizontalForm__uget_rectangle(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MultipleScrollSelectionHorizontalForm__m_init_2__pOO%(this%, p_rectangle%, p_formType%)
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
    If (l_formType = jgetf_HORIZONTAL_FORM(l_formTypeFactory)) Then
        MultipleScrollSelectionHorizontalForm__uset_multipleScrollSelectionHorizontalFormTypeItemIndexPaintable(this, MultipleScrollSelectionFormHorizontalPaintable__new_1(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (l_formType = jgetf_VERTICAL_CENTER_FORM(l_formTypeFactory)) Then
        MultipleScrollSelectionHorizontalForm__uset_multipleScrollSelectionHorizontalFormTypeItemIndexPaintable(this, MultipleScrollSelectionFormVerticalPaintable__new_1(this))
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
Function MultipleScrollSelectionHorizontalForm__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_font%
    l_graphics = p_graphics
    l_font = jm_getFont_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultipleScrollSelectionHorizontalForm__uset_fontHeight(this, jm_getHeight_0(l_font))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultipleScrollSelectionHorizontalForm__uset_myFontProcessor(this, MyFontProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MultipleScrollSelectionHorizontalForm__m_paintHorizontal_5__pOIOII%(this%, p_graphics%, p_index%, p_item%, p_dx%, p_dy%)
    Local l_graphics%, l_index%, l_item%, l_dx%, l_dy%, l_dx2%
    l_graphics = p_graphics
    l_index = p_index
    l_item = p_item
    l_dx = p_dx
    l_dy = p_dy
    l_dx2 = (jm_paintItem_5__hOIOII__xGraphics_int_ABCustomItem_int_int(this, l_graphics, l_index, l_item, l_dx, l_dy) + MultipleScrollSelectionHorizontalForm__uget_border(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paint_4__hOIII__xGraphics_int_int_int(MultipleScrollSelectionHorizontalForm__uget_paintable(this), l_graphics, l_index, l_dx, l_dy)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_dx = l_dx2
    Return l_dx
    Return 0
    Return 0
End Function
Function MultipleScrollSelectionHorizontalForm__m_paintVertical_5__pOIOII%(this%, p_graphics%, p_index%, p_item%, p_dx%, p_dy%)
    Local l_graphics%, l_index%, l_item%, l_dx%, l_dy%
    l_graphics = p_graphics
    l_index = p_index
    l_item = p_item
    l_dx = p_dx
    l_dy = p_dy
    jm_paintItem_5__hOIOII__xGraphics_int_ABCustomItem_int_int(this, l_graphics, l_index, l_item, l_dx, l_dy)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paint_4__hOIII__xGraphics_int_int_int(MultipleScrollSelectionHorizontalForm__uget_paintable(this), l_graphics, l_index, l_dx, l_dy)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_dx
    Return 0
    Return 0
End Function
Function MultipleScrollSelectionHorizontalForm__m_getStartIndex_0%(this%)
    Return jm_getSelectedIndex_0(this)
    Return 0
    Return 0
End Function
Function MultipleScrollSelectionHorizontalForm__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_start%, l_size%, l_dx%, l_dy%, l_item%, l_index%, jfirst_N77557%, jt_0%
    Local l_e%
    l_graphics = p_graphics
    Repeat
        jm_process_1__hO__xGraphics(MultipleScrollSelectionHorizontalForm__uget_myFontProcessor(this), l_graphics)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_start = jm_getStartIndex_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jm_size_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_dx = MultipleScrollSelectionHorizontalForm__uget_x(this)
        l_dy = MultipleScrollSelectionHorizontalForm__uget_y(this)
        jm_paint_1__hO__xGraphics(MultipleScrollSelectionHorizontalForm__uget_rectPaintable(this), l_graphics)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_drawString_4__hUUUI(l_graphics, jm_getTitle_0(this), MultipleScrollSelectionHorizontalForm__uget_x(this), (MultipleScrollSelectionHorizontalForm__uget_y(this) - MultipleScrollSelectionHorizontalForm__uget_fontHeight(this)), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_item = 0
        l_index = l_start
        jfirst_N77557 = 1
        Repeat
            If (Not jfirst_N77557) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N77557 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_item = jm_get_1__hI(this, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_dx >= jm_getMaxX_0(MultipleScrollSelectionHorizontalForm__uget_rectangle(this))) Then
                If (MultipleScrollSelectionHorizontalForm__uget_logged(this) <> 0) Then
                Else
                    MultipleScrollSelectionHorizontalForm__uset_logged(this, 1)
                    PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_96ab0df39ce02142)), jm_getMaxX_0(MultipleScrollSelectionHorizontalForm__uget_rectangle(this)))), this, jgetf_PAINT(MultipleScrollSelectionHorizontalForm__uget_canvasStrings(this)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            EndIf
            l_dx = jm_paint_5__hOIOII__xGraphics_int_ABCustomItem_int_int(MultipleScrollSelectionHorizontalForm__uget_multipleScrollSelectionHorizontalFormTypeItemIndexPaintable(this), l_graphics, l_index, l_item, l_dx, l_dy)
            If (jexc <> 0) Then
                Exit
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
        PreLogUtil__s_put_3__hSOS(jgetf_EXCEPTION(MultipleScrollSelectionHorizontalForm__uget_commonStrings(this)), this, jgetf_PAINT(MultipleScrollSelectionHorizontalForm__uget_canvasStrings(this)))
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
; jstr jls_96ab0df39ce02142 "painting beyond maxx: "

