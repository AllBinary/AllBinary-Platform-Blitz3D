; jpackage org.allbinary.graphics.paint
; jclass NullPaintable extends Paintable
Global NullPaintable__sinit% = 0
Global NullPaintable__sv_SINGLETON% = 0
Function NullPaintable__sget_SINGLETON%()
    NullPaintable__clinit()
    Return NullPaintable__sv_SINGLETON
    Return 0
End Function
Function NullPaintable__sset_SINGLETON%(v%)
    NullPaintable__clinit()
    NullPaintable__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function NullPaintable__clinit%()
    If (NullPaintable__sinit <> 0) Then
        Return 0
    EndIf
    NullPaintable__sinit = 1
    Paintable__clinit()
    NullPaintable__sv_SINGLETON = NullPaintable__new_0()
    Return 0
    Return 0
End Function
Function NullPaintable__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullPaintable__init_0%(this%)
    Paintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NullPaintable__initFields(this)
    Return 0
    Return 0
End Function
Function NullPaintable__new_0%()
    Local this%
    NullPaintable__clinit()
    this = jnew(jcid_NullPaintable, jsize_NullPaintable)
    NullPaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullPaintable__s_getInstance_0%()
    NullPaintable__clinit()
    Return NullPaintable__sget_SINGLETON()
    Return 0
    Return 0
End Function

