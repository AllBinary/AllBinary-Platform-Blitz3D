; jpackage org.allbinary.graphics.displayable.screen
; jclass AboutPaintableFactory extends Object
; jfield AboutPaintableFactory paintableArray
Global AboutPaintableFactory__sinit% = 0
Global AboutPaintableFactory__sv_instance% = 0
Function AboutPaintableFactory__sget_instance%()
    AboutPaintableFactory__clinit()
    Return AboutPaintableFactory__sv_instance
    Return 0
End Function
Function AboutPaintableFactory__sset_instance%(v%)
    AboutPaintableFactory__clinit()
    AboutPaintableFactory__sv_instance = v
    Return v
    Return 0
End Function
Function AboutPaintableFactory__clinit%()
    If (AboutPaintableFactory__sinit <> 0) Then
        Return 0
    EndIf
    AboutPaintableFactory__sinit = 1
    Object__clinit()
    AboutPaintableFactory__sv_instance = AboutPaintableFactory__new_0()
    Return 0
    Return 0
End Function
Function AboutPaintableFactory__initFields%(this%)
    Local jt_0%, jt_1%
    jt_1 = this
    jt_0 = jr_newArray(1)
    jr_aput(jt_0, 0, NullPaintable__s_getInstance_0())
    AboutPaintableFactory__uset_paintableArray(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AboutPaintableFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AboutPaintableFactory__initFields(this)
    Return 0
End Function
Function AboutPaintableFactory__new_0%()
    Local this%
    AboutPaintableFactory__clinit()
    this = jnew(jcid_AboutPaintableFactory, jsize_AboutPaintableFactory)
    AboutPaintableFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AboutPaintableFactory__s_getInstance_0%()
    AboutPaintableFactory__clinit()
    Return AboutPaintableFactory__sget_instance()
    Return 0
    Return 0
End Function

