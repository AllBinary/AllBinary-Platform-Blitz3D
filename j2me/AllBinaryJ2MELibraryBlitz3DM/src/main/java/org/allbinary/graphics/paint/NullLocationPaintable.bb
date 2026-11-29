; jpackage org.allbinary.graphics.paint
; jclass NullLocationPaintable extends LocationPaintable
Global NullLocationPaintable__sinit% = 0
Global NullLocationPaintable__sv_instanceC% = 0
Function NullLocationPaintable__sget_instanceC%()
    NullLocationPaintable__clinit()
    Return NullLocationPaintable__sv_instanceC
    Return 0
End Function
Function NullLocationPaintable__sset_instanceC%(v%)
    NullLocationPaintable__clinit()
    NullLocationPaintable__sv_instanceC = v
    Return v
    Return 0
End Function
Function NullLocationPaintable__clinit%()
    If (NullLocationPaintable__sinit <> 0) Then
        Return 0
    EndIf
    NullLocationPaintable__sinit = 1
    LocationPaintable__clinit()
    NullLocationPaintable__sv_instanceC = NullLocationPaintable__new_0()
    Return 0
    Return 0
End Function
Function NullLocationPaintable__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullLocationPaintable__init_0%(this%)
    LocationPaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullLocationPaintable__initFields(this)
    Return 0
End Function
Function NullLocationPaintable__new_0%()
    Local this%
    NullLocationPaintable__clinit()
    this = jnew(jcid_NullLocationPaintable, jsize_NullLocationPaintable)
    NullLocationPaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullLocationPaintable__s_getInstance_0%()
    NullLocationPaintable__clinit()
    Return NullLocationPaintable__sget_instanceC()
    Return 0
    Return 0
End Function

