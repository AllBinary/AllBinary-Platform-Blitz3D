; jpackage org.allbinary.game.layer
; jclass MultiSelectPaintable extends SelectionHudPaintable
; jfield MultiSelectPaintable rootNameList totalCharArray rootNamesString TOTAL backgroundColor totalWidth textLine2Y
Global MultiSelectPaintable__sinit% = 0
Function MultiSelectPaintable__clinit%()
    If (MultiSelectPaintable__sinit <> 0) Then
        Return 0
    EndIf
    MultiSelectPaintable__sinit = 1
    SelectionHudPaintable__clinit()
    Return 0
    Return 0
End Function
Function MultiSelectPaintable__initFields%(this%)
    MultiSelectPaintable__uset_rootNameList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultiSelectPaintable__uset_totalCharArray(this, jgetf_NULL_CHAR_ARRAY(NullUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultiSelectPaintable__uset_rootNamesString(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultiSelectPaintable__uset_TOTAL(this, jr_str(jls_f35c6c3c4f959c75))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultiSelectPaintable__uset_backgroundColor(this, jm_intValue_0(jgetf_GREY(BasicColorFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MultiSelectPaintable__init_0%(this%)
    SelectionHudPaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultiSelectPaintable__initFields(this)
    Return 0
    Return 0
End Function
Function MultiSelectPaintable__new_0%()
    Local this%
    MultiSelectPaintable__clinit()
    this = jnew(jcid_MultiSelectPaintable, jsize_MultiSelectPaintable)
    MultiSelectPaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MultiSelectPaintable__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_font%
    l_graphics = p_graphics
    SelectionHudPaintable__m_updateMeasurement_1__hO__xGraphics(this, l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_font = jm_getFont_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultiSelectPaintable__uset_totalWidth(this, jm_stringWidth_1__hS(l_font, MultiSelectPaintable__uget_TOTAL(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultiSelectPaintable__uset_textLine2Y(this, ((MultiSelectPaintable__uget_y(this) + jm_getHeight_0(l_font))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MultiSelectPaintable__m_update_1__pO%(this%, p_list%)
    Local l_list%, l_size%, l_index%, jfirst_N77819%, l_rtsLayer%, l_COMMA_SEP%, l_stringBuffer%
    Local jfirst_N78176%, l_rootName%
    l_list = p_list
    jm_clear_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultiSelectPaintable__uset_totalCharArray(this, jm_getCharArray_1__hI(jm_getPrimitiveLongUtil_0(this), l_size))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (jm_size_0(l_list) - 1)
    jfirst_N77819 = 1
    Repeat
        If (Not jfirst_N77819) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N77819 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_rtsLayer = jm_get_1__hI(l_list, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hS(MultiSelectPaintable__uget_rootNameList(this), jm_getRootName_0(l_rtsLayer)) = 0) Then
            jm_add_1__hS(MultiSelectPaintable__uget_rootNameList(this), jm_getRootName_0(l_rtsLayer))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_COMMA_SEP = jgetf_COMMA_SEP(CommonSeps__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (jm_size_0(MultiSelectPaintable__uget_rootNameList(this)) - 1)
    jfirst_N78176 = 1
    Repeat
        If (Not jfirst_N78176) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N78176 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_rootName = jm_get_1__hI(MultiSelectPaintable__uget_rootNameList(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_rootName)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_index <> 0) Then
            jm_append_1__hS(l_stringBuffer, l_COMMA_SEP)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultiSelectPaintable__uset_rootNamesString(this, jm_toString_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MultiSelectPaintable__m_clear_0%(this%)
    jm_clear_0(MultiSelectPaintable__uget_rootNameList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MultiSelectPaintable__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_setColor_1__hI(l_graphics, MultiSelectPaintable__uget_backgroundColor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawRect_4__hIUII(l_graphics, jm_getX_0(this), MultiSelectPaintable__uget_y(this), jm_getWidth_0(this), jm_getHeight_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setColor_1__hI(l_graphics, jm_getColor_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawString_4__hSUUI(l_graphics, MultiSelectPaintable__uget_TOTAL(this), MultiSelectPaintable__uget_textX(this), MultiSelectPaintable__uget_y(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawChars_6__hAIIUUI(l_graphics, MultiSelectPaintable__uget_totalCharArray(this), 0, jm_getCurrentTotalDigits_0(jm_getPrimitiveLongUtil_0(this)), (MultiSelectPaintable__uget_textX(this) + MultiSelectPaintable__uget_totalWidth(this)), MultiSelectPaintable__uget_y(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawString_4__hSUII(l_graphics, MultiSelectPaintable__uget_rootNamesString(this), MultiSelectPaintable__uget_textX(this), MultiSelectPaintable__uget_textLine2Y(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_f35c6c3c4f959c75 "Total Selected: "

