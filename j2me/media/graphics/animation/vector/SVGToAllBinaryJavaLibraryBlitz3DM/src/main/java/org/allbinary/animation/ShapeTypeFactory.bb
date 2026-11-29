; jpackage org.allbinary.animation
; jclass ShapeTypeFactory extends Object
; jfield ShapeTypeFactory KEY_LINE KEY_CIRCLE KEY_RECTANGLE KEY_RECT LINE CIRCLE RECTANGLE
Global ShapeTypeFactory__sinit% = 0
Global ShapeTypeFactory__sv_instance% = 0
Function ShapeTypeFactory__sget_instance%()
    ShapeTypeFactory__clinit()
    Return ShapeTypeFactory__sv_instance
    Return 0
End Function
Function ShapeTypeFactory__sset_instance%(v%)
    ShapeTypeFactory__clinit()
    ShapeTypeFactory__sv_instance = v
    Return v
    Return 0
End Function
Function ShapeTypeFactory__clinit%()
    If (ShapeTypeFactory__sinit <> 0) Then
        Return 0
    EndIf
    ShapeTypeFactory__sinit = 1
    Object__clinit()
    ShapeTypeFactory__sv_instance = ShapeTypeFactory__new_0()
    Return 0
    Return 0
End Function
Function ShapeTypeFactory__initFields%(this%)
    ShapeTypeFactory__uset_KEY_LINE(this, jr_str(jls_6438c669e0d0de98))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShapeTypeFactory__uset_KEY_CIRCLE(this, jr_str(jls_9b6ddeba5b33e577))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShapeTypeFactory__uset_KEY_RECTANGLE(this, jr_str(jls_d98492c62533926b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShapeTypeFactory__uset_KEY_RECT(this, jr_str(jls_2676d7b68ff2c97c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ShapeTypeFactory__s_getInstance_0%()
    ShapeTypeFactory__clinit()
    Return ShapeTypeFactory__sget_instance()
    Return 0
    Return 0
End Function
Function ShapeTypeFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShapeTypeFactory__initFields(this)
    ShapeTypeFactory__uset_LINE(this, ShapeType__new_1(ShapeTypeFactory__uget_KEY_LINE(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShapeTypeFactory__uset_CIRCLE(this, ShapeType__new_1(ShapeTypeFactory__uget_KEY_CIRCLE(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShapeTypeFactory__uset_RECTANGLE(this, ShapeType__new_1(ShapeTypeFactory__uget_KEY_RECTANGLE(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ShapeTypeFactory__new_0%()
    Local this%
    ShapeTypeFactory__clinit()
    this = jnew(jcid_ShapeTypeFactory, jsize_ShapeTypeFactory)
    ShapeTypeFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_2676d7b68ff2c97c "rect"
; jstr jls_6438c669e0d0de98 "line"
; jstr jls_9b6ddeba5b33e577 "circle"
; jstr jls_d98492c62533926b "rectangle"

