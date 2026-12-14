; jpackage org.allbinary.game.paint
; jclass OwnershipPaintable extends Paintable implements UpdateMyFontInterface
; jfield OwnershipPaintable logUtil displayInfo myFontProcessor COPYRIGHT basicColor color anchor COPYRIGHT_Y beginWidth
Global OwnershipPaintable__sinit% = 0
Function OwnershipPaintable__clinit%()
    If (OwnershipPaintable__sinit <> 0) Then
        Return 0
    EndIf
    OwnershipPaintable__sinit = 1
    Paintable__clinit()
    Return 0
    Return 0
End Function
Function OwnershipPaintable__initFields%(this%)
    OwnershipPaintable__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OwnershipPaintable__uset_displayInfo(this, DisplayInfoSingleton__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OwnershipPaintable__uset_myFontProcessor(this, UpdateMyFontProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OwnershipPaintable__uset_COPYRIGHT(this, jr_str(jls_669b50ffad650c11))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OwnershipPaintable__uset_basicColor(this, jgetf_WHITE(BasicColorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OwnershipPaintable__uset_color(this, jm_intValue_0(OwnershipPaintable__uget_basicColor(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OwnershipPaintable__uset_anchor(this, Anchor__sget_TOP_LEFT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OwnershipPaintable__s_getInstance_0%()
    OwnershipPaintable__clinit()
    Return OwnershipPaintable__new_0()
    Return 0
    Return 0
End Function
Function OwnershipPaintable__init_0%(this%)
    Paintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OwnershipPaintable__initFields(this)
    Return 0
    Return 0
End Function
Function OwnershipPaintable__new_0%()
    Local this%
    OwnershipPaintable__clinit()
    this = jnew(jcid_OwnershipPaintable, jsize_OwnershipPaintable)
    OwnershipPaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OwnershipPaintable__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_font%
    l_graphics = p_graphics
    l_font = jm_getFont_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OwnershipPaintable__uset_COPYRIGHT_Y(this, (2 * jm_getHeight_0(l_font)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OwnershipPaintable__uset_beginWidth(this, (jishr(jm_stringWidth_1__hS(l_font, OwnershipPaintable__uget_COPYRIGHT(this)), 1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OwnershipPaintable__uset_myFontProcessor(this, MyFontProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OwnershipPaintable__m_setBasicColorP_1__pO%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    OwnershipPaintable__uset_basicColor(this, l_basicColor)
    OwnershipPaintable__uset_color(this, jm_intValue_0(l_basicColor))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OwnershipPaintable__m_getBasicColorP_0%(this%)
    Return OwnershipPaintable__uget_basicColor(this)
    Return 0
    Return 0
End Function
Function OwnershipPaintable__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_halfWidth%, l_height%
    l_graphics = p_graphics
    jm_process_1__hO__xGraphics(OwnershipPaintable__uget_myFontProcessor(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setColor_1__hI(l_graphics, OwnershipPaintable__uget_color(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_halfWidth = jm_getLastHalfWidth_0(OwnershipPaintable__uget_displayInfo(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_height = jm_getLastHeight_0(OwnershipPaintable__uget_displayInfo(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawString_4__hSIII(l_graphics, OwnershipPaintable__uget_COPYRIGHT(this), (l_halfWidth - OwnershipPaintable__uget_beginWidth(this)), (l_height - OwnershipPaintable__uget_COPYRIGHT_Y(this)), OwnershipPaintable__uget_anchor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_669b50ffad650c11 "AllBinary Copyright (c) 2011"

