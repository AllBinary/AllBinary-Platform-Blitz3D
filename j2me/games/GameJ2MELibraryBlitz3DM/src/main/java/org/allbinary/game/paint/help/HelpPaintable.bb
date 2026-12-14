; jpackage org.allbinary.game.paint.help
; jclass HelpPaintable extends Paintable implements UpdateMyFontInterface
; jfield HelpPaintable displayInfo updateMyFontProcessor myFontProcessor anchor title inputInfo basicColor titleBeginWidth beginWidthArray charHeight
Global HelpPaintable__sinit% = 0
Function HelpPaintable__clinit%()
    If (HelpPaintable__sinit <> 0) Then
        Return 0
    EndIf
    HelpPaintable__sinit = 1
    Paintable__clinit()
    Return 0
    Return 0
End Function
Function HelpPaintable__initFields%(this%)
    HelpPaintable__uset_displayInfo(this, DisplayInfoSingleton__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    HelpPaintable__uset_updateMyFontProcessor(this, UpdateMyFontProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HelpPaintable__uset_myFontProcessor(this, HelpPaintable__uget_updateMyFontProcessor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HelpPaintable__uset_anchor(this, Anchor__sget_TOP_LEFT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    HelpPaintable__uset_inputInfo(this, jm_getArrayInstance_0(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HelpPaintable__uset_beginWidthArray(this, jgetf_NULL_INT_ARRAY(NullUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HelpPaintable__init_3%(this%, p_title%, p_backgroundBasicColor%, p_basicColor%)
    Local l_title%, l_backgroundBasicColor%, l_basicColor%
    l_title = p_title
    l_backgroundBasicColor = p_backgroundBasicColor
    l_basicColor = p_basicColor
    Paintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HelpPaintable__initFields(this)
    HelpPaintable__uset_title(this, l_title)
    HelpPaintable__uset_basicColor(this, l_basicColor)
    Return 0
    Return 0
End Function
Function HelpPaintable__new_3%(p_title%, p_backgroundBasicColor%, p_basicColor%)
    Local this%
    HelpPaintable__clinit()
    this = jnew(jcid_HelpPaintable, jsize_HelpPaintable)
    HelpPaintable__init_3(this, p_title, p_backgroundBasicColor, p_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HelpPaintable__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_font%, l_size%, l_index%, jfirst_N70491%
    l_graphics = p_graphics
    l_font = jm_getFont_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HelpPaintable__uset_titleBeginWidth(this, (jishr(jm_stringWidth_1__hS(l_font, HelpPaintable__uget_title(this)), 1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HelpPaintable__uset_charHeight(this, jm_getHeight_0(l_font))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(HelpPaintable__uget_inputInfo(this))
    l_index = 0
    jfirst_N70491 = 1
    Repeat
        If (Not jfirst_N70491) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70491 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jr_aset(HelpPaintable__uget_beginWidthArray(this), l_index, (jishr(jm_stringWidth_1__hS(l_font, jr_aget(HelpPaintable__uget_inputInfo(this), l_index)), 1)))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    HelpPaintable__uset_myFontProcessor(this, MyFontProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HelpPaintable__m_setInputInfoP_1__pA%(this%, p_inputInfo%)
    Local l_inputInfo%
    l_inputInfo = p_inputInfo
    HelpPaintable__uset_inputInfo(this, l_inputInfo)
    HelpPaintable__uset_beginWidthArray(this, jr_newArray(jr_alen(HelpPaintable__uget_inputInfo(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HelpPaintable__uset_myFontProcessor(this, HelpPaintable__uget_updateMyFontProcessor(this))
    Return 0
    Return 0
End Function
Function HelpPaintable__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_halfWidth%, l_size%, l_index%, jfirst_N71179%
    l_graphics = p_graphics
    jm_process_1__hO__xGraphics(HelpPaintable__uget_myFontProcessor(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_halfWidth = jm_getLastHalfWidth_0(HelpPaintable__uget_displayInfo(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setColor_1__hI(l_graphics, jm_intValue_0(HelpPaintable__uget_basicColor(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawString_4__hSIII(l_graphics, HelpPaintable__uget_title(this), (l_halfWidth - HelpPaintable__uget_titleBeginWidth(this)), HelpPaintable__uget_charHeight(this), HelpPaintable__uget_anchor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(HelpPaintable__uget_inputInfo(this))
    l_index = 0
    jfirst_N71179 = 1
    Repeat
        If (Not jfirst_N71179) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71179 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jm_drawString_4__hSIII(l_graphics, jr_aget(HelpPaintable__uget_inputInfo(this), l_index), (l_halfWidth - jr_aget(HelpPaintable__uget_beginWidthArray(this), l_index)), (((l_index + 3)) * HelpPaintable__uget_charHeight(this)), HelpPaintable__uget_anchor(this))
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

