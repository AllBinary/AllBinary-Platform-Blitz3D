; jpackage org.allbinary.graphics
; jclass GraphicsStrings extends Object
; jfield GraphicsStrings ANIMATION ANGLE MOVEMENT_ANGLE ROTATION OPACITY HTML WIDTH HEIGHT
Global GraphicsStrings__sinit% = 0
Global GraphicsStrings__sv_instance% = 0
Function GraphicsStrings__sget_instance%()
    GraphicsStrings__clinit()
    Return GraphicsStrings__sv_instance
    Return 0
End Function
Function GraphicsStrings__sset_instance%(v%)
    GraphicsStrings__clinit()
    GraphicsStrings__sv_instance = v
    Return v
    Return 0
End Function
Function GraphicsStrings__clinit%()
    If (GraphicsStrings__sinit <> 0) Then
        Return 0
    EndIf
    GraphicsStrings__sinit = 1
    Object__clinit()
    GraphicsStrings__sv_instance = GraphicsStrings__new_0()
    Return 0
    Return 0
End Function
Function GraphicsStrings__initFields%(this%)
    GraphicsStrings__uset_ANIMATION(this, jr_str(jls_6f1c25ed1523962f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GraphicsStrings__uset_ANGLE(this, jr_str(jls_899186f7879ef9f1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GraphicsStrings__uset_MOVEMENT_ANGLE(this, jr_str(jls_f3abecae28ecb26a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GraphicsStrings__uset_ROTATION(this, jr_str(jls_a5c02a3b57a78ef7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GraphicsStrings__uset_OPACITY(this, jr_str(jls_a44359421a97c76c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GraphicsStrings__uset_HTML(this, jr_str(jls_4c4ad5fca2e7a3f7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GraphicsStrings__uset_WIDTH(this, jr_str(jls_eaae26a6fb20ed3e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GraphicsStrings__uset_HEIGHT(this, jr_str(jls_b435e227d5dd201e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GraphicsStrings__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GraphicsStrings__initFields(this)
    Return 0
End Function
Function GraphicsStrings__new_0%()
    Local this%
    GraphicsStrings__clinit()
    this = jnew(jcid_GraphicsStrings, jsize_GraphicsStrings)
    GraphicsStrings__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GraphicsStrings__s_getInstance_0%()
    GraphicsStrings__clinit()
    Return GraphicsStrings__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_4c4ad5fca2e7a3f7 "HTML"
; jstr jls_6f1c25ed1523962f "animation"
; jstr jls_899186f7879ef9f1 "angle"
; jstr jls_a44359421a97c76c "opacity"
; jstr jls_a5c02a3b57a78ef7 "rotation"
; jstr jls_b435e227d5dd201e "height"
; jstr jls_eaae26a6fb20ed3e "width"
; jstr jls_f3abecae28ecb26a "movement_angle"

