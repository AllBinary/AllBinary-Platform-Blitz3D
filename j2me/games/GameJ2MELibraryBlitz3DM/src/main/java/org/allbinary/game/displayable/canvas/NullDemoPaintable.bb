; jpackage org.allbinary.game.displayable.canvas
; jclass NullDemoPaintable extends Object implements DemoPaintableInterface
Global NullDemoPaintable__sinit% = 0
Global NullDemoPaintable__sv_NULL_DEMO_PAINTABLE% = 0
Function NullDemoPaintable__sget_NULL_DEMO_PAINTABLE%()
    NullDemoPaintable__clinit()
    Return NullDemoPaintable__sv_NULL_DEMO_PAINTABLE
    Return 0
End Function
Function NullDemoPaintable__sset_NULL_DEMO_PAINTABLE%(v%)
    NullDemoPaintable__clinit()
    NullDemoPaintable__sv_NULL_DEMO_PAINTABLE = v
    Return v
    Return 0
End Function
Function NullDemoPaintable__clinit%()
    If (NullDemoPaintable__sinit <> 0) Then
        Return 0
    EndIf
    NullDemoPaintable__sinit = 1
    Object__clinit()
    NullDemoPaintable__sv_NULL_DEMO_PAINTABLE = NullDemoPaintable__new_0()
    Return 0
    Return 0
End Function
Function NullDemoPaintable__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullDemoPaintable__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullDemoPaintable__initFields(this)
    Return 0
End Function
Function NullDemoPaintable__new_0%()
    Local this%
    NullDemoPaintable__clinit()
    this = jnew(jcid_NullDemoPaintable, jsize_NullDemoPaintable)
    NullDemoPaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullDemoPaintable__m_showGamePaintable_0%(this%)
    Return 0
    Return 0
End Function

