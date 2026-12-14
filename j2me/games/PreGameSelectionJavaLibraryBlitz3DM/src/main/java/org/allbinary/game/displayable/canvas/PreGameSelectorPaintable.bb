; jpackage org.allbinary.game.displayable.canvas
; jclass PreGameSelectorPaintable extends InitUpdatePaintable
; jfield PreGameSelectorPaintable title canvasDrawLineString preGameScrollSelectionForm
Global PreGameSelectorPaintable__sinit% = 0
Function PreGameSelectorPaintable__clinit%()
    If (PreGameSelectorPaintable__sinit <> 0) Then
        Return 0
    EndIf
    PreGameSelectorPaintable__sinit = 1
    InitUpdatePaintable__clinit()
    Return 0
    Return 0
End Function
Function PreGameSelectorPaintable__initFields%(this%)
    Return 0
    Return 0
End Function
Function PreGameSelectorPaintable__init_2%(this%, p_title%, p_preGameScrollSelectionForm%)
    Local l_title%, l_preGameScrollSelectionForm%, l_displayInfo%
    l_title = p_title
    l_preGameScrollSelectionForm = p_preGameScrollSelectionForm
    InitUpdatePaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PreGameSelectorPaintable__initFields(this)
    PreGameSelectorPaintable__uset_title(this, l_title)
    l_displayInfo = DisplayInfoSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    PreGameSelectorPaintable__uset_canvasDrawLineString(this, CanvasDrawLineString__new_2(jm_getLastHalfWidth_0(l_displayInfo), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PreGameSelectorPaintable__uset_preGameScrollSelectionForm(this, l_preGameScrollSelectionForm)
    Return 0
    Return 0
End Function
Function PreGameSelectorPaintable__new_2%(p_title%, p_preGameScrollSelectionForm%)
    Local this%
    PreGameSelectorPaintable__clinit()
    this = jnew(jcid_PreGameSelectorPaintable, jsize_PreGameSelectorPaintable)
    PreGameSelectorPaintable__init_2(this, p_title, p_preGameScrollSelectionForm)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PreGameSelectorPaintable__m_update_0%(this%)
    Local l_displayInfo%
    l_displayInfo = DisplayInfoSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    PreGameSelectorPaintable__uset_canvasDrawLineString(this, CanvasDrawLineString__new_2(jm_getLastHalfWidth_0(l_displayInfo), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PreGameSelectorPaintable__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_setColor_1__hI(l_graphics, jm_intValue_0(jgetf_WHITE(BasicColorFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paint_3__hOSI__xGraphics_String_int(PreGameSelectorPaintable__uget_canvasDrawLineString(this), l_graphics, PreGameSelectorPaintable__uget_title(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paint_1__hO__xGraphics(jm_getPreGameSelectionForm_0(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PreGameSelectorPaintable__m_getPreGameSelectionForm_0%(this%)
    Return PreGameSelectorPaintable__uget_preGameScrollSelectionForm(this)
    Return 0
    Return 0
End Function

