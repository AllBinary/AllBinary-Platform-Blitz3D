; jpackage org.allbinary.animation.transition.shake
; jclass ShakeEventFactory extends Object
; jfield ShakeEventFactory MICRO SMALL MEDIUM LARGE
Global ShakeEventFactory__sinit% = 0
Global ShakeEventFactory__sv_instance% = 0
Function ShakeEventFactory__sget_instance%()
    ShakeEventFactory__clinit()
    Return ShakeEventFactory__sv_instance
    Return 0
End Function
Function ShakeEventFactory__sset_instance%(v%)
    ShakeEventFactory__clinit()
    ShakeEventFactory__sv_instance = v
    Return v
    Return 0
End Function
Function ShakeEventFactory__clinit%()
    If (ShakeEventFactory__sinit <> 0) Then
        Return 0
    EndIf
    ShakeEventFactory__sinit = 1
    Object__clinit()
    ShakeEventFactory__sv_instance = ShakeEventFactory__new_0()
    Return 0
    Return 0
End Function
Function ShakeEventFactory__initFields%(this%)
    ShakeEventFactory__uset_MICRO(this, ShakeEvent__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShakeEventFactory__uset_SMALL(this, ShakeEvent__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShakeEventFactory__uset_MEDIUM(this, ShakeEvent__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShakeEventFactory__uset_LARGE(this, ShakeEvent__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ShakeEventFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ShakeEventFactory__initFields(this)
    Return 0
End Function
Function ShakeEventFactory__new_0%()
    Local this%
    ShakeEventFactory__clinit()
    this = jnew(jcid_ShakeEventFactory, jsize_ShakeEventFactory)
    ShakeEventFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ShakeEventFactory__s_getInstance_0%()
    ShakeEventFactory__clinit()
    Return ShakeEventFactory__sget_instance()
    Return 0
    Return 0
End Function
Function ShakeEventFactory__m_init_0%(this%)
    Return 0
    Return 0
End Function

