; jpackage org.allbinary.graphics.displayable.screen
; jclass FullScreenPaintableFactory extends Object
; jfield FullScreenPaintableFactory paintable
Global FullScreenPaintableFactory__sinit% = 0
Global FullScreenPaintableFactory__sv_instance% = 0
Function FullScreenPaintableFactory__sget_instance%()
    FullScreenPaintableFactory__clinit()
    Return FullScreenPaintableFactory__sv_instance
    Return 0
End Function
Function FullScreenPaintableFactory__sset_instance%(v%)
    FullScreenPaintableFactory__clinit()
    FullScreenPaintableFactory__sv_instance = v
    Return v
    Return 0
End Function
Function FullScreenPaintableFactory__clinit%()
    If (FullScreenPaintableFactory__sinit <> 0) Then
        Return 0
    EndIf
    FullScreenPaintableFactory__sinit = 1
    Object__clinit()
    FullScreenPaintableFactory__sv_instance = FullScreenPaintableFactory__new_0()
    Return 0
    Return 0
End Function
Function FullScreenPaintableFactory__initFields%(this%)
    FullScreenPaintableFactory__uset_paintable(this, FullScreenPaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FullScreenPaintableFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return FullScreenPaintableFactory__initFields(this)
    Return 0
End Function
Function FullScreenPaintableFactory__new_0%()
    Local this%
    FullScreenPaintableFactory__clinit()
    this = jnew(jcid_FullScreenPaintableFactory, jsize_FullScreenPaintableFactory)
    FullScreenPaintableFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FullScreenPaintableFactory__s_getInstance_0%()
    FullScreenPaintableFactory__clinit()
    Return FullScreenPaintableFactory__sget_instance()
    Return 0
    Return 0
End Function

