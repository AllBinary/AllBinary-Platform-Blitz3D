; jpackage org.allbinary.graphics.form
; jclass PaintableForm extends ABCustomForm
; jfield PaintableForm canvasStrings rectangle x y formType
Global PaintableForm__sinit% = 0
Global PaintableForm__sv_NULL_PAINTABLE_FORM% = 0
Function PaintableForm__sget_NULL_PAINTABLE_FORM%()
    PaintableForm__clinit()
    Return PaintableForm__sv_NULL_PAINTABLE_FORM
    Return 0
End Function
Function PaintableForm__sset_NULL_PAINTABLE_FORM%(v%)
    PaintableForm__clinit()
    PaintableForm__sv_NULL_PAINTABLE_FORM = v
    Return v
    Return 0
End Function
Function PaintableForm__clinit%()
    If (PaintableForm__sinit <> 0) Then
        Return 0
    EndIf
    PaintableForm__sinit = 1
    ABCustomForm__clinit()
    PaintableForm__sv_NULL_PAINTABLE_FORM = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function PaintableForm__initFields%(this%)
    PaintableForm__uset_canvasStrings(this, CanvasStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaintableForm__uset_rectangle(this, RectangleFactory__sget_SINGLETON())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaintableForm__uset_formType(this, jgetf_NULL_FORM_TYPE(FormTypeFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaintableForm__s_getNullPaintableForm_0%()
    PaintableForm__clinit()
    If (PaintableForm__sget_NULL_PAINTABLE_FORM() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        PaintableForm__sset_NULL_PAINTABLE_FORM(PaintableForm__new_4(jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), jr_newArray(0), jgetf_BLACK(BasicColorFactory__s_getInstance_0()), jgetf_WHITE(BasicColorFactory__s_getInstance_0())))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return PaintableForm__sget_NULL_PAINTABLE_FORM()
    Return 0
    Return 0
End Function
Function PaintableForm__init_4%(this%, p_title%, p_items%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local l_title%, l_items%, l_backgroundBasicColor%, l_foregroundBasicColor%
    l_title = p_title
    l_items = p_items
    l_backgroundBasicColor = p_backgroundBasicColor
    l_foregroundBasicColor = p_foregroundBasicColor
    ABCustomForm__init_4(this, l_title, l_items, l_backgroundBasicColor, l_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaintableForm__initFields(this)
    jm_setSelectedIndex_1__hI(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaintableForm__new_4%(p_title%, p_items%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local this%
    PaintableForm__clinit()
    this = jnew(jcid_PaintableForm, jsize_PaintableForm)
    PaintableForm__init_4(this, p_title, p_items, p_backgroundBasicColor, p_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PaintableForm__m_init_2__pOO%(this%, p_rectangle%, p_formType%)
    Local l_rectangle%, l_formType%, l_point%
    l_rectangle = p_rectangle
    l_formType = p_formType
    PaintableForm__uset_rectangle(this, l_rectangle)
    l_point = jm_getPoint_0(PaintableForm__uget_rectangle(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaintableForm__uset_x(this, jm_getX_0(l_point))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaintableForm__uset_y(this, jm_getY_0(l_point))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaintableForm__uset_formType(this, l_formType)
    Return 0
    Return 0
End Function
Function PaintableForm__m_getWidth_0%(this%)
    Return jm_getWidth_0(PaintableForm__uget_rectangle(this))
    Return 0
    Return 0
End Function

