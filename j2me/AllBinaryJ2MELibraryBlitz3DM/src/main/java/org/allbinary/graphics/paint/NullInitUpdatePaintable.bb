; jpackage org.allbinary.graphics.paint
; jclass NullInitUpdatePaintable extends InitUpdatePaintable
Global NullInitUpdatePaintable__sinit% = 0
Global NullInitUpdatePaintable__sv_SINGLETON% = 0
Function NullInitUpdatePaintable__sget_SINGLETON%()
    NullInitUpdatePaintable__clinit()
    Return NullInitUpdatePaintable__sv_SINGLETON
    Return 0
End Function
Function NullInitUpdatePaintable__sset_SINGLETON%(v%)
    NullInitUpdatePaintable__clinit()
    NullInitUpdatePaintable__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function NullInitUpdatePaintable__clinit%()
    If (NullInitUpdatePaintable__sinit <> 0) Then
        Return 0
    EndIf
    NullInitUpdatePaintable__sinit = 1
    InitUpdatePaintable__clinit()
    NullInitUpdatePaintable__sv_SINGLETON = NullInitUpdatePaintable__new_0()
    Return 0
    Return 0
End Function
Function NullInitUpdatePaintable__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullInitUpdatePaintable__init_0%(this%)
    InitUpdatePaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NullInitUpdatePaintable__initFields(this)
    Return 0
    Return 0
End Function
Function NullInitUpdatePaintable__new_0%()
    Local this%
    NullInitUpdatePaintable__clinit()
    this = jnew(jcid_NullInitUpdatePaintable, jsize_NullInitUpdatePaintable)
    NullInitUpdatePaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullInitUpdatePaintable__s_getInstance_0%()
    NullInitUpdatePaintable__clinit()
    Return NullInitUpdatePaintable__sget_SINGLETON()
    Return 0
    Return 0
End Function

