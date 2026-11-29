; jpackage org.allbinary.game.layer
; jclass SWTBlackPaintable extends Paintable
; jfield SWTBlackPaintable basicSetColorUtil BLACK
Global SWTBlackPaintable__sinit% = 0
Function SWTBlackPaintable__clinit%()
    If (SWTBlackPaintable__sinit <> 0) Then
        Return 0
    EndIf
    SWTBlackPaintable__sinit = 1
    Paintable__clinit()
    Return 0
    Return 0
End Function
Function SWTBlackPaintable__initFields%(this%)
    SWTBlackPaintable__uset_basicSetColorUtil(this, BasicColorSetUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    SWTBlackPaintable__uset_BLACK(this, jgetf_BLACK(BasicColorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SWTBlackPaintable__init_0%(this%)
    Paintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return SWTBlackPaintable__initFields(this)
    Return 0
End Function
Function SWTBlackPaintable__new_0%()
    Local this%
    SWTBlackPaintable__clinit()
    this = jnew(jcid_SWTBlackPaintable, jsize_SWTBlackPaintable)
    SWTBlackPaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SWTBlackPaintable__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_setBasicColorP_2__hOO(SWTBlackPaintable__uget_basicSetColorUtil(this), l_graphics, SWTBlackPaintable__uget_BLACK(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

