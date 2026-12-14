; jpackage org.allbinary.game.paint
; jclass AboutPaintable extends Paintable implements UpdateMyFontInterface
; jfield AboutPaintable displayInfoSingleton ABOUT info developers paintableArray myFontProcessor charHeight aboutBeginWidth infoBeginWidth developersBeginWidth anchor
Global AboutPaintable__sinit% = 0
Function AboutPaintable__clinit%()
    If (AboutPaintable__sinit <> 0) Then
        Return 0
    EndIf
    AboutPaintable__sinit = 1
    Paintable__clinit()
    Return 0
    Return 0
End Function
Function AboutPaintable__initFields%(this%)
    Local jt_0%, jt_1%
    AboutPaintable__uset_displayInfoSingleton(this, DisplayInfoSingleton__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AboutPaintable__uset_ABOUT(this, jgetf_ABOUT(CanvasStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = this
    jt_0 = jr_newArray(1)
    jr_aput(jt_0, 0, this)
    AboutPaintable__uset_paintableArray(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AboutPaintable__uset_myFontProcessor(this, UpdateMyFontProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AboutPaintable__uset_anchor(this, Anchor__sget_TOP_LEFT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AboutPaintable__s_getInstance_2__pAA%(p_info%, p_developers%)
    Local l_info%, l_developers%
    AboutPaintable__clinit()
    l_info = p_info
    l_developers = p_developers
    Return AboutPaintable__new_2(l_info, l_developers)
    Return 0
    Return 0
End Function
Function AboutPaintable__init_2%(this%, p_info%, p_developers%)
    Local l_info%, l_developers%
    l_info = p_info
    l_developers = p_developers
    Paintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AboutPaintable__initFields(this)
    AboutPaintable__uset_info(this, l_info)
    AboutPaintable__uset_infoBeginWidth(this, jr_newArray(jr_alen(AboutPaintable__uget_info(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AboutPaintable__uset_developers(this, l_developers)
    AboutPaintable__uset_developersBeginWidth(this, jr_newArray(jr_alen(AboutPaintable__uget_developers(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AboutPaintable__new_2%(p_info%, p_developers%)
    Local this%
    AboutPaintable__clinit()
    this = jnew(jcid_AboutPaintable, jsize_AboutPaintable)
    AboutPaintable__init_2(this, p_info, p_developers)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AboutPaintable__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_font%, l_infoSize%, l_index%, jfirst_N70383%, l_size%, jfirst_N70593%
    l_graphics = p_graphics
    l_font = jm_getFont_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AboutPaintable__uset_charHeight(this, jm_getHeight_0(l_font))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AboutPaintable__uset_aboutBeginWidth(this, (jishr(jm_stringWidth_1__hS(l_font, AboutPaintable__uget_ABOUT(this)), 1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_infoSize = jr_alen(AboutPaintable__uget_info(this))
    l_index = 0
    jfirst_N70383 = 1
    Repeat
        If (Not jfirst_N70383) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70383 = 0
        If (Not (l_index < l_infoSize)) Then
            Exit
        EndIf
        jr_aset(AboutPaintable__uget_infoBeginWidth(this), l_index, (jishr(jm_stringWidth_1__hS(l_font, jr_aget(AboutPaintable__uget_info(this), l_index)), 1)))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(AboutPaintable__uget_developers(this))
    l_index = 0
    jfirst_N70593 = 1
    Repeat
        If (Not jfirst_N70593) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70593 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jr_aset(AboutPaintable__uget_developersBeginWidth(this), l_index, (jishr(jm_stringWidth_1__hS(l_font, jr_aget(AboutPaintable__uget_developers(this), l_index)), 1)))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    AboutPaintable__uset_myFontProcessor(this, MyFontProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AboutPaintable__m_getPaintableArrayInstance_0%(this%)
    Return AboutPaintable__uget_paintableArray(this)
    Return 0
    Return 0
End Function
Function AboutPaintable__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_halfWidth%, l_infoSize%, l_index%, jfirst_N71124%, l_size%, jfirst_N71377%
    l_graphics = p_graphics
    jm_process_1__hO__xGraphics(AboutPaintable__uget_myFontProcessor(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_halfWidth = jm_getLastHalfWidth_0(AboutPaintable__uget_displayInfoSingleton(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawString_4__hSIII(l_graphics, AboutPaintable__uget_ABOUT(this), (l_halfWidth - AboutPaintable__uget_aboutBeginWidth(this)), (2 * AboutPaintable__uget_charHeight(this)), AboutPaintable__uget_anchor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_infoSize = jr_alen(AboutPaintable__uget_info(this))
    l_index = 0
    jfirst_N71124 = 1
    Repeat
        If (Not jfirst_N71124) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71124 = 0
        If (Not (l_index < l_infoSize)) Then
            Exit
        EndIf
        jm_drawString_4__hSIII(l_graphics, jr_aget(AboutPaintable__uget_info(this), l_index), (l_halfWidth - jr_aget(AboutPaintable__uget_infoBeginWidth(this), l_index)), (((4 + l_index)) * AboutPaintable__uget_charHeight(this)), AboutPaintable__uget_anchor(this))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(AboutPaintable__uget_developers(this))
    l_index = 0
    jfirst_N71377 = 1
    Repeat
        If (Not jfirst_N71377) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71377 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jm_drawString_4__hSIII(l_graphics, jr_aget(AboutPaintable__uget_developers(this), l_index), (l_halfWidth - jr_aget(AboutPaintable__uget_developersBeginWidth(this), l_index)), ((((5 + l_infoSize) + l_index)) * AboutPaintable__uget_charHeight(this)), AboutPaintable__uget_anchor(this))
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

